package com.hospital.payment.service;
import com.hospital.payment.entity.JiaofeiqingdanDO;
import java.util.List;

public interface PaymentService {
    JiaofeiqingdanDO findById(Long id);
    JiaofeiqingdanDO findByBianhao(String bianhao);
    List<JiaofeiqingdanDO> list();
    JiaofeiqingdanDO create(JiaofeiqingdanDO p);
    JiaofeiqingdanDO pay(String feiyongbianhao, String payChannel);
    List<JiaofeiqingdanDO> reconcile();
}
