package com.baidu.controller;

import com.baidu.pojo.Role;
import com.baidu.pojo.User;
import com.baidu.service.RoleService;
import com.baidu.service.UserService;
import com.baidu.utils.AjaxResult;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/user")
public class UserController {
    @Autowired
    private RoleService roleService;
    @Autowired
    private UserService userService;
    //    查询所有角色

    @GetMapping("/toLogin")
    public List<Role> toLogin(){
        System.out.println("查询所有角色");
        List<Role> list = roleService.list();
        return list;
    }
    @RequestMapping("/login")
    @ResponseBody
    public List<User> login(@RequestParam String name,
                            @RequestParam String password,
                            @RequestParam String roleId
                           ) {


        List<User> selectlist = null;

        switch (roleId) {
            case "1":  // 管理员
                selectlist = userService.selectlist(1, name, password);
                break;
            case "2":  // 部门经理
                selectlist = userService.selectlist(2, name, password);
                break;
            case "3":  // 员工
                selectlist = userService.selectlist(3, name, password);
                break;

        }
            return selectlist;

    }
}
