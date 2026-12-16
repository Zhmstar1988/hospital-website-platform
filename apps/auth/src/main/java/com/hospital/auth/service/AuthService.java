package com.hospital.auth.service;
public interface AuthService {
    /**
     * 登录：校验凭证 → 签发 JWT
     * @param role "yonghu" | "yishi" | "admin"
     */
    String login(String account, String password, String role);
    /** 通用 token 校验（可给其他服务 Feign 调用） */
    boolean verify(String token);
}
