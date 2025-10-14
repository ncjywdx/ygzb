package com.baidu.dao;


import com.baidu.pojo.DailyReport;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface EwrMapper extends BaseMapper<DailyReport> {
}
