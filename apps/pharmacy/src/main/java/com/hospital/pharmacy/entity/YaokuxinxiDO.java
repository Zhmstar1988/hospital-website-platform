package com.hospital.pharmacy.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import java.time.LocalDate;
import java.time.LocalDateTime;

/** 药库信息 (原 yaokuxinxi) — shuliang 字段作为库存 */
@Data
@TableName("yaokuxinxi")
public class YaokuxinxiDO {
    @TableId(type = IdType.AUTO) private Long id;
    @TableField("addtime") private LocalDateTime addtime;
    @TableField("yaopinmingcheng") private String yaopinmingcheng;
    @TableField("yaopinleixing") private String yaopinleixing;
    @TableField("yaopinjieshao") private String yaopinjieshao;
    @TableField("zhuzhigongneng") private String zhuzhigongneng;
    @TableField("jiage") private Integer jiage;
    @TableField("zhuyishixiang") private String zhuyishixiang;
    @TableField("gongyingchangjia") private String gongyingchangjia;
    @TableField("shengchanriqi") private LocalDate shengchanriqi;
    @TableField("xiangqing") private String xiangqing;
    @TableField("tupian") private String tupian;
    /** 库存数量 (运行时扩展字段) */
    @TableField("shuliang") private Integer shuliang;
}
