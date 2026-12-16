package com.hospital.department.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import java.time.LocalDateTime;

/** 门诊信息 (原 menzhenxinxi) */
@Data
@TableName("menzhenxinxi")
public class MenzhenxinxiDO {
    @TableId(type = IdType.AUTO) private Long id;
    @TableField("addtime") private LocalDateTime addtime;
    @TableField("keshibianhao") private String keshibianhao;
    @TableField("keshileixing") private String keshileixing;
    @TableField("yishixingming") private String yishixingming;
    @TableField("zhicheng") private String zhicheng;
    @TableField("zhuanyetezhang") private String zhuanyetezhang;
    @TableField("guahaofei") private Integer guahaofei;
    @TableField("xiangqing") private String xiangqing;
    @TableField("zhibanbiao") private String zhibanbiao;
    @TableField("tupian") private String tupian;
}
