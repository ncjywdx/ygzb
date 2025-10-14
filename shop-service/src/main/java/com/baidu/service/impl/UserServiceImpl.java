package com.baidu.service.impl;


import com.baidu.config.PageResult;
import com.baidu.dao.RoleMapper;
import com.baidu.dao.UserMapper;
import com.baidu.pojo.Role;
import com.baidu.pojo.User;
import com.baidu.service.UserService;
import com.baidu.utils.AjaxResult;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.util.List;

@Service
public class UserServiceImpl extends ServiceImpl<UserMapper, User> implements UserService {

    @Autowired
    private UserMapper userMapper;
    @Autowired
    private RoleMapper roleMapper;

    @Override
    public List<User> getUsersByCriteria(Integer roleId, String username, String password) {

            QueryWrapper<User> queryWrapper = new QueryWrapper<>();
            if (roleId != null) {
                queryWrapper.eq("role_id", roleId);
            }
            if (username != null && !username.trim().isEmpty()) {
                queryWrapper.like("username", username);
            }
            if (password != null && !password.trim().isEmpty()) {
                queryWrapper.eq("password", password);
            }
            return userMapper.selectList(queryWrapper);

    }

    public IPage<User> getUsersByCriteria1(Integer roleId, String username, String password, int page, int limit) {
        QueryWrapper<User> queryWrapper = new QueryWrapper<>();
        if (roleId != null) {
            queryWrapper.eq("role_id", roleId);
        }
        if (username != null && !username.trim().isEmpty()) {
            queryWrapper.like("username", username);
        }
        if (password != null && !password.trim().isEmpty()) {
            queryWrapper.eq("password", password);
        }

        Page<User> pageInfo = new Page<>(page, limit);
        return userMapper.selectPage(pageInfo, queryWrapper);
    }


    @Override
    public List<User> getManagersAndEmployeesByRoleId() {
        QueryWrapper<User> wrapper = new QueryWrapper<>();
        wrapper.in("role_id", 2, 3); // 角色为经理(2)和员工(3)
        return userMapper.selectList(wrapper);
    }

    @Override
    public AjaxResult addRole(User user) {
        // 检查用户名是否已存在
        QueryWrapper<User> wrapper = new QueryWrapper<>();
        wrapper.eq("username", user.getUsername());
        if (userMapper.selectCount(wrapper) > 0) {
            return AjaxResult.error("用户名已存在");
        }

        // 设置角色名称
        if (user.getRoleId() == 2) {
            user.setRole("部门经理");
        } else if (user.getRoleId() == 3) {
            user.setRole("员工");
        } else {
            return AjaxResult.error("无效的角色ID");
        }

        boolean success = save(user);
        return success ? AjaxResult.right("添加成功") : AjaxResult.error("添加失败");
    }

    @Override
    public AjaxResult updateRole(User user) {
        // 参数校验
        if (user.getUsername() == null || user.getUsername().trim().isEmpty()) {
            return AjaxResult.error("用户名不能为空");
        }

        if (user.getRoleId() == null) {
            return AjaxResult.error("角色ID不能为空");
        }

        // 根据 roleId 设置角色名
        Integer roleId = user.getRoleId();
        if (roleId == 2) {
            user.setRole("部门经理");
        } else if (roleId == 3) {
            user.setRole("员工");
        } else {
            return AjaxResult.error("无效的角色ID");
        }

        boolean success = updateById(user);
        return success ? AjaxResult.right("更新成功") : AjaxResult.error("更新失败，请稍后重试");
    }

    @Override
    public AjaxResult deleteRole(Integer id) {
        boolean success = removeById(id);
        return success ? AjaxResult.right("删除成功") : AjaxResult.error("删除失败");
    }

    @Override
    public AjaxResult batchDeleteRoles(List<Integer> roleIds) {
        boolean success = removeByIds(roleIds);
        return success ? AjaxResult.right("批量删除成功") : AjaxResult.error("批量删除失败");
    }

    public List<User> selectlist(Integer b, String name, String password) {
        // 查询多个结果
        QueryWrapper<User> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("role_id", b); // mabatis-plus使用时需要使用表内字段
        queryWrapper.eq("username", name);
        queryWrapper.eq("password", password);
        List<User> userList = userMapper.selectList(queryWrapper);
        return userList;
    }

    @Override
    public IPage<User> getUserAndRole(String username, int page, int limit) {
        // 构建分页参数
        Page<User> pageParam = new Page<>(page, limit);
        QueryWrapper<User> wrapper = new QueryWrapper<>();

        // 如果提供了用户名条件，则进行模糊查询
        if (StringUtils.hasText(username)) {
            wrapper.like("username", username.trim()); // 模糊查询用户名
        }

        // 执行分页查询
        IPage<User> amPage = userMapper.selectPage(pageParam, wrapper);

        // 获取查询结果的记录
        List<User> records = amPage.getRecords();

        // 遍历每个用户，设置角色名称
        for (User record : records) {
            Integer roleId = record.getRoleId();  // 获取用户的角色ID
            Role role = roleMapper.selectById(roleId); // 通过角色ID获取角色信息

            // 设置角色名称
            if (role != null) {
                record.setRoleName(role.getRoleName()); // 将角色名称设置到用户对象中
            }
        }
        System.out.println(records);
        return amPage;
    }


    @Override
    public PageResult<User> listByDeptIdAndRoleId(String deptId, int page, int limit, String username) {
        // 创建分页对象
        Page<User> pageParam = new Page<>(page, limit);

        // 创建查询条件
        QueryWrapper<User> wrapper = new QueryWrapper<>();
        wrapper.eq("dept_id", deptId)  // 使用 String 类型的 deptId
                .eq("role_id", 3);     // 只查询 role_id = 3 的用户
        if (StringUtils.hasText(username)) {
            wrapper.eq("id", username.trim());  // 如果有提供用户名过滤条件
        }

        // 执行分页查询
        IPage<User> departmentPage = this.page(pageParam, wrapper);

        // 封装分页结果
        PageResult<User> result = new PageResult<>();
        result.setCode(0);  // 成功状态码
        result.setMsg("查询成功");  // 提示消息
        result.setCount((int) departmentPage.getTotal());  // 总记录数
        result.setData(departmentPage.getRecords());  // 当前页数据

        return result;
    }

}
