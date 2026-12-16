package com.hospital.appointment.entity;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import java.time.LocalDateTime;

/** 预约挂号 (原 yuyueguahao) + 状态机: pending/paid/completed/cancelled */
@Data
@TableName("yuyueguahao")
public class YuyueguahaoDO {
    @TableId(type = IdType.AUTO) private Long id;
    @TableField("addtime") private LocalDateTime addtime;
    @TableField("keshibianhao") private String keshibianhao;
    @TableField("keshileixing") private String keshileixing;
    @TableField("yishixingming") private String yishixingming;
    @TableField("guahaofei") private Integer guahaofei;
    @TableField("guahaoshijian") private LocalDateTime guahaoshijian;
    @TableField("beizhu") private String beizhu;
    @TableField("shouji") private String shouji;
    @TableField("zhanghao") private String zhanghao;
    @TableField("sfsh") private String sfsh;
    @TableField("shhf") private String shhf;
    @TableField("ispay") private String ispay;
}
