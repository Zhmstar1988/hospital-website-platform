# 07 消息驱动

## RocketMQ 核心 Topic

| Topic | 生产者 | 消费者 | 说明 |
|-------|--------|--------|------|
| prescription-changed | prescription | payment/community | 开方后触发缴费 |
| ppointment-confirmed | appointment | department/community | 挂号确认 |
| medicine-stock-low | pharmacy | ops/reporting | 库存告警 |
| payment-success | payment | reporting | 支付成功 → 对账 |

## 延迟消息
- ppointment-timeout 15min 自动取消未支付挂号

## DLQ 兜底
- 所有 Topic 配置 DLQ，告警后手动处理
