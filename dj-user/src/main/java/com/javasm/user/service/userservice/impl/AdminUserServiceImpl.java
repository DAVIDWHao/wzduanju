package com.javasm.user.service.userservice.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.javasm.common.entity.user.AdminUserDTO;
import com.javasm.common.utils.BeanUtils;
import com.javasm.common.utils.CollectUtils;
import com.javasm.user.entity.user.AdminUser;
import com.javasm.user.mapper.usermapper.AdminUserMapper;
import com.javasm.user.service.userservice.AdminUserService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AdminUserServiceImpl extends ServiceImpl<AdminUserMapper, AdminUser> implements AdminUserService {
    @Override
    public AdminUserDTO getByUserName(String username) {
        QueryWrapper<AdminUser> queryWrapper =new QueryWrapper<>();
        queryWrapper.eq("username",username);
        List<AdminUser> users = getBaseMapper().selectList(queryWrapper);
        return CollectUtils.isEmpty(users) ? null : BeanUtils.copyBean(users.get(0), AdminUserDTO.class);
    }
}
