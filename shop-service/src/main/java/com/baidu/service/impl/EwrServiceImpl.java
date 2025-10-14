package com.baidu.service.impl;


import com.baidu.dao.EwrMapper;
import com.baidu.pojo.DailyReport;
import com.baidu.service.EwrService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

@Service
public class EwrServiceImpl extends ServiceImpl<EwrMapper, DailyReport> implements EwrService {
}
