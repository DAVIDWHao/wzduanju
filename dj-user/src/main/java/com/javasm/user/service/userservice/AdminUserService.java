package com.javasm.user.service.userservice;

import com.baomidou.mybatisplus.extension.service.IService;
import com.javasm.common.entity.user.AdminUserDTO;
import com.javasm.user.entity.user.AdminUser;

public interface AdminUserService extends IService<AdminUser> {
    AdminUserDTO getByUserName(String username);
}
