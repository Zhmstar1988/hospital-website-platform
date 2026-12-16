package com.hospital.user.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.hospital.common.core.exception.BizException;
import com.hospital.common.core.result.ErrorCode;
import com.hospital.user.entity.YonghuDO;
import com.hospital.user.mapper.YonghuMapper;
import com.hospital.user.service.YonghuService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class YonghuServiceImpl implements YonghuService {

    private final YonghuMapper yonghuMapper;

    @Override
    public YonghuDO findById(Long id) {
        YonghuDO u = yonghuMapper.selectById(id);
        if (u == null) throw new BizException(ErrorCode.PATIENT_NOT_FOUND);
        return u;
    }

    @Override
    public YonghuDO findByZhanghao(String zhanghao) {
        return yonghuMapper.selectOne(
            new LambdaQueryWrapper<YonghuDO>().eq(YonghuDO::getZhanghao, zhanghao)
        );
    }

    @Override
    public List<YonghuDO> list(int page, int size) {
        Page<YonghuDO> p = new Page<>(page, size);
        return yonghuMapper.selectPage(p, new LambdaQueryWrapper<YonghuDO>().orderByDesc(YonghuDO::getAddtime))
            .getRecords();
    }

    @Override
    @Transactional
    public YonghuDO register(YonghuDO yonghu) {
        // 真实业务逻辑：zhanghao 唯一性校验
        YonghuDO exists = findByZhanghao(yonghu.getZhanghao());
        if (exists != null) {
            throw new BizException(ErrorCode.ACCOUNT_EXISTS);
        }
        if (yonghu.getZhanghao() == null || yonghu.getZhanghao().isBlank()) {
            throw new BizException(ErrorCode.BAD_REQUEST.code, "账号不能为空");
        }
        if (yonghu.getMima() == null || yonghu.getMima().isBlank()) {
            throw new BizException(ErrorCode.BAD_REQUEST.code, "密码不能为空");
        }
        yonghu.setAddtime(LocalDateTime.now());
        yonghuMapper.insert(yonghu);
        log.info("[Register] new user: {}", yonghu.getZhanghao());
        return yonghu;
    }

    @Override
    public YonghuDO login(String zhanghao, String mima) {
        YonghuDO u = findByZhanghao(zhanghao);
        if (u == null) throw new BizException(ErrorCode.INVALID_CREDENTIALS);
        if (!u.getMima().equals(mima)) throw new BizException(ErrorCode.INVALID_CREDENTIALS);
        return u;
    }

    @Override
    @Transactional
    public void update(YonghuDO yonghu) {
        YonghuDO existing = findById(yonghu.getId());
        if (yonghu.getXingming() != null) existing.setXingming(yonghu.getXingming());
        if (yonghu.getXingbie() != null) existing.setXingbie(yonghu.getXingbie());
        if (yonghu.getShouji() != null) existing.setShouji(yonghu.getShouji());
        if (yonghu.getYouxiang() != null) existing.setYouxiang(yonghu.getYouxiang());
        if (yonghu.getShenfenzheng() != null) existing.setShenfenzheng(yonghu.getShenfenzheng());
        yonghuMapper.updateById(existing);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        yonghuMapper.deleteById(findById(id).getId());
    }
}
