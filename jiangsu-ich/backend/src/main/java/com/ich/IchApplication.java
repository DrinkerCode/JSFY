package com.ich;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan("com.ich.mapper")
public class IchApplication {
    public static void main(String[] args) {
        SpringApplication.run(IchApplication.class, args);
    }
}
