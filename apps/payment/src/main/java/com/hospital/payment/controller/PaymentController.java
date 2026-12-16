package com.hospital.payment.controller;
import com.hospital.common.core.result.Result;
import com.hospital.payment.entity.JiaofeiqingdanDO;
import com.hospital.payment.service.PaymentService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/jiaofeiqingdan")
@RequiredArgsConstructor
public class PaymentController {
    private final PaymentService paymentService;

    @GetMapping("/{id}")
    public Result<JiaofeiqingdanDO> getById(@PathVariable Long id) {
        return Result.success(paymentService.findById(id));
    }

    @GetMapping("/bianhao/{bianhao}")
    public Result<JiaofeiqingdanDO> getByBianhao(@PathVariable String bianhao) {
        return Result.success(paymentService.findByBianhao(bianhao));
    }

    @GetMapping("/list")
    public Result<List<JiaofeiqingdanDO>> list() {
        return Result.success(paymentService.list());
    }

    @PostMapping
    public Result<JiaofeiqingdanDO> create(@RequestBody JiaofeiqingdanDO p) {
        return Result.success(paymentService.create(p));
    }

    /** Mock 支付入口 */
    @PostMapping("/pay/{bianhao}")
    public Result<JiaofeiqingdanDO> pay(@PathVariable String bianhao,
                                          @RequestParam(defaultValue = "ALIPAY") String channel) {
        return Result.success(paymentService.pay(bianhao, channel));
    }

    /** T+1 对账手动触发 */
    @PostMapping("/reconcile")
    public Result<List<JiaofeiqingdanDO>> reconcile() {
        return Result.success(paymentService.reconcile());
    }
}
