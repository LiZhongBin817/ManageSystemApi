package com.manage;

import lombok.extern.slf4j.Slf4j;
import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableAsync;
import org.springframework.scheduling.annotation.EnableScheduling;

/**
 * 启动类
 */
@SpringBootApplication
@EnableAsync
@EnableScheduling
@MapperScan("com.manage.persistence.mapper")
@Slf4j
public class ManageApplication {
    static {
        // 设置系统属性，验证码生成时不依赖图形环境
        System.setProperty("java.awt.headless", "true");
    }
    public static void main(String[] args) {
        SpringApplication.run(ManageApplication.class, args);
        log.info("===== ManageApplication 启动成功 =====");
    }

}
