# E2E 端到端测试

## Playwright 覆盖场景
1. 用户注册 → Gateway → user-service 真实落库
2. 开方全链路: prescription → department → pharmacy → prescription → 验证 undo_log
3. 支付: appointment.markPaid → 触发 payment.pay → 改变 ispay 字段

## WireMock 模拟
- Seata Server 不可用时 Mock 全局事务 (本地事务 fallback)
