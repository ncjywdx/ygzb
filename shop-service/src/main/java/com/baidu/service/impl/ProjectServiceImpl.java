package com.baidu.service.impl;


import com.baidu.config.PageResult;
import com.baidu.dao.DepartmentMapper;
import com.baidu.dao.ProjectMapper;
import com.baidu.pojo.Project;
import com.baidu.service.ProjectService;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

@Service
public class ProjectServiceImpl extends ServiceImpl<ProjectMapper, Project> implements ProjectService {
    @Autowired
    private DepartmentMapper departmentMapper;
    @Autowired
    private ProjectMapper projectMapper;
    @Override
    public PageResult<Project> listByProjectListAndDeptName(String prodectname, int page, int limit, String deptId) {
        Page<Project> pageParam = new Page<>(page, limit);

        // 创建查询条件
        QueryWrapper<Project> wrapper = new QueryWrapper<>();
        wrapper.eq("dept_id", deptId);  // 使用 String 类型的 deptId
                     // 只查询 role_id = 3 的用户
        if (StringUtils.hasText(prodectname)) {
            wrapper.like("name", prodectname.trim());  // 如果有提供用户名过滤条件
        }

        // 执行分页查询
//        IPage<Project> projectPage = this.page(pageParam, wrapper);
        IPage<Project> projectPage = projectMapper.selectPage(pageParam, wrapper);
        for (Project project : projectPage.getRecords()) {
            Integer deptId1 = project.getDeptId();
            String deptName = departmentMapper.selectById(deptId1).getName();
            project.setDeptName(deptName);
        }
        // 封装分页结果
        PageResult<Project> result = new PageResult<>();
        result.setCode(0);  // 成功状态码
        result.setMsg("查询成功");  // 提示消息
        result.setCount((int) projectPage.getTotal());  // 总记录数
        result.setData(projectPage.getRecords());  // 当前页数据

        return result;
    }
}
