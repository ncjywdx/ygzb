package com.baidu.controller;

import com.baidu.config.PageResult;
import com.baidu.pojo.User;
import com.baidu.service.UserService;
import com.baidu.utils.AjaxResult;
import com.baomidou.mybatisplus.core.metadata.IPage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;
@RestController
@RequestMapping("/am")
public class AMController {
    @Autowired
    private UserService userService;
    @ResponseBody
    @PostMapping("/amList")
    public Map<String, Object> list(
            @RequestParam(required = false) String username,
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "5") int limit
    ) {

        IPage<User> AMPage = userService.getUserAndRole(username,page, limit);
        // 3. 返回 PageResult（结构化分页结果）
        Map<String, Object> result = new HashMap<>();
        result.put("code", 0); // 0 表示成功
        result.put("msg", "");
        result.put("count",AMPage.getTotal()); // 总记录数
        result.put("data", AMPage.getRecords()); // 当前页记录
        return result;
    }

//System.out.println("------------------进入了编辑跳转方法-------------------------");
    @RequestMapping("/toEditAM/{id}")
    public User toEditRole(@PathVariable Integer id) {

        User user = userService.getById(id);
        return user;
    }

    @ResponseBody
    @Transactional
    @PostMapping("/editAM")
    public Boolean editAM(@RequestBody User user) {
        System.out.println("------------------进入了编辑方法-------------------------");
        boolean success = userService.updateById(user);
       return success;
    }
}
