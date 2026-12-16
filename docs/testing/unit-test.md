# 单元测试

## 覆盖优先级
1. ServiceImpl 核心业务方法 (prescribePatient, deductStock, login)
2. 原子 SQL 并发测试 (库存扣减 WHERE shuliang >= qty)
3. 状态机转换 (pending → paid → cancelled)

## 示例

`java
@ExtendWith(MockitoExtension.class)
class PharmacyServiceImplTest {
    @Mock YaokuxinxiMapper mapper;
    @InjectMocks YaokuxinxiServiceImpl service;

    @Test
    @Transactional
    void deductStock_atomicSql() {
        YaokuxinxiDO m = new YaokuxinxiDO(); m.setId(1L); m.setShuliang(100);
        when(mapper.selectById(1L)).thenReturn(m);
        when(mapper.deductStockAtomic(1L, 10)).thenReturn(1); // affected rows
        assertTrue(service.deductStock(1L, 10));
    }

    @Test
    void deductStock_insufficient() {
        YaokuxinxiDO m = new YaokuxinxiDO(); m.setId(1L); m.setShuliang(5);
        when(mapper.selectById(1L)).thenReturn(m);
        when(mapper.deductStockAtomic(1L, 10)).thenReturn(0);
        assertThrows(BizException.class, () -> service.deductStock(1L, 10));
    }
}
`
"@ },
    @{ Path="docs/testing/integration-test.md"; Title="集成测试"; Content=@"
# 集成测试

## Testcontainers
- MySQL 8 容器启动 → Flyway 自动迁移 → Mapper 真实 SQL
- Redis 7 + ReactiveStringRedisTemplate 真实限流
- Seata Server + undo_log 真实事务回滚

## 示例

`java
@Testcontainers
class SeataIntegrationTest {
    @Container MySQLContainer mysql = new MySQLContainer("mysql:8.0");
    @DynamicPropertySource static void props(DynamicPropertyRegistry r) {
        r.add("spring.datasource.url", mysql::getJdbcUrl);
    }

    @Test
    void prescribePatient_rollsBackAll() {
        // Arrange: 库存=5, 医师存在, 患者存在
        // Act: 扣减 10 → 原子 SQL 返回 0 → Seata 回滚
        // Assert: SELECT yaokuxinxi WHERE id=? → shuliang 还是 5
    }
}
`
"@ },
    @{ Path="docs/testing/contract-test.md"; Title="契约测试"; Content=@"
# 契约测试 (Pact)

## 为什么需要
12 服务 + Seata Feign 链 → DTO 变更很容易不兼容。契约测试保证 provider 不破坏 consumer 预期。

## 关键契约
| Consumer | Provider | 契约 |
|----------|----------|------|
| prescription | department | verifyDoctor 返回 yishigonghao |
| prescription | pharmacy | deductStock(id, qty) 成功/失败返回 |
| Gateway | auth | login 返回 token |
| appointment | prescription | prescribePatient 返回处方 |
