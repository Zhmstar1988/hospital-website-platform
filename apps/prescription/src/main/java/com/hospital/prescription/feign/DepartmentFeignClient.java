package com.hospital.prescription.feign;

import com.hospital.common.core.result.Result;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

/** Feign Client —— 调用 department-service 校验医师 */
@FeignClient(name = "department-service", path = "/yishi")
public interface DepartmentFeignClient {

    @GetMapping("/internal/verify/{gonghao}")
    Result<Object> verifyDoctor(@PathVariable("gonghao") String gonghao);
}
