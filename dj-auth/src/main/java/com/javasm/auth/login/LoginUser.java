package com.javasm.auth.login;

import com.javasm.common.entity.user.AdminUserDTO;
import com.javasm.common.entity.user.WebUserDTO;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;

/**
 * UserDetails 是spring security提供的一个接口，目的是封装登录的用户
 * 需要实现这个接口，复写其中的方法，框架会自动调用这些方法做一些处理
 */
public class LoginUser implements UserDetails {

    private AdminUserDTO adminUser;


    private WebUserDTO webUser;

    /**
     * 返回用户密码
     * @return
     */
    @Override
    public String getPassword() {
        if(adminUser != null){
            return adminUser.getPassword();
        }else{
            return webUser.getAccountPwd();
        }
    }

    /**
     * 返回用户名
     * @return
     */
    @Override
    public String getUsername() {
        if(adminUser != null){
            return adminUser.getUsername();
        }else {
            return webUser.getAccountName();
        }
    }

    /**
     * 用户是否过期，可以根据用户的信息判断是否过期
     * @return
     *  false 表示用户过期，不可登陆
     *  true 可以登陆
     */
    @Override
    public boolean isAccountNonExpired() {
        return true;
    }


    /**
     * 用户是否锁定，可以根据用户的信息判断是否锁定
     * @return
     *  false 用户锁定，不可登陆
     *  true 没有锁定，可以登陆
     */
    @Override
    public boolean isAccountNonLocked() {
        return true;
    }

    /**
     * 用户密码是否过期
     * @return
     *  false 表示过期，不可登陆
     *  true 没有过期，可以登陆
     */
    @Override
    public boolean isCredentialsNonExpired() {
        return true;
    }

    /**
     * 用户是否禁用
     * @return
     *  false 用户禁用，不可登陆
     *  true 没有禁用，可以登陆
     */
    @Override
    public boolean isEnabled() {
        return true;
    }

    /**
     * 返回这个用户的权限列表
     * @return
     */
    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return null;
    }

    public AdminUserDTO getAdminUser() {
        return adminUser;
    }

    public void setAdminUser(AdminUserDTO adminUser) {
        this.adminUser = adminUser;
    }

    public WebUserDTO getWebUser() {
        return webUser;
    }

    public void setWebUser(WebUserDTO webUser) {
        this.webUser = webUser;
    }
}

