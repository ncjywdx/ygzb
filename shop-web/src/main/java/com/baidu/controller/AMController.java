package com.baidu.controller;


import com.baidu.config.PageResult;
import com.baidu.feignservice.AMFeignService;
import com.baidu.pojo.User;
import com.baidu.utils.AjaxResult;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@Controller
@RequestMapping("/am")
public class AMController {
    @Autowired
    private AMFeignService amFeignService;

    @RequestMapping("/toAMList")
    public String toList(HttpSession httpSession) {
        User user=(User)httpSession.getAttribute("user");
        System.out.println("------------------进入了toAMList方法-------------------------");
        Integer roleId = user.getRoleId();
        if (roleId==1){
            return "/am/list";
        }

        return "/error";
    }

    @ResponseBody
    @PostMapping("/amList")
    public Map<String, Object> list(
            @RequestParam(required = false) String username,
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "5") int limit
            ) {
        System.out.println("------------------进入了list方法-------------------------");
        return amFeignService.list(username,page,limit);

    }


    //跳转编辑页面
    @RequestMapping("/toEditAM/{id}")
    public String toEditRole(@PathVariable Integer id, Model model){
        System.out.println("------------------进入了编辑跳转方法-------------------------");
//        User user = userService.getById(id);
        User user = amFeignService.toEditRole(id);
        if (user == null) {
            return "error/404";  // 用户不存在
        }
        model.addAttribute("user", user);
        return "am/edit";
    }

    @ResponseBody
    @Transactional
    @PostMapping("/editAM")
    public AjaxResult editAM(@RequestBody User user) {
        System.out.println("------------------进入了编辑方法-------------------------");
        System.out.println("修改的用户信息：" + user);
//        boolean success = userService.updateById(user);
        boolean success = amFeignService.editAM(user);
        if (success) {
            return AjaxResult.right("修改成功");
        } else {
            return AjaxResult.error("修改失败");
        }
    }
}
