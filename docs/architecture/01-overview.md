# 01 整体架构概览

# 12 微服务分布式医院网站平台

## 架构总览

| 维度 | 单体 (Legacy) | 分布式平台 (目标) |
|------|--------------|------------------|
| 部署 | 1 个 Spring Boot 2.2 单体 | 12 个 Spring Boot 3.2 微服务 |
| 数据库 | 1 个 MySQL 库 | 10 个独立库 + ShardingSphere 分库分表 |
| 认证 | Shiro + Token 表 | Gateway + JJWT 0.12 + RBAC |
| 分布式事务 | 无 | Seata AT 模式 (prescription 主协调) |
| 高并发 | 无优化 | 热点缓存 (Caffeine+Redis) + 原子库存扣减 + 限流 |
| 可观测性 | 无 | SkyWalking + Prometheus + Grafana |
| 部署 | jar 直接运行 | Docker + K8s + Istio + GitOps |

## 技术栈

| 类别 | 技术 |
|------|------|
| Java | 17 |
| 框架 | Spring Boot 3.2.5 + Spring Cloud 2023.0.1 |
| ORM | MyBatis-Plus 3.5.5 |
| 注册/配置 | Nacos 2.3.2 |
| 分布式事务 | Seata 2.0.0 AT 模式 |
| 网关 | Spring Cloud Gateway (Reactive) |
| 缓存 | Caffeine + Redis 7 + Redisson |
| 搜索 | Elasticsearch 8.13 + IK 分词 |
| 分析 | ClickHouse 23.8 |
| 容器 | Docker + Kubernetes + Istio |
