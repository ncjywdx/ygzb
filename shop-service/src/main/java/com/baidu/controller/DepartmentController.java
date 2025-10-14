package com.baidu.controller;

import com.baidu.pojo.Department;
import com.baidu.service.DepartmentService;
import com.baidu.utils.AjaxResult;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.ui.Model;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
@RestController
@RequestMapping("/department")
public class DepartmentController {
    @Autowired
    private DepartmentService departmentService;
    // 处理表格数据请求（分页+搜索）
    @ResponseBody
    @PostMapping("/departmentList")
    public Map<String, Object> list(
            @RequestParam(required = false) String name,
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "5") int limit) {

        System.out.println(name);
        // 1. 构造分页参数和查询条件
        Page<Department> pageParam = new Page<>(page, limit);
        QueryWrapper<Department> wrapper = new QueryWrapper<>();
        if (StringUtils.hasText(name)) {
            wrapper.like("name", name.trim());
        }

        // 2. 执行分页查询
        IPage<Department> departmentPage = departmentService.page(pageParam, wrapper);

        // 3. 返回 PageResult（结构化分页结果）
        Map<String, Object> result = new HashMap<>();
        result.put("code", 0); // 0 表示成功
        result.put("msg", "");
        result.put("count",departmentPage.getTotal()); // 总记录数
        result.put("data", departmentPage.getRecords()); // 当前页记录
        return result;
    }

    // 添加部门
    @ResponseBody
    @PostMapping("/addDepartment")
    public void addDepartment(@RequestBody Department department) {

        // 保存部门信息到数据库
        departmentService.save(department);
    }

    // 删除单个部门
    @PostMapping("/deleteDepartment/{id}")
    @ResponseBody
    public boolean deleteDepartment(@PathVariable Long id) {
       boolean success = departmentService.removeById(id);
       return success;
    }

    // 批量删除部门
    @PostMapping("/batchDeleteDepartments")
    @ResponseBody
    public boolean batchDeleteDepartments(@RequestParam("roleIds[]") List<Long> ids) {
        boolean success = departmentService.removeByIds(ids);
        return success;
    }

    //跳转编辑页面
    @RequestMapping("/toEditDepartment/{id}")
    public Department toEditRole(@PathVariable Integer id){

        Department department = departmentService.getById(id);
                return department;
    }

    @ResponseBody
    @Transactional
    @PostMapping("/editDepartment")
    public boolean editDepartment(@RequestBody Department department) {

        boolean success = departmentService.updateById(department);
            return success;
    }
}
