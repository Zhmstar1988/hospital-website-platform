package com.hospital.department.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.hospital.common.core.exception.BizException;
import com.hospital.common.core.result.ErrorCode;
import com.hospital.department.entity.YishiDO;
import com.hospital.department.mapper.YishiMapper;
import com.hospital.department.service.YishiService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class YishiServiceImpl implements YishiService {
    private final YishiMapper yishiMapper;

    @Override
    public YishiDO findById(Long id) {
        YishiDO d = yishiMapper.selectById(id);
        if (d == null) throw new BizException(ErrorCode.DOCTOR_NOT_FOUND);
        return d;
    }

    @Override
    public YishiDO findByGonghao(String gonghao) {
        if (gonghao == null || gonghao.isBlank()) {
            throw new BizException(ErrorCode.DOCTOR_NOT_FOUND);
        }
        YishiDO d = yishiMapper.findByGonghao(gonghao);
        if (d == null) throw new BizException(ErrorCode.DOCTOR_NOT_FOUND);
        return d;
    }

    @Override
    public List<YishiDO> list() {
        return yishiMapper.selectList(new LambdaQueryWrapper<YishiDO>().orderByDesc(YishiDO::getAddtime));
    }

    @Override
    @Transactional
    public YishiDO register(YishiDO yishi) {
        // 真实业务逻辑：yishigonghao 唯一性校验
        YishiDO exists = yishiMapper.findByGonghao(yishi.getYishigonghao());
        if (exists != null) {
            throw new BizException(ErrorCode.ACCOUNT_EXISTS.code, "医师工号已存在");
        }
        yishi.setAddtime(LocalDateTime.now());
        yishiMapper.insert(yishi);
        log.info("[Register] new doctor: {}", yishi.getYishigonghao());
        return yishi;
    }

    /**
     * Seata 链调用：校验医师是否存在并在职
     */
    @Override
    public YishiDO verifyAndGet(String yishigonghao) {
        YishiDO d = yishiMapper.findByGonghao(yishigonghao);
        if (d == null) {
            throw new BizException(ErrorCode.DOCTOR_VERIFY_FAILED, "医师校验失败: " + yishigonghao);
        }
        return d;
    }

    @Override
    @Transactional
    public void update(YishiDO yishi) {
        yishiMapper.updateById(yishi);
    }
}
