# 06 缓存策略

## 17 个 Redis Key 设计

| Key Pattern | TTL | 说明 |
|-------------|-----|------|
| doctor:gonghao:{gid} | 5min | 医师热点缓存 |
| dept:type:{tid} | 10min | 科室类型缓存 |
| medicine:id:{mid} | 5min | 药品信息 + 库存 |
| ppointment:lock:{aid} | 10s | Redisson 预约锁 |
| 	oken:{jwt} | 1h | JWT 黑名单 |
| ate_limit:{ip}:{path}:{min} | 60s | Gateway 限流 |

## Caffeine 本地热点
- 用户信息 (yonghu): maxSize=1000, expireAfterWrite=5min
- 医师信息: maxSize=500, expireAfterWrite=10min

## Redis Lua 原子脚本
- 药品库存扣减 (与 pharmacy-service 的 deductStockAtomic SQL 对应)
