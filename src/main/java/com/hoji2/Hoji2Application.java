package com.hoji2;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

/**
 * Hoji2 Spring Boot Application
 * Java 21 + Spring Boot 3.x 기반 백엔드 베이스 프로젝트
 */
@SpringBootApplication
@EnableJpaAuditing
public class Hoji2Application {

    public static void main(String[] args) {
        SpringApplication.run(Hoji2Application.class, args);
    }
}
