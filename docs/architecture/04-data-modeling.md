# 04 数据建模

## ER 核心实体关系

`
yonghu ──(预约)── yuyueguahao ──(医师)── yishi ──(科室)── keshileixing
  │                                                        │
  └──(开方)── yishikaiyao ──(药品)── yaokuxinxi ──(类型)── yaopinleixing
                │
                └──(缴费)── jiaofeiqingdan
`

## CQRS 读写分离
- **写模型**：各服务独立 MySQL (Seata AT 保证事务)
- **读模型**：reporting-service 的 ClickHouse MergeTree 宽表

## 多租户
当前单租户，预留 	enant_id 字段扩展位。
