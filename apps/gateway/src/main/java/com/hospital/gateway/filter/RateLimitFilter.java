package com.hospital.gateway.filter;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.core.Ordered;
import org.springframework.data.redis.core.ReactiveStringRedisTemplate;
import org.springframework.http.HttpStatus;
import org.springframework.http.server.reactive.ServerHttpRequest;
import org.springframework.http.server.reactive.ServerHttpResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@Component
public class RateLimitFilter implements GlobalFilter, Ordered {

    @Autowired(required = false)
    private ReactiveStringRedisTemplate redis;

    // Per-minute thresholds
    private static final int DEFAULT_THRESHOLD = 60;
    private static final int AUTH_LOGIN_THRESHOLD = 10; // Login stricter

    @Override
    public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {
        // Graceful degradation: if Redis not available, allow all
        if (redis == null) {
            return chain.filter(exchange);
        }

        ServerHttpRequest request = exchange.getRequest();
        String ip = request.getRemoteAddress() != null
            ? request.getRemoteAddress().getAddress().getHostAddress()
            : "unknown";
        String path = request.getURI().getPath();

        String minute = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMddHHmm"));
        String key = "rate_limit:" + ip + ":" + path + ":" + minute;

        int threshold = path.contains("/auth/login") || path.contains("/auth/register")
            ? AUTH_LOGIN_THRESHOLD
            : DEFAULT_THRESHOLD;

        return redis.opsForValue().increment(key)
            .flatMap(count -> {
                // Set TTL on first increment
                if (count == 1) {
                    return redis.expire(key, Duration.ofSeconds(60)).thenReturn(count);
                }
                return Mono.just(count);
            })
            .flatMap(count -> {
                if (count > threshold) {
                    ServerHttpResponse response = exchange.getResponse();
                    response.setStatusCode(HttpStatus.TOO_MANY_REQUESTS);
                    response.getHeaders().add("Retry-After", "60");
                    response.getHeaders().add("Content-Type", "application/json;charset=UTF-8");
                    return response.writeWith(
                        Mono.just(response.bufferFactory()
                            .wrap("{\"code\":429,\"message\":\"rate limit exceeded\"}".getBytes(StandardCharsets.UTF_8)))
                    );
                }
                return chain.filter(exchange);
            })
            .onErrorResume(e -> {
                // Redis DOWN → allow (graceful degradation)
                return chain.filter(exchange);
            });
    }

    @Override
    public int getOrder() {
        return -90; // After JwtAuthFilter (-100), before other filters
    }
}
