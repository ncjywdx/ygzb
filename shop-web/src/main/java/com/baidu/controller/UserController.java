package com.baidu.controller;

//
//import com.baidu.myshop.pojo.Role;
//import com.baidu.myshop.pojo.User;
//import com.baidu.myshop.service.RoleService;
//import com.baidu.myshop.service.UserService;
//import com.baidu.myshop.utils.AjaxResult;

import com.baidu.feignservice.RoleFeignService;
import com.baidu.feignservice.UserFeignService;
import com.baidu.pojo.Role;
import com.baidu.pojo.User;
import com.baidu.utils.AjaxResult;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;

import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.List;

/**
 * <p>
 *  前端控制器
 * </p>
 *
 * @author xiaoye
 * @since 2025-04-15
 */
@Controller
@RequestMapping("/user")
public class UserController {
    @Autowired
    private UserFeignService userFeignService;



    @RequestMapping("/toLogin")
    public String to1(Model model){

        System.out.println("进入toLogin方法");
//        List<Role> list=roleFeignService.getAllRole();
        List<Role> list=userFeignService.toLogin();

       model.addAttribute("list",list);
        return "user/login";
    }

@RequestMapping("/login")
@ResponseBody
public AjaxResult login(@RequestParam String name,
                        @RequestParam String password,
                        @RequestParam String roleId,
                        HttpSession session
                        ) {
    System.out.println("进入login方法");
    List<User> selectlist = userFeignService.login(name, password, roleId);
    if (selectlist != null && !selectlist.isEmpty()) {
        session.setAttribute("user", selectlist.get(0));  // 存单个 user 即可
        return AjaxResult.right("登陆成功");
    } else {
        return AjaxResult.error("账号或密码错误，或不是对应角色用户");
    }
}
    @RequestMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/user/toLogin";
    }
}
