package com.hospital.user.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 用户表 (原 yonghu)
 */
@Data
@TableName("yonghu")
public class YonghuDO {
    @TableId(type = IdType.AUTO)
    private Long id;

    @TableField("addtime")
    private LocalDateTime addtime;

    @TableField("zhanghao")
    private String zhanghao;

    @TableField("mima")
    private String mima;

    @TableField("xingming")
    private String xingming;

    @TableField("xingbie")
    private String xingbie;

    @TableField("shouji")
    private String shouji;

    @TableField("youxiang")
    private String youxiang;

    @TableField("shenfenzheng")
    private String shenfenzheng;
}
