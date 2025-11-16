package com.hoji2.config.properties;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

import java.time.Duration;

/**
 * HTTP Client 설정 프로퍼티
 */
@Getter
@Setter
@Component
@ConfigurationProperties(prefix = "hoji.http-client")
public class HttpClientProperties {

    private WebClient webClient = new WebClient();
    private RestTemplate restTemplate = new RestTemplate();

    @Getter
    @Setter
    public static class WebClient {
        /**
         * 최대 연결 수
         */
        private int maxConnections = 100;

        /**
         * 최대 유휴 시간 (초)
         */
        private int maxIdleTimeSeconds = 20;

        /**
         * 최대 생명 시간 (초)
         */
        private int maxLifeTimeSeconds = 60;

        /**
         * Pending Acquire Timeout (초)
         */
        private int pendingAcquireTimeoutSeconds = 60;

        /**
         * 백그라운드 Evict 시간 (초)
         */
        private int evictInBackgroundSeconds = 120;

        /**
         * 응답 타임아웃 (초)
         */
        private int responseTimeoutSeconds = 30;

        public Duration getMaxIdleTime() {
            return Duration.ofSeconds(maxIdleTimeSeconds);
        }

        public Duration getMaxLifeTime() {
            return Duration.ofSeconds(maxLifeTimeSeconds);
        }

        public Duration getPendingAcquireTimeout() {
            return Duration.ofSeconds(pendingAcquireTimeoutSeconds);
        }

        public Duration getEvictInBackground() {
            return Duration.ofSeconds(evictInBackgroundSeconds);
        }

        public Duration getResponseTimeout() {
            return Duration.ofSeconds(responseTimeoutSeconds);
        }
    }

    @Getter
    @Setter
    public static class RestTemplate {
        /**
         * 연결 타임아웃 (초)
         */
        private int connectTimeoutSeconds = 5;

        /**
         * 읽기 타임아웃 (초)
         */
        private int readTimeoutSeconds = 30;

        public Duration getConnectTimeout() {
            return Duration.ofSeconds(connectTimeoutSeconds);
        }

        public Duration getReadTimeout() {
            return Duration.ofSeconds(readTimeoutSeconds);
        }
    }
}
