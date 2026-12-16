package com.hospital.community.entity;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import java.time.LocalDateTime;

/** 系统公告 (原 news) */
@Data
@TableName("news")
public class NewsDO {
    @TableId(type = IdType.AUTO) private Long id;
    @TableField("addtime") private LocalDateTime addtime;
    @TableField("title") private String title;
    @TableField("introduction") private String introduction;
    @TableField("picture") private String picture;
    @TableField("content") private String content;
}
