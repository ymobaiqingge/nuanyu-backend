package com.nuanyu;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan("com.nuanyu.mapper")
public class NuanyuApplication {
    public static void main(String[] args) {
        SpringApplication.run(NuanyuApplication.class, args);
    }
}
