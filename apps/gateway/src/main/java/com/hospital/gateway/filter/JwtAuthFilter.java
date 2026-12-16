package com.hospital.gateway.filter;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.core.Ordered;
import org.springframework.http.HttpStatus;
import org.springframework.http.server.reactive.ServerHttpRequest;
import org.springframework.http.server.reactive.ServerHttpResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;
import io.jsonwebtoken.security.Keys;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.regex.Pattern;

@Component
public class JwtAuthFilter implements GlobalFilter, Ordered {

    private static final List<String> WHITELIST_PREFIXES = List.of(
        "/api/auth/login",
        "/api/auth/register",
        "/api/auth/captcha",
        "/api/auth/public-key",
        "/actuator"
    );

    private static final Pattern WHITELIST_PATTERN =
        Pattern.compile("^/api/(community/news|community/guanyuwomen|medical/tijianbaogao).*");

    @Value("${jwt.secret}")
    private String jwtSecret;

    private SecretKey signingKey;

    @PostConstruct
    public void init() {
        this.signingKey = Keys.hmacShaKeyFor(jwtSecret.getBytes(StandardCharsets.UTF_8));
    }

    @Override
    public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {
        ServerHttpRequest request = exchange.getRequest();
        String path = request.getURI().getPath();

        // Whitelist check
        for (String prefix : WHITELIST_PREFIXES) {
            if (path.startsWith(prefix)) {
                return chain.filter(exchange);
            }
        }
        if (WHITELIST_PATTERN.matcher(path).matches()) {
            return chain.filter(exchange);
        }

        // Extract token
        String token = request.getHeaders().getFirst("Authorization");
        if (token == null || !token.startsWith("Bearer ")) {
            ServerHttpResponse response = exchange.getResponse();
            response.setStatusCode(HttpStatus.UNAUTHORIZED);
            response.getHeaders().add("Content-Type", "application/json;charset=UTF-8");
            return response.writeWith(
                Mono.just(response.bufferFactory()
                    .wrap("{\"code\":401,\"message\":\"missing or invalid token\"}".getBytes(StandardCharsets.UTF_8)))
            );
        }

        try {
            String jwt = token.substring(7);
            // JJWT 0.12.x API
            Claims claims = Jwts.parser()
                .verifyWith(signingKey)
                .build()
                .parseSignedClaims(jwt)
                .getPayload();

            // Inject downstream headers
            String userId = claims.getSubject();
            String role = claims.get("role", String.class);

            ServerHttpRequest mutated = request.mutate()
                .header("X-User-Id", userId != null ? userId : "")
                .header("X-User-Role", role != null ? role : "")
                .header("X-Trace-Id", String.valueOf(System.currentTimeMillis()))
                .build();

            return chain.filter(exchange.mutate().request(mutated).build());

        } catch (Exception e) {
            ServerHttpResponse response = exchange.getResponse();
            response.setStatusCode(HttpStatus.UNAUTHORIZED);
            response.getHeaders().add("Content-Type", "application/json;charset=UTF-8");
            return response.writeWith(
                Mono.just(response.bufferFactory()
                    .wrap("{\"code\":401,\"message\":\"token expired or invalid\"}".getBytes(StandardCharsets.UTF_8)))
            );
        }
    }

    @Override
    public int getOrder() {
        return -100; // Execute BEFORE RateLimitFilter (-90)
    }
}
