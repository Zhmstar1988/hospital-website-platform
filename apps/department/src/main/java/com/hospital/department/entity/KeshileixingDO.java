package com.hospital.department.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import java.time.LocalDateTime;

/** 科室类型 (原 keshileixing) */
@Data
@TableName("keshileixing")
public class KeshileixingDO {
    @TableId(type = IdType.AUTO) private Long id;
    @TableField("addtime") private LocalDateTime addtime;
    @TableField("leixing") private String leixing;
}
