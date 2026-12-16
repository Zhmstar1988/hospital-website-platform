# 03 架构风格与 ADR

## 架构决策表 (ADR)

| ADR | 决策 | 原因 |
|-----|------|------|
| 001 | Spring Cloud Alibaba | 国内生态好，Nacos/Seata/Dubbo 一体 |
| 002 | Seata AT 模式 | 自动生成 undo_log，业务侵入小 |
| 003 | Gateway Reactive | 高并发网关必须 Reactive |
| 004 | 每服务独立库 | 数据隔离，独立扩缩容 |
| 005 | Caffeine + Redis 二级缓存 | Caffeine 本地热点，Redis 分布式共享 |
| 006 | JJWT HS256 对称 | Gateway 和 Auth 共用 secret，简单高效 |
| 007 | Flyway 管理 Schema | 版本化 SQL，生产可追溯 |
| 008 | Docker Compose + K8s 双轨 | 本地开发用 compose，生产 K8s + Istio |
