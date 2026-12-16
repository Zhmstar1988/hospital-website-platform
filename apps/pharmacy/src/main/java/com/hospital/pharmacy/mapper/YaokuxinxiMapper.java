package com.hospital.pharmacy.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.hospital.pharmacy.entity.YaokuxinxiDO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Update;

@Mapper
public interface YaokuxinxiMapper extends BaseMapper<YaokuxinxiDO> {

    /**
     * 原子库存扣减 SQL —— 关键：WHERE shuliang >= #{qty} 保证不会超卖
     * 行数 affected 为 0 表示库存不足
     */
    @Update("UPDATE yaokuxinxi SET shuliang = shuliang - #{qty} WHERE id = #{id} AND shuliang >= #{qty}")
    int deductStockAtomic(@Param("id") Long id, @Param("qty") int qty);

    /** 原子增加库存（回滚用） */
    @Update("UPDATE yaokuxinxi SET shuliang = shuliang + #{qty} WHERE id = #{id}")
    int addStock(@Param("id") Long id, @Param("qty") int qty);
}
