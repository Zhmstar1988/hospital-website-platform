# 压测

## JMeter / Gatling
| 接口 | 目标 QPS | 并发 |
|------|----------|------|
| /api/user/yonghu/login | 500 | 200 |
| /api/prescription/prescribe | 1000 | 500 |
| /api/pharmacy/yaokuxinxi/{id} | 5000 | 2000 |

## 压测结果观测
- 库存扣减原子 SQL 成功率: 100% (不允许任何不一致)
- Gateway P99: < 200ms
- Seata AT 全局事务回滚率 > 5% 即告警
