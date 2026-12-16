package com.hospital.community.entity;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import java.time.LocalDateTime;

/** 关于我们 (原 guanyuwomen) */
@Data
@TableName("guanyuwomen")
public class GuanyuwomenDO {
    @TableId(type = IdType.AUTO) private Long id;
    @TableField("addtime") private LocalDateTime addtime;
    @TableField("yiyuanmingcheng") private String yiyuanmingcheng;
    @TableField("yiyuandizhi") private String yiyuandizhi;
    @TableField("yiyuanjianjie") private String yiyuanjianjie;
    @TableField("keshijieshao") private String keshijieshao;
    @TableField("lianxidianhua") private String lianxidianhua;
    @TableField("yiyuanyouxiang") private String yiyuanyouxiang;
    @TableField("xiangqing") private String xiangqing;
    @TableField("yiyuantupian") private String yiyuantupian;
}
