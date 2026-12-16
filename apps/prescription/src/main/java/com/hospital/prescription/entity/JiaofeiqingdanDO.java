package com.hospital.prescription.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import java.time.LocalDateTime;

/** 缴费清单 (原 jiaofeiqingdan) */
@Data
@TableName("jiaofeiqingdan")
public class JiaofeiqingdanDO {
    @TableId(type = IdType.AUTO) private Long id;
    @TableField("addtime") private LocalDateTime addtime;
    @TableField("feiyongbianhao") private String feiyongbianhao;
    @TableField("feiyongxiangmu") private String feiyongxiangmu;
    @TableField("feiyongjiage") private Integer feiyongjiage;
    @TableField("feiyongxiangqing") private String feiyongxiangqing;
    @TableField("jianmianjine") private Integer jianmianjine;
    @TableField("jianmianyuanyin") private String jianmianyuanyin;
    @TableField("shifujine") private String shifujine;
    @TableField("zhanghao") private String zhanghao;
    @TableField("xingming") private String xingming;
    @TableField("sfsh") private String sfsh;
    @TableField("shhf") private String shhf;
    @TableField("ispay") private String ispay;
}
