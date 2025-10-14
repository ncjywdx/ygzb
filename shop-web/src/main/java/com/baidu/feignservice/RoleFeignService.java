package com.baidu.feignservice;

import com.baidu.pojo.Role;
import com.baidu.pojo.User;
import com.baidu.utils.AjaxResult;
import com.baomidou.mybatisplus.core.metadata.IPage;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@FeignClient(value = "shop-service",path = "/role")
public interface RoleFeignService {
    //    查询所有角色
    @Operation(summary = "查询所有角色")
    @GetMapping("/getAllRole")
    public List<Role> getAllRole();

    @ResponseBody
    @PostMapping("/roleList")
    public Map<String, Object> list(
            @RequestParam(required = false,value = "roleId") Integer roleId,
            @RequestParam(required = false,value = "username") String username,
            @RequestParam(required = false,value = "password") String password,
            @RequestParam(defaultValue = "1",value = "page") int page,
            @RequestParam(defaultValue = "5",value = "limit") int limit);

    @ResponseBody
    @PostMapping("/addRole")
    public AjaxResult addRole(@RequestBody User user);

    // 跳转到编辑角色页面
    @RequestMapping("/toEditRole/{id}")
    public User toEditRole(@PathVariable(name = "id") Integer id);

    // 处理编辑角色的提交请求
    @ResponseBody
    @Transactional
    @PostMapping("/editUser")
    public AjaxResult updateRole(@RequestBody User user);


    // 处理删除请求 - 修改为RESTful风格
    @ResponseBody
    @PostMapping("/deleteRoleByRid/{id}")
    public AjaxResult delete(@PathVariable(name = "id") Integer id);

    // 处理批量删除
    @ResponseBody
    @PostMapping("/batchRole")
    public AjaxResult batchDelete(@RequestParam(name = "roleIds[]") List<Integer> roleIds);

}
