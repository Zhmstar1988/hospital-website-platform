package com.hospital.prescription.dto;

import lombok.Data;
import java.util.List;

@Data
public class PrescribePatientDTO {
    /** 患者账号 */
    private String zhanghao;
    /** 患者姓名 */
    private String xingming;
    /** 科室编号 */
    private String keshibianhao;
    /** 科室类型 */
    private String keshileixing;
    /** 医师工号 */
    private String yishigonghao;
    /** 服用剂量 */
    private String fuyongjiliang;
    /** 服用周期 */
    private String fuyongzhouqi;
    /** 备注 */
    private String beizhu;
    /** 药品列表 */
    private List<MedicineItem> items;

    @Data
    public static class MedicineItem {
        /** 药品ID (yaokuxinxi.id) */
        private Long yaopinId;
        /** 药品名称 */
        private String yaopinmingcheng;
        /** 药品类型 */
        private String yaopinleixing;
        /** 数量 */
        private Integer shuliang;
        /** 药品单价 */
        private Integer jiage;
    }
}
