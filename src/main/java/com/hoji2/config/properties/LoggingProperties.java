package com.hoji2.config.properties;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

/**
 * 로깅 설정 프로퍼티
 */
@Getter
@Setter
@Component
@ConfigurationProperties(prefix = "hoji.logging")
public class LoggingProperties {

    /**
     * 로깅 활성화 여부
     */
    private boolean enabled = true;

    /**
     * 민감한 헤더 목록 (마스킹 처리)
     */
    private List<String> sensitiveHeaders = new ArrayList<>(List.of(
            "authorization",
            "cookie",
            "x-api-key",
            "x-auth-token"
    ));

    /**
     * 최대 본문 길이
     */
    private int maxBodyLength = 1000;
}
