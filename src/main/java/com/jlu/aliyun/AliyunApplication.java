package com.jlu.aliyun;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@MapperScan("com.jlu.aliyun.mapper")
@SpringBootApplication
public class AliyunApplication {

    public static void main(String[] args) {
        SpringApplication.run(AliyunApplication.class, args);
    }

}
