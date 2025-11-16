package com.hoji2.config;

import io.micrometer.core.instrument.MeterRegistry;
import io.micrometer.core.instrument.Tag;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;

import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.Arrays;
import java.util.UUID;

/**
 * 메트릭 설정
 * 멀티 인스턴스 환경에서 인스턴스별 메트릭 추적
 */
@Configuration
@RequiredArgsConstructor
public class MetricsConfig {

    private final MeterRegistry meterRegistry;

    @Value("${spring.application.name:hoji2}")
    private String applicationName;

    @Value("${server.port:8080}")
    private String serverPort;

    @Value("${INSTANCE_ID:}")
    private String instanceId;

    @Value("${ENVIRONMENT:local}")
    private String environment;

    @Value("${REGION:}")
    private String region;

    @PostConstruct
    public void init() {
        // 인스턴스 ID가 없으면 자동 생성
        if (instanceId == null || instanceId.isEmpty()) {
            instanceId = generateInstanceId();
        }

        // 공통 태그 추가
        meterRegistry.config().commonTags(
                Arrays.asList(
                        Tag.of("application", applicationName),
                        Tag.of("instance", instanceId),
                        Tag.of("host", getHostName()),
                        Tag.of("port", serverPort),
                        Tag.of("environment", environment)
                )
        );

        // region이 설정되어 있으면 추가
        if (region != null && !region.isEmpty()) {
            meterRegistry.config().commonTags(Tag.of("region", region));
        }
    }

    private String generateInstanceId() {
        return applicationName + "-" + UUID.randomUUID().toString().substring(0, 8);
    }

    private String getHostName() {
        try {
            return InetAddress.getLocalHost().getHostName();
        } catch (UnknownHostException e) {
            return "unknown";
        }
    }
}
