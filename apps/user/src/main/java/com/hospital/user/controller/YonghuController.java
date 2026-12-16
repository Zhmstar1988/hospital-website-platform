package com.hospital.user.controller;

import com.hospital.common.core.result.Result;
import com.hospital.user.entity.YonghuDO;
import com.hospital.user.service.YonghuService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/yonghu")
@RequiredArgsConstructor
public class YonghuController {

    private final YonghuService yonghuService;

    @GetMapping("/{id}")
    public Result<YonghuDO> getById(@PathVariable Long id) {
        return Result.success(yonghuService.findById(id));
    }

    @GetMapping("/zhanghao/{zhanghao}")
    public Result<YonghuDO> getByZhanghao(@PathVariable String zhanghao) {
        return Result.success(yonghuService.findByZhanghao(zhanghao));
    }

    @GetMapping("/list")
    public Result<List<YonghuDO>> list(
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "10") int size) {
        return Result.success(yonghuService.list(page, size));
    }

    @PostMapping
    public Result<YonghuDO> create(@RequestBody YonghuDO yonghu) {
        return Result.success(yonghuService.register(yonghu));
    }

    @PostMapping("/login")
    public Result<YonghuDO> login(@RequestParam String zhanghao, @RequestParam String mima) {
        return Result.success(yonghuService.login(zhanghao, mima));
    }

    @PutMapping
    public Result<Void> update(@RequestBody YonghuDO yonghu) {
        yonghuService.update(yonghu);
        return Result.success();
    }

    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        yonghuService.delete(id);
        return Result.success();
    }

    // Feign internal endpoint
    @GetMapping("/internal/{id}")
    public Result<YonghuDO> internalGetById(@PathVariable Long id) {
        return Result.success(yonghuService.findById(id));
    }
}
