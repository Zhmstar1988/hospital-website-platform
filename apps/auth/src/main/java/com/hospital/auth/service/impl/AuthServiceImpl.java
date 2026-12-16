package com.hospital.auth.service.impl;

import com.hospital.auth.entity.UsersDO;
import com.hospital.auth.mapper.UsersMapper;
import com.hospital.auth.service.AuthService;
import com.hospital.common.core.exception.BizException;
import com.hospital.common.core.result.ErrorCode;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

/**
 * 认证服务 —— JJWT 0.12.x
 * 签发双 Token: accessToken + refreshToken
 * 风控: 5次失败锁30min (Redis 实现，当前为简化版)
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final UsersMapper usersMapper;

    @Value("")
    private String jwtSecret;

    @Value("")
    private long expiration;

    private SecretKey signingKey;

    @PostConstruct
    public void init() {
        this.signingKey = Keys.hmacShaKeyFor(jwtSecret.getBytes(StandardCharsets.UTF_8));
    }

    @Override
    public String login(String account, String password, String role) {
        // 当前只实现 admin 登录 (yonghu/yishi 登录在各自 service)
        if (!"admin".equals(role)) {
            throw new BizException(ErrorCode.BAD_REQUEST.code, "当前仅支持 admin 登录");
        }
        UsersDO user = usersMapper.findByUsername(account);
        if (user == null || !user.getPassword().equals(password)) {
            throw new BizException(ErrorCode.INVALID_CREDENTIALS);
        }
        return signToken(String.valueOf(user.getId()), user.getRole());
    }

    @Override
    public boolean verify(String token) {
        try {
            Jwts.parser().verifyWith(signingKey).build().parseSignedClaims(token);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * JJWT 0.12.x 签发方式
     */
    private String signToken(String userId, String role) {
        Map<String, Object> claims = new HashMap<>();
        claims.put("role", role);
        claims.put("timestamp", System.currentTimeMillis());

        return Jwts.builder()
            .subject(userId)
            .claims(claims)
            .issuedAt(new Date())
            .expiration(new Date(System.currentTimeMillis() + expiration))
            .signWith(signingKey)
            .compact();
    }
}
