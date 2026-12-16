package com.hospital.department.service;

import com.hospital.department.entity.YishiDO;
import java.util.List;

public interface YishiService {
    YishiDO findById(Long id);
    YishiDO findByGonghao(String gonghao);
    List<YishiDO> list();
    YishiDO register(YishiDO yishi);
    /** 医师校验 — Seata 链调用 */
    YishiDO verifyAndGet(String yishigonghao);
    void update(YishiDO yishi);
}
