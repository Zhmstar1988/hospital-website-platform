package com.hospital.appointment.controller;
import com.hospital.common.core.result.Result;
import com.hospital.appointment.entity.YuyueguahaoDO;
import com.hospital.appointment.service.AppointmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/yuyueguahao")
@RequiredArgsConstructor
public class AppointmentController {
    private final AppointmentService appointmentService;

    @PostMapping
    public Result<YuyueguahaoDO> create(@RequestBody YuyueguahaoDO a) {
        return Result.success(appointmentService.create(a));
    }

    @GetMapping("/{id}")
    public Result<YuyueguahaoDO> getById(@PathVariable Long id) {
        return Result.success(appointmentService.findById(id));
    }

    @GetMapping("/list")
    public Result<List<YuyueguahaoDO>> list() {
        return Result.success(appointmentService.list());
    }

    @PostMapping("/{id}/pay")
    public Result<YuyueguahaoDO> markPaid(@PathVariable Long id) {
        return Result.success(appointmentService.markPaid(id));
    }

    @PostMapping("/{id}/cancel")
    public Result<YuyueguahaoDO> cancel(@PathVariable Long id) {
        return Result.success(appointmentService.cancel(id));
    }
}
