package com.baidu.controller;


import com.baidu.config.PageResult;
import com.baidu.feignservice.DepartmentFeignService;
import com.baidu.pojo.Department;
import com.baidu.utils.AjaxResult;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.ui.Model;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@Controller
@RequestMapping("/department")
public class DepartmentController {

    @Autowired
    private DepartmentFeignService departmentFeignService;

    // 跳转到角色列表页
    @RequestMapping("/toDepartmentList")
    public String toList() {
        return "depart/list";
    }
    //
    // 处理表格数据请求（分页+搜索）
    @ResponseBody
    @PostMapping("/departmentList")
    public Map<String, Object> list(
            @RequestParam(required = false) String name,
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "5") int limit) {
        return departmentFeignService.list(name,page,limit);
    }
        //跳转到添加部门的页面
    @RequestMapping("/toAddDepartment")
    public String toAdd(){
        return "depart/add";
    }

    // 添加部门
    @ResponseBody
    @PostMapping("/addDepartment")
    public AjaxResult addDepartment(@RequestBody Department department) {
        try {
            // 保存部门信息到数据库
//            departmentService.save(department);
            departmentFeignService.addDepartment(department);

            // 返回成功响应
            return AjaxResult.right("添加部门成功");
        } catch (Exception e) {
            // 返回失败响应
            return AjaxResult.error("添加部门失败: " + e.getMessage());
        }
    }

    // 删除单个部门
    @PostMapping("/deleteDepartment/{id}")
    @ResponseBody
    public AjaxResult deleteDepartment(@PathVariable Long id) {
//        boolean success = departmentService.removeById(id);
        boolean success = departmentFeignService.deleteDepartment(id);
        if (success) {
            return AjaxResult.right("删除成功");
        } else {
            return AjaxResult.error("删除失败");
        }
    }


    // 批量删除部门
    @PostMapping("/batchDeleteDepartments")
    @ResponseBody
    public AjaxResult batchDeleteDepartments(@RequestParam("roleIds[]") List<Long> ids) {
//        boolean success = departmentService.removeByIds(ids);
        boolean success = departmentFeignService.batchDeleteDepartments(ids);
        if (success) {
            return AjaxResult.right("批量删除成功");
        } else {
            return AjaxResult.error("批量删除失败");
        }
    }

    //跳转编辑页面
    @RequestMapping("/toEditDepartment/{id}")
    public String toEditRole(@PathVariable Integer id, Model model){
        Department  department = departmentFeignService.toEditRole(id);
//        Department department = departmentService.getById(id);
        if (department == null) {
            return "error/404";  // 用户不存在
        }
        model.addAttribute("department", department);
        return "depart/edit";
    }

    @ResponseBody
    @Transactional
    @PostMapping("/editDepartment")
    public AjaxResult editDepartment(@RequestBody Department department) {
          boolean success = departmentFeignService.editDepartment(department);
//        boolean success = departmentService.updateById(department);
        if (success) {
            return AjaxResult.right("修改成功");
        } else {
            return AjaxResult.error("修改失败");
        }
    }

}
