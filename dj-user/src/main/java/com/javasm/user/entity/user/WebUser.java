package com.javasm.user.entity.user;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;

@TableName("web_user")
public class WebUser {
    @TableId
    private Integer id;

    private String accountName;

    private String accountPwd;

    private String nickName;

    private Integer gender;

    private String avatarUrl;

    private String phone;
}
