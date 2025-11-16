package com.hoji2.config;

import com.hoji2.common.context.RequestContext;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.domain.AuditorAware;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

import java.util.Optional;

/**
 * JPA Auditing 설정
 * BaseEntity의 createdBy, updatedBy 자동 설정
 */
@Configuration
@EnableJpaAuditing(auditorAwareRef = "auditorProvider")
public class AuditConfig {

    @Bean
    public AuditorAware<String> auditorProvider() {
        return () -> {
            // RequestContext에서 사용자 ID 조회
            String userId = RequestContext.getUserId();
            return Optional.ofNullable(userId != null ? userId : "system");
        };
    }
}
