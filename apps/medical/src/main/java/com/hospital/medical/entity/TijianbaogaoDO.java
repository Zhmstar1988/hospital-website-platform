package com.hospital.medical.entity;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import java.time.LocalDateTime;

/** 体检报告 (原 tijianbaogao) */
@Data
@TableName("tijianbaogao")
public class TijianbaogaoDO {
    @TableId(type = IdType.AUTO) private Long id;
    @TableField("addtime") private LocalDateTime addtime;
    @TableField("zhanghao") private String zhanghao;
    @TableField("xingming") private String xingming;
    @TableField("keshibianhao") private String keshibianhao;
    @TableField("keshileixing") private String keshileixing;
    @TableField("tijianxiangmu") private String tijianxiangmu;
    @TableField("jiancejieguo") private String jiancejieguo;
    @TableField("tijianshijian") private LocalDateTime tijianshijian;
    @TableField("yichangxiangmu") private String yichangxiangmu;
    @TableField("baogaoshijian") private LocalDateTime baogaoshijian;
    @TableField("yishigonghao") private String yishigonghao;
    @TableField("yishixingming") private String yishixingming;
}
