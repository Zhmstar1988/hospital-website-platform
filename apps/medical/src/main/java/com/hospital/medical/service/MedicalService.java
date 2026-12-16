package com.hospital.medical.service;
import com.hospital.medical.entity.MenzhenxinxiDO;
import com.hospital.medical.entity.TijianbaogaoDO;
import java.util.List;

public interface MedicalService {
    // 门诊
    List<MenzhenxinxiDO> listMenzhen();
    MenzhenxinxiDO getMenzhenById(Long id);
    MenzhenxinxiDO saveMenzhen(MenzhenxinxiDO m);

    // 体检报告
    List<TijianbaogaoDO> listTijian();
    TijianbaogaoDO getTijianById(Long id);
    TijianbaogaoDO saveTijian(TijianbaogaoDO t);
    List<TijianbaogaoDO> searchByZhanghao(String zhanghao);
}
