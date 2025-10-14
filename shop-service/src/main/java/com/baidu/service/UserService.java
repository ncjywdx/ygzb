package com.baidu.service;


import com.baidu.config.PageResult;
import com.baidu.pojo.User;
import com.baidu.utils.AjaxResult;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;

/**
 * <p>
 * 服务类
 * </p>
 *
 * @author xiaoye
 * @since 2025-04-15
 */
public interface UserService extends IService<User> {

    // 获取符合条件的用户列表
    List<User> getUsersByCriteria(Integer roleId, String username, String password);

    // 获取角色为经理(2)和员工(3)的用户列表
    List<User> getManagersAndEmployeesByRoleId();

    // 添加角色
    AjaxResult addRole(User user);

    // 更新用户信息
    AjaxResult updateRole(User user);

    // 删除角色
    AjaxResult deleteRole(Integer id);

    // 批量删除角色
    AjaxResult batchDeleteRoles(List<Integer> roleIds);

    public List<User> selectlist(Integer a,String name,String password);

    IPage<User> getUserAndRole(String username, int page, int limit);

    PageResult<User> listByDeptIdAndRoleId(String deptId, int page, int limit, String username);

    public IPage<User> getUsersByCriteria1(Integer roleId, String username, String password, int page, int limit);

}

