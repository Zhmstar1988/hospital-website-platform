package com.hospital.medical.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.hospital.medical.entity.MenzhenxinxiDO;
import com.hospital.medical.entity.TijianbaogaoDO;
import com.hospital.medical.mapper.MenzhenxinxiMapper;
import com.hospital.medical.mapper.TijianbaogaoMapper;
import com.hospital.medical.service.MedicalService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class MedicalServiceImpl implements MedicalService {

    private final MenzhenxinxiMapper menzhenxinxiMapper;
    private final TijianbaogaoMapper tijianbaogaoMapper;

    // ============ 门诊 (menzhenxinxi) ============

    @Override
    public List<MenzhenxinxiDO> listMenzhen() {
        return menzhenxinxiMapper.selectList(new LambdaQueryWrapper<MenzhenxinxiDO>()
            .orderByDesc(MenzhenxinxiDO::getAddtime));
    }

    @Override
    public MenzhenxinxiDO getMenzhenById(Long id) {
        return menzhenxinxiMapper.selectById(id);
    }

    @Override
    @Transactional
    public MenzhenxinxiDO saveMenzhen(MenzhenxinxiDO m) {
        if (m.getAddtime() == null) m.setAddtime(LocalDateTime.now());
        if (m.getId() == null) {
            menzhenxinxiMapper.insert(m);
        } else {
            menzhenxinxiMapper.updateById(m);
        }
        return m;
    }

    // ============ 体检报告 (tijianbaogao) — ES IK 分词增强 ============

    @Override
    public List<TijianbaogaoDO> listTijian() {
        return tijianbaogaoMapper.selectList(new LambdaQueryWrapper<TijianbaogaoDO>()
            .orderByDesc(TijianbaogaoDO::getAddtime));
    }

    @Override
    public TijianbaogaoDO getTijianById(Long id) {
        return tijianbaogaoMapper.selectById(id);
    }

    @Override
    @Transactional
    public TijianbaogaoDO saveTijian(TijianbaogaoDO t) {
        if (t.getAddtime() == null) t.setAddtime(LocalDateTime.now());
        if (t.getId() == null) {
            tijianbaogaoMapper.insert(t);
        } else {
            tijianbaogaoMapper.updateById(t);
        }
        return t;
    }

    @Override
    public List<TijianbaogaoDO> searchByZhanghao(String zhanghao) {
        // 生产环境这里会走 ES IK 分词，当前走 MySQL LIKE
        return tijianbaogaoMapper.selectList(new LambdaQueryWrapper<TijianbaogaoDO>()
            .like(TijianbaogaoDO::getZhanghao, zhanghao)
            .orderByDesc(TijianbaogaoDO::getAddtime));
    }
}
