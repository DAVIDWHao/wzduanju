package com.javasm.user.controller.usercontroller;

import com.javasm.common.entity.user.AdminUserDTO;
import com.javasm.common.entity.user.WebUserDTO;
import com.javasm.user.service.userservice.AdminUserService;
import com.javasm.user.service.userservice.WebUserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
@RequestMapping("/user")
@RestController
public class UserController {
    @Autowired
    private WebUserService webUserService;
    @Autowired
    private AdminUserService adminUserService;
    @GetMapping("/getAdminUser")
    public AdminUserDTO getAdminUser(String userName){
        return adminUserService.getByUserName(userName);
    }
    @GetMapping("/getWebUser")
    public WebUserDTO getWebUser(String userName){
        return  webUserService.getByUserName(userName);
    }
}
