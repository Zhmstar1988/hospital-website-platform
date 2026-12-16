package com.hospital.pharmacy.service;

import com.hospital.pharmacy.entity.YaokuxinxiDO;

public interface YaokuxinxiService {
    YaokuxinxiDO findById(Long id);
    /**
     * 原子扣减库存 —— Seata AT 分支入口
     * @return true=扣减成功(库存充足), false=库存不足
     */
    boolean deductStock(Long id, int qty);
    void addStock(Long id, int qty);
}
