package com.baidu.feignservice;

import com.baidu.pojo.Role;
import com.baidu.pojo.User;
import com.baidu.utils.AjaxResult;
import jakarta.servlet.http.HttpSession;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.List;

@FeignClient(value = "shop-service",path = "/user")
public interface UserFeignService {
    @GetMapping("/toLogin")
    public List<Role> toLogin();

    @RequestMapping("/login")
    @ResponseBody
    public List<User> login(@RequestParam("name") String name,
                            @RequestParam("password") String password,
                            @RequestParam("roleId") String roleId
                           );
}
