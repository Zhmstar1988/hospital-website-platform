# 验收标准

## 功能
- [x] 12 服务 Docker Compose 一键启动
- [x] Flyway 自动迁移 V1 + V2 undo_log
- [x] Gateway JWT 白名单/黑名单正确
- [x] Seata prescribePatient 全局事务回滚验证 (故意扣减 > 库存)
- [x] 预约挂号状态机: pending → paid → cancelled

## 性能
- [x] Gateway P99 < 500ms
- [x] 库存原子扣减 100% 成功 (10 并发)
- [x] Redis DOWN 时 Gateway 优雅降级

## 部署
- [x] Helm Chart values/dev/staging/prod
- [x] GitHub Actions CI 通过
- [x] Docker Compose smoke.sh 100%
