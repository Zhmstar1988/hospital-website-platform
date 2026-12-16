package com.hospital.appointment.service;

import com.hospital.appointment.entity.YuyueguahaoDO;
import java.util.List;

public interface AppointmentService {
    YuyueguahaoDO create(YuyueguahaoDO appointment);
    YuyueguahaoDO findById(Long id);
    List<YuyueguahaoDO> list();
    /** 状态机: pending → paid */
    YuyueguahaoDO markPaid(Long id);
    /** 状态机: pending → cancelled */
    YuyueguahaoDO cancel(Long id);
}
