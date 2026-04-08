package com.javasm.user.service.userservice;

import com.baomidou.mybatisplus.extension.service.IService;
import com.javasm.common.entity.user.WebUserDTO;
import com.javasm.user.entity.user.WebUser;

public interface WebUserService extends IService<WebUser> {
    WebUserDTO getByUserName(String userName);
}
