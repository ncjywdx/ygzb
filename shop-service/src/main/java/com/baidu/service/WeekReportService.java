package com.baidu.service;


import com.baidu.pojo.WeeklyReport;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;

public interface WeekReportService extends IService<WeeklyReport> {
    IPage<WeeklyReport> getUserWeeklyReports(String uid, int page, int limit,String userId,int roleId);
}
