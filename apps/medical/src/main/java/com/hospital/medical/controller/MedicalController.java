package com.hospital.medical.controller;
import com.hospital.common.core.result.Result;
import com.hospital.medical.entity.MenzhenxinxiDO;
import com.hospital.medical.entity.TijianbaogaoDO;
import com.hospital.medical.service.MedicalService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/medical")
@RequiredArgsConstructor
public class MedicalController {
    private final MedicalService medicalService;

    @GetMapping("/menzhen/list")
    public Result<List<MenzhenxinxiDO>> listMenzhen() { return Result.success(medicalService.listMenzhen()); }

    @GetMapping("/menzhen/{id}")
    public Result<MenzhenxinxiDO> getMenzhen(@PathVariable Long id) { return Result.success(medicalService.getMenzhenById(id)); }

    @PostMapping("/menzhen")
    public Result<MenzhenxinxiDO> saveMenzhen(@RequestBody MenzhenxinxiDO m) { return Result.success(medicalService.saveMenzhen(m)); }

    @GetMapping("/tijian/list")
    public Result<List<TijianbaogaoDO>> listTijian() { return Result.success(medicalService.listTijian()); }

    @GetMapping("/tijian/{id}")
    public Result<TijianbaogaoDO> getTijian(@PathVariable Long id) { return Result.success(medicalService.getTijianById(id)); }

    @PostMapping("/tijian")
    public Result<TijianbaogaoDO> saveTijian(@RequestBody TijianbaogaoDO t) { return Result.success(medicalService.saveTijian(t)); }

    @GetMapping("/tijian/search")
    public Result<List<TijianbaogaoDO>> search(@RequestParam String zhanghao) { return Result.success(medicalService.searchByZhanghao(zhanghao)); }
}
