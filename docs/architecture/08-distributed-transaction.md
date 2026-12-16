# 08 分布式事务 Seata AT

## Seata AT 模式

### 核心原则
1. 每个参与事务的服务必须有 undo_log 表
2. 每个参与服务启动配置 seata.data-source-proxy.enabled=true
3. 主协调者方法加 @GlobalTransactional
4. 分支事务方法加 @Transactional
5. 所有表必须有主键

### 事务链示例: prescribePatient
`
[PrescriptionService] @GlobalTransactional("prescribePatient")
  │
  ├── Feign → [DepartmentService] verifyDoctor(gonghao)
  │            │  @Transactional
  │            └── 本地 SQL (查询 yishi) → Seata 拦截写 undo_log
  │
  ├── Feign → [PharmacyService] deductStock(id, qty)
  │            │  @Transactional
  │            └── UPDATE yaokuxinxi SET shuliang = shuliang - qty
  │                WHERE id = ? AND shuliang >= qty  (原子！)
  │                → Seata 拦截写 undo_log
  │
  └── 本地 INSERT yishikaiyao + jiaofeiqingdan → Seata 拦截写 undo_log
`

### 四种问题处理
| 问题 | 处理 |
|------|------|
| 部分失败 | Seata AT 自动回滚所有 undo_log |
| 网络抖动 | Feign + Seata 重试 + MQ 最终一致 |
| 死锁 | 降低隔离级别 READ COMMITTED |
| 长事务 | timeoutMills=30000 + 异步任务 MQ 化 |
