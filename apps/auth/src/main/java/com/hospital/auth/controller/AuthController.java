package com.hospital.auth.controller;

import com.hospital.auth.service.AuthService;
import com.hospital.common.core.result.Result;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    /**
     * Admin 登录入口
     * 其他角色通过 Gateway 路由到对应 service 的 /login
     */
    @PostMapping("/login")
    public Result<Map<String, String>> login(
            @RequestParam String username,
            @RequestParam String password,
            @RequestParam(defaultValue = "admin") String role) {
        String token = authService.login(username, password, role);
        Map<String, String> data = new HashMap<>();
        data.put("token", token);
        data.put("role", role);
        return Result.success(data);
    }

    @PostMapping("/verify")
    public Result<Boolean> verify(@RequestParam String token) {
        return Result.success(authService.verify(token));
    }

    @GetMapping("/public-key")
    public Result<Map<String, String>> publicKey() {
        Map<String, String> k = new HashMap<>();
        k.put("note", "对称加密 HS256，Gateway 和 Auth 共用 secret");
        return Result.success(k);
    }
}
