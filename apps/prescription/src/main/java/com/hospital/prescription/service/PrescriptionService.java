package com.hospital.prescription.service;

import com.hospital.prescription.dto.PrescribePatientDTO;
import com.hospital.prescription.entity.YishikaiyaoDO;

import java.util.List;

public interface PrescriptionService {
    /**
     * Seata AT 分布式事务主协调者
     * 医生校验 → 药品库存扣减 → 生成处方单 + 缴费单
     */
    YishikaiyaoDO prescribePatient(PrescribePatientDTO dto);
    YishikaiyaoDO findById(Long id);
    List<YishikaiyaoDO> list();
    List<YishikaiyaoDO> listByZhanghao(String zhanghao);
}
