package com.baidu.config;

import org.springdoc.core.models.GroupedOpenApi;
import org.springframework.context.annotation.Bean;

public class Knife4jConfig {
    @Bean
    public GroupedOpenApi commonApi() {

        return GroupedOpenApi.builder()
                .group("测试模块")
                .pathsToMatch("/**")
                .packagesToScan("com.baidu.controller")
                .build();
    }

}
