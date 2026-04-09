package com.javasm.auth.login.service;

import com.javasm.api.client.UserClient;
import com.javasm.auth.login.LoginUser;
import com.javasm.common.entity.user.AdminUserDTO;
import com.javasm.common.entity.user.WebUserDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Component;

@Component
public class LoginUserService implements UserDetailsService {
    @Autowired
    private  UserClient userClient;
    /**
     * 根据用户名查询用户对象
     * @param param 前端传的用户名
     * @return
     * @throws UsernameNotFoundException
     */
    @Override
    public UserDetails loadUserByUsername(String param) throws UsernameNotFoundException {
        String[] arr = param.split("--");
        String username = arr[0];
        String type = arr[1];
        LoginUser loginUser =new LoginUser();
        if(type.equals("0")){
            AdminUserDTO user =userClient.getAdminUser(username);
            if (user == null){
                throw  new UsernameNotFoundException("用户不存在");
            }
            loginUser.setAdminUser(user);

        }else {
            WebUserDTO user =userClient.getWebUser(username);
            if(user == null){
                throw  new UsernameNotFoundException("用户不存在");
            }
            loginUser.setWebUser(user);
        }
        return loginUser;
    }

}
