# 11 高并发 5 层优化

## 10 万 QPS 优化层级

1. **网关层**
   - Spring Cloud Gateway Reactive (Netty Epoll)
   - Sentinel 流控: 每个下游 5000 QPS
   - Netty 内存池: -Dio.netty.allocator.type=pooled

2. **缓存层**
   - Caffeine 本地热点 (user, doctor)
   - Redis Cluster 6 节点
   - Cache-Aside + 分布式锁防击穿

3. **数据库层**
   - ShardingSphere 4 库 4 表 / 4 库 16 表
   - MySQL 主从读写分离
   - 索引优化 (zhanghao, yishigonghao, feiyongbianhao UNIQUE)

4. **业务层**
   - 药品库存原子 SQL (WHERE shuliang >= qty)
   - Seata AT 保证一致性
   - 幂等 SETNX + 唯一索引

5. **基础设施**
   - K8s HPA: 2-20 replicas
   - Istio 负载均衡
   - 连接池: HikariCP max=50
