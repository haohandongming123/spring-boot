package org.example.gemini;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan("org.example.gemini.mapper")  // 添加这行
public class GeminiApplication {
    public static void main(String[] args) {
        SpringApplication.run(GeminiApplication.class, args);
    }
}