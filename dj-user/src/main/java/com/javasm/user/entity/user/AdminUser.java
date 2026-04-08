package com.javasm.user.entity.user;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;

@TableName("admin_user")
public class AdminUser {
    @TableId
    private Integer id;
    private String username;
    private String password;
}
