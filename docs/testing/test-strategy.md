# 测试策略金字塔

`
          /\        E2E (Cypress Playwright)         10%
         /  \      契约测试 (Pact)                    15%
        /----\     集成测试 (Spring Boot Test)        25%
       /------\    单元测试 (JUnit 5 + Mockito)       50%
      ----------
`

## 测试分层
| 层级 | 框架 | 覆盖目标 |
|------|------|----------|
| 单元 | JUnit 5 + Mockito | Service 方法 80%+ |
| 集成 | @SpringBootTest + Testcontainers | Mapper + Flyway + Feign |
| 契约 | Spring Cloud Contract | Feign DTO 兼容性 |
| E2E | Playwright + WireMock | Gateway → 全链路 |
| 混沌 | Chaos Mesh | Seata 网络分区回滚 |
