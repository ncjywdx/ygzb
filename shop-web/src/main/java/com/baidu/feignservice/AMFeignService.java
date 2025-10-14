package com.baidu.feignservice;

import com.baidu.pojo.User;
import com.baidu.utils.AjaxResult;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@FeignClient(value = "shop-service",path = "/am")
public interface AMFeignService {
    @ResponseBody
    @PostMapping("/amList")
    public Map<String, Object> list(
            @RequestParam(required = false,value = "username") String username,
            @RequestParam(defaultValue = "1",value = "page") int page,
            @RequestParam(defaultValue = "5",value = "limit") int limit
    );

    //跳转编辑页面
    @RequestMapping("/toEditAM/{id}")
    public User toEditRole(@PathVariable(name = "id") Integer id);

    @ResponseBody
    @Transactional
    @PostMapping("/editAM")
    public Boolean editAM(@RequestBody User user);
}
