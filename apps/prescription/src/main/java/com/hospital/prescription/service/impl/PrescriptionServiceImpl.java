package com.hospital.prescription.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.hospital.common.core.exception.BizException;
import com.hospital.common.core.result.ErrorCode;
import com.hospital.prescription.dto.PrescribePatientDTO;
import com.hospital.prescription.entity.JiaofeiqingdanDO;
import com.hospital.prescription.entity.YishikaiyaoDO;
import com.hospital.prescription.feign.DepartmentFeignClient;
import com.hospital.prescription.feign.PharmacyFeignClient;
import com.hospital.prescription.mapper.JiaofeiqingdanMapper;
import com.hospital.prescription.mapper.YishikaiyaoMapper;
import com.hospital.prescription.service.PrescriptionService;
import io.seata.spring.annotation.GlobalTransactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

/**
 * 处方服务 —— Seata AT 主协调者
 *
 * 分布式事务链: prescribePatient
 *   ├─ Step1: Feign → department-service 校验医师 (verifyAndGet)
 *   ├─ Step2: Feign → pharmacy-service 扣药品库存 (deductStock — Seata AT 分支)
 *   ├─ Step3: 本地事务 → INSERT yishikaiyao (处方明细)
 *   └─ Step4: 本地事务 → INSERT jiaofeiqingdan (缴费单)
 *
 * 任何一步失败 → Seata AT 自动执行 undo_log 回滚所有分支
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class PrescriptionServiceImpl implements PrescriptionService {

    private final YishikaiyaoMapper yishikaiyaoMapper;
    private final JiaofeiqingdanMapper jiaofeiqingdanMapper;
    private final DepartmentFeignClient departmentFeignClient;
    private final PharmacyFeignClient pharmacyFeignClient;

    /**
     * Seata AT 分布式事务主协调者
     * Transaction Name: "prescribePatient" (可在 Seata Server 控制台查询)
     */
    @Override
    @GlobalTransactional(
        name = "prescribePatient",       // Seata 事务名 —— 必须唯一
        rollbackFor = Exception.class,    // 任何异常都触发回滚
        timeoutMills = 30000               // 30s 超时
    )
    public YishikaiyaoDO prescribePatient(PrescribePatientDTO dto) {
        log.info("[Seata-START] prescribePatient, doctor={}, patient={}", dto.getYishigonghao(), dto.getZhanghao());

        // ===== Step 1: Feign 调用 department-service 校验医师 =====
        log.info("[Step1] verify doctor: {}", dto.getYishigonghao());
        var doctorResp = departmentFeignClient.verifyDoctor(dto.getYishigonghao());
        if (doctorResp == null || !doctorResp.isSuccess()) {
            throw new BizException(ErrorCode.DOCTOR_VERIFY_FAILED, "医师校验失败: " + dto.getYishigonghao());
        }

        // 医师校验通过，拿到医师姓名
        String yishixingming = "";
        Object doctorData = doctorResp.getData();
        if (doctorData instanceof java.util.Map) {
            Object name = ((java.util.Map<?, ?>) doctorData).get("yishixingming");
            if (name != null) yishixingming = name.toString();
        }

        // ===== Step 2: Feign 调用 pharmacy-service 逐个扣药品库存 =====
        int totalPrice = 0;
        for (PrescribePatientDTO.MedicineItem item : dto.getItems()) {
            log.info("[Step2] deduct stock: medicineId={}, qty={}", item.getYaopinId(), item.getShuliang());
            var stockResp = pharmacyFeignClient.deductStock(item.getYaopinId(), item.getShuliang());
            if (stockResp == null || !stockResp.isSuccess()) {
                throw new BizException(ErrorCode.STOCK_DEDUCT_FAILED,
                    "药品 " + item.getYaopinmingcheng() + " 库存扣减失败");
            }
            totalPrice += (item.getJiage() != null ? item.getJiage() : 0) * item.getShuliang();
        }

        // ===== Step 3: 本地事务 —— INSERT yishikaiyao 处方明细 =====
        YishikaiyaoDO prescription = new YishikaiyaoDO();
        prescription.setAddtime(LocalDateTime.now());
        prescription.setZhanghao(dto.getZhanghao());
        prescription.setXingming(dto.getXingming());
        prescription.setKeshibianhao(dto.getKeshibianhao());
        prescription.setKeshileixing(dto.getKeshileixing());
        prescription.setYishigonghao(dto.getYishigonghao());
        prescription.setYishixingming(yishixingming);
        prescription.setFuyongjiliang(dto.getFuyongjiliang());
        prescription.setFuyongzhouqi(dto.getFuyongzhouqi());
        prescription.setBeizhu(dto.getBeizhu());

        // 如果多药品，处方合并写一条（或多条）
        StringBuilder yaopinmingchengAll = new StringBuilder();
        StringBuilder yaopinleixingAll = new StringBuilder();
        int totalQty = 0;
        Long firstMedicineId = null;
        for (PrescribePatientDTO.MedicineItem item : dto.getItems()) {
            if (yaopinmingchengAll.length() > 0) yaopinmingchengAll.append("、");
            yaopinmingchengAll.append(item.getYaopinmingcheng());
            if (yaopinleixingAll.length() > 0) yaopinleixingAll.append("、");
            yaopinleixingAll.append(item.getYaopinleixing());
            totalQty += item.getShuliang();
            if (firstMedicineId == null) firstMedicineId = item.getYaopinId();
        }
        prescription.setYaopinmingcheng(yaopinmingchengAll.toString());
        prescription.setYaopinleixing(yaopinleixingAll.toString());
        prescription.setShuliang(totalQty);
        prescription.setYaopinid(firstMedicineId);

        yishikaiyaoMapper.insert(prescription);
        log.info("[Step3] prescription inserted: id={}", prescription.getId());

        // ===== Step 4: 本地事务 —— INSERT jiaofeiqingdan 缴费单 =====
        JiaofeiqingdanDO payment = new JiaofeiqingdanDO();
        payment.setAddtime(LocalDateTime.now());
        payment.setFeiyongbianhao("FD-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase());
        payment.setFeiyongxiangmu("药品费用: " + yaopinmingchengAll);
        payment.setFeiyongjiage(totalPrice);
        payment.setFeiyongxiangqing("由医师 " + yishixingming + " 开具");
        payment.setJianmianjine(0);
        payment.setShifujine(String.valueOf(totalPrice));
        payment.setZhanghao(dto.getZhanghao());
        payment.setXingming(dto.getXingming());
        payment.setSfsh("是");
        payment.setIspay("未支付");
        jiaofeiqingdanMapper.insert(payment);
        log.info("[Step4] payment inserted: id={}", payment.getId());

        log.info("[Seata-COMMIT] prescribePatient, prescriptionId={}, paymentId={}",
            prescription.getId(), payment.getId());
        return prescription;
    }

    @Override
    public YishikaiyaoDO findById(Long id) {
        return yishikaiyaoMapper.selectById(id);
    }

    @Override
    public List<YishikaiyaoDO> list() {
        return yishikaiyaoMapper.selectList(
            new LambdaQueryWrapper<YishikaiyaoDO>().orderByDesc(YishikaiyaoDO::getAddtime)
        );
    }

    @Override
    public List<YishikaiyaoDO> listByZhanghao(String zhanghao) {
        return yishikaiyaoMapper.selectList(
            new LambdaQueryWrapper<YishikaiyaoDO>().eq(YishikaiyaoDO::getZhanghao, zhanghao)
        );
    }
}
