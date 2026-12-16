package com.hospital.auth.entity;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import java.time.LocalDateTime;

/** 管理员 (原 users) */
@Data
@TableName("users")
public class UsersDO {
    @TableId(type = IdType.AUTO) private Long id;
    @TableField("username") private String username;
    @TableField("password") private String password;
    @TableField("role") private String role;
    @TableField("addtime") private LocalDateTime addtime;
}
