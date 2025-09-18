package com.fragrance.fragrancebackend;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.mybatis.spring.annotation.MapperScan;
import org.springframework.context.annotation.EnableAspectJAutoProxy;

@SpringBootApplication
@MapperScan("com.fragrance.fragrancebackend.mapper")
@EnableAspectJAutoProxy(exposeProxy = true)
public class FragranceBackendApplication {

    public static void main(String[] args) {
        SpringApplication.run(FragranceBackendApplication.class, args);
    }

}
