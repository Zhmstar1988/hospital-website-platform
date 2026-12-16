# 安全测试

## OWASP Top 10 覆盖
| # | 风险 | 测试 |
|---|------|------|
| A01 | Broken Access Control | Gateway JWT 绕过 /api/pharmacy 直接调用 |
| A03 | Injection | SQL 注入测试 (MyBatis-Plus 参数化) |
| A04 | Insecure Design | 库存并发超卖 |
| A05 | Security Misconfig | 移除 JWT whitelist 条目后 Gateway 是否正确拦截 |
| A07 | Auth Failure | 5 次登录失败后是否锁定 (future) |

## 依赖扫描
- Trivy + Snyk CI 阶段
- High/Critical 漏洞必须修复
