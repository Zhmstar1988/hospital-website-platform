package com.hospital.pharmacy.controller;

import com.hospital.common.core.result.Result;
import com.hospital.pharmacy.entity.YaokuxinxiDO;
import com.hospital.pharmacy.service.YaokuxinxiService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/yaokuxinxi")
@RequiredArgsConstructor
public class YaokuxinxiController {

    private final YaokuxinxiService yaokuxinxiService;

    @GetMapping("/{id}")
    public Result<YaokuxinxiDO> getById(@PathVariable Long id) {
        return Result.success(yaokuxinxiService.findById(id));
    }

    /**
     * Seata AT 分支入口 —— prescription-service Feign 调用
     */
    @PostMapping("/{id}/deduct")
    public Result<Void> deductStock(@PathVariable Long id, @RequestParam int qty) {
        yaokuxinxiService.deductStock(id, qty);
        return Result.success();
    }

    @PostMapping("/{id}/add")
    public Result<Void> addStock(@PathVariable Long id, @RequestParam int qty) {
        yaokuxinxiService.addStock(id, qty);
        return Result.success();
    }

    // Feign internal endpoint for idempotent lookup
    @GetMapping("/internal/{id}")
    public Result<YaokuxinxiDO> internalGetById(@PathVariable Long id) {
        return Result.success(yaokuxinxiService.findById(id));
    }
}
