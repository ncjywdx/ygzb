package com.baidu.service.impl;


import com.baidu.dao.UserMapper;
import com.baidu.dao.WeekReportMapper;
import com.baidu.pojo.WeeklyReport;
import com.baidu.service.WeekReportService;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.util.List;

@Service
public class WeekReportServiceImpl extends ServiceImpl <WeekReportMapper, WeeklyReport> implements WeekReportService {
    @Autowired
    private WeekReportMapper weekReportMapper;
    @Autowired
    private UserMapper userMapper;


    @Override
    public IPage<WeeklyReport> getUserWeeklyReports(String uid, int page, int limit,String userId,int roleId) {
        Page<WeeklyReport> pageParam = new Page<>(page, limit);
        QueryWrapper<WeeklyReport> wrapper = new QueryWrapper<>();

            wrapper.eq("user_id", uid);


        if (StringUtils.hasText(userId)) {
            wrapper.eq("id", userId.trim());
        }
        IPage<WeeklyReport> weekreportPage = weekReportMapper.selectPage(pageParam, wrapper);
        List<WeeklyReport> records = weekreportPage.getRecords();
        for (WeeklyReport record : records) {
            Integer userId1 = record.getUserId();
            String username = userMapper.selectById(userId1).getUsername();
            record.setUsername(username);
            System.out.println("record:"+record);

        }

//        return this.page(pageParam, wrapper);
        return weekreportPage;
    }
}
