# 12 高可用 SLA 99.95%

## 可用性设计

| 组件 | 策略 | RPO/RTO |
|------|------|---------|
| Gateway | 4 replicas + HPA + PDB min=2 | RTO < 30s |
| MySQL | 主从 + binlog + XtraBackup | RPO < 1min |
| Redis | 6 节点 Cluster + Sentinel | RTO < 10s |
| Nacos | 3 节点集群 + MySQL 持久化 | RTO < 30s |
| Seata | 3 节点 cluster mode + MySQL | RPO = 0 |
| Elasticsearch | 3 节点 + replica=1 | RTO < 1min |

## 熔断矩阵 (Sentinel)

| 下游 | 规则 |
|------|------|
| pharmacy | QPS > 5000 → 慢调用比例 > 50% 熔断 10s |
| payment | RT > 500ms 降级 Mock 返回 |
| department | 熔断后从 Caffeine 缓存返回 |
