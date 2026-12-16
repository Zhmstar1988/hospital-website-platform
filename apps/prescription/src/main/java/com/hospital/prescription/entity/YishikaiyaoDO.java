package com.hospital.prescription.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import java.time.LocalDateTime;

/** 医师开药 (原 yishikaiyao) */
@Data
@TableName("yishikaiyao")
public class YishikaiyaoDO {
    @TableId(type = IdType.AUTO) private Long id;
    @TableField("addtime") private LocalDateTime addtime;
    @TableField("zhanghao") private String zhanghao;
    @TableField("xingming") private String xingming;
    @TableField("keshibianhao") private String keshibianhao;
    @TableField("keshileixing") private String keshileixing;
    @TableField("yaopinmingcheng") private String yaopinmingcheng;
    @TableField("yaopinleixing") private String yaopinleixing;
    @TableField("shuliang") private Integer shuliang;
    @TableField("fuyongjiliang") private String fuyongjiliang;
    @TableField("fuyongzhouqi") private String fuyongzhouqi;
    @TableField("beizhu") private String beizhu;
    @TableField("yishigonghao") private String yishigonghao;
    @TableField("yishixingming") private String yishixingming;
    /** 关联药品ID (Seata 链使用) */
    @TableField("yaopinid") private Long yaopinid;
}
