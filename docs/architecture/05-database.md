# 05 数据库架构

## 10 独立数据库

`
hospital_auth          → users, token
hospital_user          → yonghu, storeup
hospital_department    → keshileixing, yishi, menzhenxinxi  (ShardingSphere 4库4表)
hospital_appointment   → yuyueguahao  (4库16表)
hospital_prescription  → yishikaiyao, jiaofeiqingdan + undo_log (Seata coordinator)
hospital_pharmacy      → yaokuxinxi, yaopinleixing + undo_log (Seata branch)
hospital_payment       → jiaofeiqingdan + undo_log (Seata branch)
hospital_medical       → tijianbaogao
hospital_community     → guanyuwomen, news, config
hospital_seata         → seata 全局事务日志
`

## ShardingSphere 分片策略
- department: yishi 按 id % 4 分到 4 库，每库 1 表 (4库4表)
- appointment: yuyueguahao 按 id % 16 分到 4 库 16 表
