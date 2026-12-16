package com.hospital.prescription.feign;

import com.hospital.common.core.result.Result;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

/** Feign Client —— 调用 pharmacy-service 扣药品库存 */
@FeignClient(name = "pharmacy-service", path = "/yaokuxinxi")
public interface PharmacyFeignClient {

    @PostMapping("/{id}/deduct")
    Result<Void> deductStock(@PathVariable("id") Long id, @RequestParam("qty") int qty);

    @GetMapping("/internal/{id}")
    Result<Object> getById(@PathVariable("id") Long id);
}
