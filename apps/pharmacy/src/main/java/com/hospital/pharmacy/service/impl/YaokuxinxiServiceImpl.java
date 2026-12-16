package com.hospital.pharmacy.service.impl;

import com.hospital.common.core.exception.BizException;
import com.hospital.common.core.result.ErrorCode;
import com.hospital.pharmacy.entity.YaokuxinxiDO;
import com.hospital.pharmacy.mapper.YaokuxinxiMapper;
import com.hospital.pharmacy.service.YaokuxinxiService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Slf4j
@Service
@RequiredArgsConstructor
public class YaokuxinxiServiceImpl implements YaokuxinxiService {

    private final YaokuxinxiMapper yaokuxinxiMapper;

    @Override
    public YaokuxinxiDO findById(Long id) {
        YaokuxinxiDO m = yaokuxinxiMapper.selectById(id);
        if (m == null) throw new BizException(ErrorCode.MEDICINE_NOT_FOUND);
        return m;
    }

    /**
     * 原子库存扣减 —— Seata AT 分支
     * 1. 先校验药品是否存在
     * 2. 执行原子 SQL：UPDATE yaokuxinxi SET shuliang = shuliang - #{qty} WHERE id = #{id} AND shuliang >= #{qty}
     * 3. affected rows = 0 → 库存不足 → 抛异常 → Seata 触发回滚
     */
    @Override
    @Transactional  // Seata AT 要求：分支事务必须有 @Transactional
    public boolean deductStock(Long id, int qty) {
        YaokuxinxiDO m = findById(id);
        if (m.getShuliang() == null) {
            throw new BizException(ErrorCode.STOCK_INSUFFICIENT, "药品 " + m.getYaopinmingcheng() + " 未设置库存");
        }
        int rows = yaokuxinxiMapper.deductStockAtomic(id, qty);
        if (rows == 0) {
            log.warn("[Pharmacy] stock insufficient: id={}, qty={}, available={}", id, qty, m.getShuliang());
            throw new BizException(ErrorCode.STOCK_INSUFFICIENT,
                "药品 " + m.getYaopinmingcheng() + " 库存不足: 需要 " + qty + ", 实际 " + m.getShuliang());
        }
        log.info("[Pharmacy] stock deducted: id={}, qty={}", id, qty);
        return true;
    }

    @Override
    @Transactional
    public void addStock(Long id, int qty) {
        yaokuxinxiMapper.addStock(id, qty);
    }
}
