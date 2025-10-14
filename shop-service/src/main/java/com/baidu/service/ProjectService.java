package com.baidu.service;


import com.baidu.config.PageResult;
import com.baidu.pojo.Project;
import com.baomidou.mybatisplus.extension.service.IService;

public interface ProjectService extends IService<Project> {
    PageResult<Project> listByProjectListAndDeptName(String prodectname, int page, int limit, String deptId);
}
