package com.baidu.feignservice;

import com.baidu.config.PageResult;
import com.baidu.pojo.Department;
import com.baidu.utils.AjaxResult;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@FeignClient(value = "shop-service",path = "/department")
public interface DepartmentFeignService {
    // 处理表格数据请求（分页+搜索）
    @ResponseBody
    @PostMapping("/departmentList")
    public Map<String, Object> list(@RequestParam(required = false,value = "name") String name,
                                    @RequestParam(defaultValue = "1",value = "page") int page,
                                    @RequestParam(defaultValue = "5",value = "limit") int limit);

    // 添加部门
    @ResponseBody
    @PostMapping("/addDepartment")
    public void addDepartment(@RequestBody Department department);

    // 删除单个部门
    @PostMapping("/deleteDepartment/{id}")
    @ResponseBody
    public boolean deleteDepartment(@PathVariable(name = "id") Long id);

    // 批量删除部门
    @PostMapping("/batchDeleteDepartments")
    @ResponseBody
    public boolean batchDeleteDepartments(@RequestParam("roleIds[]") List<Long> ids);

    //跳转编辑页面
    @RequestMapping("/toEditDepartment/{id}")
    public Department toEditRole(@PathVariable(name = "id") Integer id);

    @ResponseBody
    @Transactional
    @PostMapping("/editDepartment")
    public boolean editDepartment(@RequestBody Department department);
}
