package com.hospital.department.controller;

import com.hospital.common.core.result.Result;
import com.hospital.department.entity.YishiDO;
import com.hospital.department.service.YishiService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/yishi")
@RequiredArgsConstructor
public class YishiController {
    private final YishiService yishiService;

    @GetMapping("/{id}")
    public Result<YishiDO> getById(@PathVariable Long id) {
        return Result.success(yishiService.findById(id));
    }

    @GetMapping("/gonghao/{gonghao}")
    public Result<YishiDO> getByGonghao(@PathVariable String gonghao) {
        return Result.success(yishiService.findByGonghao(gonghao));
    }

    @GetMapping("/list")
    public Result<List<YishiDO>> list() {
        return Result.success(yishiService.list());
    }

    @PostMapping
    public Result<YishiDO> register(@RequestBody YishiDO yishi) {
        return Result.success(yishiService.register(yishi));
    }

    @PutMapping
    public Result<Void> update(@RequestBody YishiDO yishi) {
        yishiService.update(yishi);
        return Result.success();
    }

    // Feign internal endpoint for Seata chain
    @GetMapping("/internal/verify/{gonghao}")
    public Result<YishiDO> verify(@PathVariable String gonghao) {
        return Result.success(yishiService.verifyAndGet(gonghao));
    }
}
