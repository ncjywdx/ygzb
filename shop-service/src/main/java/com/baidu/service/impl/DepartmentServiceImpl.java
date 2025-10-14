package com.baidu.service.impl;


import com.baidu.dao.DepartmentMapper;
import com.baidu.pojo.Department;
import com.baidu.service.DepartmentService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

/**
 * 部门服务实现类
 */
@Service
public class DepartmentServiceImpl extends ServiceImpl<DepartmentMapper, Department> implements DepartmentService {


}