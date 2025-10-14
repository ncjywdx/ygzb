package com.baidu.controller;
import com.baidu.utils.SysMenu;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.ArrayList;
import java.util.List;

@Controller
public class MainController {
    //跳转到前端首页
    @RequestMapping("/")
    public String toIndex(){
        return "redirect:/product/index.html";
    }
    // 跳转到登录首页
    @RequestMapping("/toIndex")
    public String toContent(HttpServletRequest request) {
//保存左侧功能栏
        request.setAttribute("userMenuList",getSysMenu());
        return "content";
    }
    //返回欢迎页面
    @RequestMapping("/welcome")
    public String welcome(){
        return "welcome";
    }
    // 临时菜单
    private List<SysMenu> getSysMenu() {
        List<SysMenu> ml = new ArrayList<SysMenu>();
        SysMenu m1 = new SysMenu("system", "管理员管理", "layui-icon layui-iconutil", false, null);
        SysMenu m1_1 = new SysMenu("system", "用户管理", "layui-icon layui-iconset ", true, "/user/toUserList");
        SysMenu m1_2 = new SysMenu("system", "授权管理(1)", "layui-icon layui-iconset ", true, "/am/toAMList");
//        SysMenu m1_3 = new SysMenu("system", "部门员工管理(2)", "layui-icon layui-iconset", true, "/dmp/toDmpList");
//        SysMenu m1_4 = new SysMenu("system", "项目信息管理(2)", "layui-icon layui-iconset ", true, "/project/toProjectList");
        SysMenu m1_5 = new SysMenu("system", "分析图管理", "layui-icon layui-iconset ", true, "/product/toList");
//        SysMenu m1_6 = new SysMenu("system", "员工日报(3)", "layui-icon layuiicon-set", true, "/ewr/toEwrList");
//        SysMenu m1_7 = new SysMenu("system", "员工周报(3)", "layui-icon layuiicon-set", true, "/week/toWeekList");
        SysMenu m1_3 = new SysMenu("system", "部门管理(all)", "layui-icon layui-iconwater", true, "/department/toDepartmentList");
        SysMenu m1_4 = new SysMenu("system", "员工管理(all)", "layui-icon layui-iconuser", true,"/role/toRoleList");
        m1.getChildMenuList().add(m1_1);
        m1.getChildMenuList().add(m1_2);
        m1.getChildMenuList().add(m1_3);
        m1.getChildMenuList().add(m1_4);
        m1.getChildMenuList().add(m1_5);
//        m1.getChildMenuList().add(m1_6);
//        m1.getChildMenuList().add(m1_7);
        ml.add(m1);
// 再加入第二个二级菜单
        SysMenu m2 = new SysMenu("system", "部门经理业务", "layui-icon layui-iconsnowflake", false, null);
//        SysMenu m2_1 = new SysMenu("system", "部门管理(all)", "layui-icon layui-iconwater", true, "/department/toDepartmentList");
//        SysMenu m2_2 = new SysMenu("system", "员工管理(all)", "layui-icon layui-iconuser", true,"/role/toRoleList");
        SysMenu m2_3 = new SysMenu("system", "部门员工管理(2)", "layui-icon layui-iconset", true, "/dmp/toDmpList");
        SysMenu m2_4 = new SysMenu("system", "项目信息管理(2)", "layui-icon layui-iconset ", true, "/project/toProjectList");
//        m2.getChildMenuList().add(m2_1);
//        m2.getChildMenuList().add(m2_2);
        m2.getChildMenuList().add(m2_3);
        m2.getChildMenuList().add(m2_4);
        ml.add(m2);

//再加入一个三级菜单
        SysMenu m3 = new SysMenu("system", "员工业务", "layui-icon layui-iconsnowflake", false, null);

        SysMenu m3_6 = new SysMenu("system", "员工日报(3)", "layui-icon layuiicon-set", true, "/ewr/toEwrList");
        SysMenu m3_7 = new SysMenu("system", "员工周报(3)", "layui-icon layuiicon-set", true, "/week/toWeekList");
//        m3.getChildMenuList().add(m3_1);
//        m3.getChildMenuList().add(m3_2);
//        m3.getChildMenuList().add(m3_3);
        m3.getChildMenuList().add(m3_6);
        m3.getChildMenuList().add(m3_7);
        ml.add(m3);
        return ml;
    }
}