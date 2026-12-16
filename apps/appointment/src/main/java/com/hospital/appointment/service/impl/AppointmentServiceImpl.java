package com.hospital.appointment.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.hospital.common.core.exception.BizException;
import com.hospital.common.core.result.ErrorCode;
import com.hospital.appointment.entity.YuyueguahaoDO;
import com.hospital.appointment.mapper.YuyueguahaoMapper;
import com.hospital.appointment.service.AppointmentService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class AppointmentServiceImpl implements AppointmentService {

    private final YuyueguahaoMapper mapper;

    @Override
    @Transactional
    public YuyueguahaoDO create(YuyueguahaoDO appointment) {
        // 真实业务逻辑：同一时间同一医师不能重复挂号
        long existing = mapper.selectCount(new LambdaQueryWrapper<YuyueguahaoDO>()
            .eq(YuyueguahaoDO::getYishixingming, appointment.getYishixingming())
            .eq(YuyueguahaoDO::getGuahaoshijian, appointment.getGuahaoshijian()));
        if (existing > 0) {
            throw new BizException(ErrorCode.DUPLICATE_REGISTRATION, "该时段医师已有预约");
        }
        appointment.setAddtime(LocalDateTime.now());
        appointment.setSfsh("否");
        appointment.setIspay("未支付");
        mapper.insert(appointment);
        log.info("[Appointment] created: id={}", appointment.getId());
        return appointment;
    }

    @Override
    public YuyueguahaoDO findById(Long id) {
        YuyueguahaoDO a = mapper.selectById(id);
        if (a == null) throw new BizException(ErrorCode.APPOINTMENT_NOT_FOUND);
        return a;
    }

    @Override
    public List<YuyueguahaoDO> list() {
        return mapper.selectList(new LambdaQueryWrapper<YuyueguahaoDO>().orderByDesc(YuyueguahaoDO::getAddtime));
    }

    /** 状态机: pending → paid */
    @Override
    @Transactional
    public YuyueguahaoDO markPaid(Long id) {
        YuyueguahaoDO a = findById(id);
        if ("已支付".equals(a.getIspay())) throw new BizException(ErrorCode.APPOINTMENT_PAID);
        a.setIspay("已支付");
        mapper.updateById(a);
        return a;
    }

    /** 状态机: pending → cancelled */
    @Override
    @Transactional
    public YuyueguahaoDO cancel(Long id) {
        YuyueguahaoDO a = findById(id);
        if ("已支付".equals(a.getIspay())) throw new BizException(ErrorCode.APPOINTMENT_PAID.code, "已支付的预约不可取消");
        a.setIspay("已取消");
        mapper.updateById(a);
        return a;
    }
}
