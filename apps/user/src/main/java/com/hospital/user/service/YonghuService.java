package com.hospital.user.service;

import com.hospital.user.entity.YonghuDO;
import java.util.List;

public interface YonghuService {
    YonghuDO findById(Long id);
    YonghuDO findByZhanghao(String zhanghao);
    List<YonghuDO> list(int page, int size);
    YonghuDO register(YonghuDO yonghu);
    YonghuDO login(String zhanghao, String mima);
    void update(YonghuDO yonghu);
    void delete(Long id);
}
