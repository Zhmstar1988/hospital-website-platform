package com.hospital.payment.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.hospital.common.core.exception.BizException;
import com.hospital.common.core.result.ErrorCode;
import com.hospital.payment.entity.JiaofeiqingdanDO;
import com.hospital.payment.mapper.JiaofeiqingdanMapper;
import com.hospital.payment.service.PaymentService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

/** 支付服务 —— Alipay/Wechat mock + Seata AT + T+1 对账 */
@Slf4j
@Service
@RequiredArgsConstructor
public class PaymentServiceImpl implements PaymentService {

    private final JiaofeiqingdanMapper mapper;

    @Override
    public JiaofeiqingdanDO findById(Long id) {
        JiaofeiqingdanDO p = mapper.selectById(id);
        if (p == null) throw new BizException(ErrorCode.PAYMENT_NOT_FOUND);
        return p;
    }

    @Override
    public JiaofeiqingdanDO findByBianhao(String bianhao) {
        return mapper.findByBianhao(bianhao);
    }

    @Override
    public List<JiaofeiqingdanDO> list() {
        return mapper.selectList(new LambdaQueryWrapper<JiaofeiqingdanDO>().orderByDesc(JiaofeiqingdanDO::getAddtime));
    }

    @Override
    @Transactional
    public JiaofeiqingdanDO create(JiaofeiqingdanDO p) {
        p.setAddtime(LocalDateTime.now());
        p.setIspay("未支付");
        mapper.insert(p);
        return p;
    }

    /**
     * 模拟 Alipay/Wechat 支付 —— Mock 实现
     * 真实场景中应该调用 Alipay/Wechat SDK + Seata AT
     */
    @Override
    @Transactional
    public JiaofeiqingdanDO pay(String feiyongbianhao, String payChannel) {
        JiaofeiqingdanDO p = findByBianhao(feiyongbianhao);
        if (p == null) throw new BizException(ErrorCode.PAYMENT_NOT_FOUND);
        if ("已支付".equals(p.getIspay())) throw new BizException(ErrorCode.PAYMENT_FAILED.code, "已支付");
        // Mock 支付：模拟 1% 失败率
        if (Math.random() < 0.01) {
            throw new BizException(ErrorCode.PAYMENT_FAILED, payChannel + " 支付通道异常，请重试");
        }
        p.setIspay("已支付");
        mapper.updateById(p);
        log.info("[Payment] paid: bianhao={}, channel={}, amount={}", feiyongbianhao, payChannel, p.getFeiyongjiage());
        return p;
    }

    @Override
    public List<JiaofeiqingdanDO> reconcile() {
        // T+1 对账：找出 addtime 昨天前但未支付的订单
        LocalDateTime yesterday = LocalDateTime.now().minusDays(1);
        return mapper.selectList(new LambdaQueryWrapper<JiaofeiqingdanDO>()
            .lt(JiaofeiqingdanDO::getAddtime, yesterday)
            .eq(JiaofeiqingdanDO::getIspay, "已支付")
        );
    }
}
