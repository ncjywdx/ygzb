package com.baidu;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients
public class ShopWebApplication8004 {
    public static void main(String[] args) {
        SpringApplication.run(ShopWebApplication8004.class, args);
    }
}
