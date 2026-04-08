package com.javasm.user.service.userservice.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.javasm.common.entity.user.WebUserDTO;
import com.javasm.common.utils.BeanUtils;
import com.javasm.common.utils.CollectUtils;
import com.javasm.user.entity.user.WebUser;
import com.javasm.user.mapper.usermapper.WebUserMapper;
import com.javasm.user.service.userservice.WebUserService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class WebUserServiceImpl extends ServiceImpl<WebUserMapper, WebUser> implements WebUserService {
    @Override
    public WebUserDTO getByUserName(String userName) {
        QueryWrapper<WebUser> queryWrapper =new QueryWrapper<>();
        queryWrapper.eq("account_name",userName);
        List<WebUser> users =getBaseMapper().selectList(queryWrapper);
        return CollectUtils.isEmpty(users) ? null : BeanUtils.copyBean(users.get(0), WebUserDTO.class);
    }
}
