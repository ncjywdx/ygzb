package com.baidu.controller;


import com.baidu.feignservice.RoleFeignService;
import com.baidu.feignservice.UserFeignService;
import com.baidu.pojo.User;
import com.baidu.utils.AjaxResult;
import com.baomidou.mybatisplus.core.metadata.IPage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;

import org.springframework.transaction.annotation.Transactional;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Controller
@RequestMapping("/role")
public class RoleController {

    @Autowired
    private UserFeignService userFeignService;
    @Autowired
    private RoleFeignService roleFeignService;

    // 跳转到角色列表页
    @RequestMapping("/toRoleList")
    public String toList() {
        return "role/list";
    }

    // 处理角色列表数据请求（分页+搜索）
    @ResponseBody
    @PostMapping("/roleList")
    public Map<String, Object> list(
            @RequestParam(required = false) Integer roleId,
            @RequestParam(required = false) String username,
            @RequestParam(required = false) String password,
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "5") int limit) {

//        // 获取分页数据
//        IPage<User> userPage = userService.getUsersByCriteria1(roleId, username, password, page, limit);
        return  roleFeignService.list(roleId, username, password, page, limit);


    }


    // 跳转到添加角色页面
    @RequestMapping("/toAddRole")
    public String toAdd() {
        return "role/add";
    }

    // 保存添加角色的数据
    @ResponseBody
    @PostMapping("/addRole")
    public AjaxResult addRole(@RequestBody User user) {
        // 直接调用服务层的方法
//        return userService.addRole(user);
        return roleFeignService.addRole(user);
    }

    // 跳转到编辑角色页面
    @RequestMapping("/toEditRole/{id}")
    public String toEditRole(@PathVariable Integer id, Model model) {
        User user = roleFeignService.toEditRole(id);
//        User user = userService.getById(id);
        if (user == null) {
            return "error/404";  // 用户不存在
        }
        model.addAttribute("user", user);
        return "role/edit";  // 返回编辑页面
    }

    // 处理编辑角色的提交请求
    @ResponseBody
    @Transactional
    @PostMapping("/editUser")
    public AjaxResult updateRole(@RequestBody User user) {
        // 直接调用服务层的方法进行更新操作
//        return userService.updateRole(user);
        return roleFeignService.updateRole(user);
    }

    // 处理删除请求 - 修改为RESTful风格
    @ResponseBody
    @PostMapping("/deleteRoleByRid/{id}")
    public AjaxResult delete(@PathVariable Integer id) {
        return roleFeignService.delete(id);
    }

    // 处理批量删除
    @ResponseBody
    @PostMapping("/batchRole")
    public AjaxResult batchDelete(@RequestParam(name = "roleIds[]") List<Integer> roleIds) {
//        return userService.batchDeleteRoles(roleIds);
        return roleFeignService.batchDelete(roleIds);
    }

}
