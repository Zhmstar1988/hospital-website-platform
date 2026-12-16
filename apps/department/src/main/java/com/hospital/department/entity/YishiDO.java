package com.hospital.department.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import java.time.LocalDateTime;

/** 医师 (原 yishi) */
@Data
@TableName("yishi")
public class YishiDO {
    @TableId(type = IdType.AUTO) private Long id;
    @TableField("addtime") private LocalDateTime addtime;
    @TableField("yishigonghao") private String yishigonghao;
    @TableField("mima") private String mima;
    @TableField("yishixingming") private String yishixingming;
    @TableField("xingbie") private String xingbie;
    @TableField("zhicheng") private String zhicheng;
    @TableField("shouji") private String shouji;
    @TableField("youxiang") private String youxiang;
    @TableField("shenfenzheng") private String shenfenzheng;
    @TableField("tupian") private String tupian;
}
