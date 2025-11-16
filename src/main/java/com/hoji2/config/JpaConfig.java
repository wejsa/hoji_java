package com.hoji2.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.transaction.annotation.EnableTransactionManagement;

/**
 * JPA 설정
 */
@Configuration
@EnableJpaRepositories(basePackages = "com.hoji2.adapter.out.persistence")
@EnableTransactionManagement
public class JpaConfig {
    // JPA 관련 추가 설정이 필요한 경우 여기에 Bean 정의
}
