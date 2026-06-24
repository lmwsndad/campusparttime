package com.chaohu.campusparttime;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan("com.chaohu.campusparttime.mapper")
public class CampusparttimeApplication {

    public static void main(String[] args) {
        SpringApplication.run(CampusparttimeApplication.class, args);
    }

}
