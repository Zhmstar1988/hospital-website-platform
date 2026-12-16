# 02 微服务拆分 (Bounded Context)

## 12 服务清单与统一语言

| # | Service | Port | 职责 | 原始表 | 特殊能力 |
|---|---------|------|------|--------|----------|
| 1 | gateway | 8080 | 网关路由 + JWT + 限流 | - | Reactive |
| 2 | auth | 8081 | 认证 | users, token | JJWT 0.12 |
| 3 | user | 8082 | 用户 | yonghu, storeup | - |
| 4 | department | 8083 | 科室+医师+门诊 | keshileixing, yishi, menzhenxinxi | ShardingSphere 4库4表 |
| 5 | appointment | 8084 | 预约挂号 | yuyueguahao | 状态机 4库16表 |
| 6 | prescription | 8085 | 开方 | yishikaiyao, jiaofeiqingdan | **Seata AT 主协调** |
| 7 | pharmacy | 8086 | 药品 | yaokuxinxi, yaopinleixing | Seata AT 分支 + Redis Lua 原子扣减 |
| 8 | payment | 8087 | 缴费 | jiaofeiqingdan | Mock Alipay/Wechat + T+1 对账 |
| 9 | medical | 8088 | 门诊+体检报告 | tijianbaogao | ES IK 分词 |
| 10 | community | 8089 | 医院介绍+新闻 | guanyuwomen, news, config | MinIO 文件存储 |
| 11 | reporting | 8090 | 报表 | ClickHouse MergeTree | 3 聚合 Cron |
| 12 | ops | 8091 | 运维 | - | Nacos/Sentinel/Seata 健康检查 |
