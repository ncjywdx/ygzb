package com.baidu.controller;

import com.baidu.pojo.Role;
import com.baidu.pojo.User;
import com.baidu.service.RoleService;
import com.baidu.service.UserService;
import com.baidu.utils.AjaxResult;
import com.baomidou.mybatisplus.core.metadata.IPage;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Tag(name="角色管理")
@RestController
@RequestMapping("/role")
public class RoleController {
    @Autowired
    private RoleService roleService;
    @Autowired
    private UserService userService;
    @ResponseBody
    @PostMapping("/roleList")
    public  Map<String, Object> list(
            @RequestParam(required = false) Integer roleId,
            @RequestParam(required = false) String username,
            @RequestParam(required = false) String password,
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "5") int limit) {

        // 获取分页数据
        IPage<User> userPage = userService.getUsersByCriteria1(roleId, username, password, page, limit);

        Map<String, Object> result = new HashMap<>();
        result.put("code", 0); // 0 表示成功
        result.put("msg", "");
        result.put("count", userPage.getTotal()); // 总记录数
        result.put("data", userPage.getRecords()); // 当前页记录
        return result;
    }

    // 保存添加角色的数据
    @ResponseBody
    @PostMapping("/addRole")
    public AjaxResult addRole(@RequestBody User user) {
        // 直接调用服务层的方法
        return userService.addRole(user);
    }

    // 跳转到编辑角色页面
    @RequestMapping("/toEditRole/{id}")
    public User toEditRole(@PathVariable Integer id) {
        User user = userService.getById(id);
        return user;
    }
//编辑角色信息
    @ResponseBody
    @Transactional
    @PostMapping("/editUser")
    public AjaxResult updateRole(@RequestBody User user) {
        // 直接调用服务层的方法进行更新操作
        return userService.updateRole(user);
    }


    // 处理删除请求 - 修改为RESTful风格
    @ResponseBody
    @PostMapping("/deleteRoleByRid/{id}")
    public AjaxResult delete(@PathVariable Integer id) {
        return userService.deleteRole(id);
    }

    // 处理批量删除
    @ResponseBody
    @PostMapping("/batchRole")
    public AjaxResult batchDelete(@RequestParam(name = "roleIds[]") List<Integer> roleIds) {
        return userService.batchDeleteRoles(roleIds);
    }
}
