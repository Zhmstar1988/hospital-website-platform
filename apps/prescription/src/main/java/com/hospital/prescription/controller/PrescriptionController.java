package com.hospital.prescription.controller;

import com.hospital.common.core.result.Result;
import com.hospital.prescription.dto.PrescribePatientDTO;
import com.hospital.prescription.entity.YishikaiyaoDO;
import com.hospital.prescription.service.PrescriptionService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/yishikaiyao")
@RequiredArgsConstructor
public class PrescriptionController {

    private final PrescriptionService prescriptionService;

    /**
     * 核心入口 —— Seata AT 分布式事务 prescribePatient
     * 链路: prescription → department(verify doctor) → pharmacy(deduct stock) → local INSERT
     */
    @PostMapping("/prescribe")
    public Result<YishikaiyaoDO> prescribe(@RequestBody PrescribePatientDTO dto) {
        return Result.success(prescriptionService.prescribePatient(dto));
    }

    @GetMapping("/{id}")
    public Result<YishikaiyaoDO> getById(@PathVariable Long id) {
        return Result.success(prescriptionService.findById(id));
    }

    @GetMapping("/list")
    public Result<List<YishikaiyaoDO>> list() {
        return Result.success(prescriptionService.list());
    }

    @GetMapping("/zhanghao/{zhanghao}")
    public Result<List<YishikaiyaoDO>> listByZhanghao(@PathVariable String zhanghao) {
        return Result.success(prescriptionService.listByZhanghao(zhanghao));
    }
}
