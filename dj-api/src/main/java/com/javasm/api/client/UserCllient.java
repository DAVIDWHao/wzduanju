package com.javasm.api.client;

import com.javasm.common.entity.user.AdminUserDTO;
import com.javasm.common.entity.user.WebUserDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@FeignClient(value = "dj-user-service",path = "/user")
public interface UserCllient {
    @GetMapping("/getAdminUser")
    AdminUserDTO getAdminUser(@RequestParam String userName);
    @GetMapping("/getWebUser")
    WebUserDTO getWebUser(@RequestParam String userName);

}
