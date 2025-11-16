package com.hoji2.common.health;

import org.springframework.boot.actuate.health.Health;
import org.springframework.boot.actuate.health.HealthIndicator;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * 커스텀 헬스 체크 인디케이터
 * Actuator의 health 엔드포인트에서 사용됩니다.
 */
@Component("custom")
public class CustomHealthIndicator implements HealthIndicator {

    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss");

    @Override
    public Health health() {
        // 애플리케이션 상태 체크 로직
        boolean healthy = checkApplicationHealth();

        if (healthy) {
            return Health.up()
                    .withDetail("application", "hoji2")
                    .withDetail("status", "healthy")
                    .withDetail("timestamp", LocalDateTime.now().format(FORMATTER))
                    .build();
        } else {
            return Health.down()
                    .withDetail("application", "hoji2")
                    .withDetail("status", "unhealthy")
                    .withDetail("timestamp", LocalDateTime.now().format(FORMATTER))
                    .build();
        }
    }

    /**
     * 애플리케이션 상태 체크
     * 실제로는 다양한 비즈니스 로직을 체크할 수 있습니다.
     */
    private boolean checkApplicationHealth() {
        // 예: 외부 API 연결 상태, 데이터베이스 연결, 캐시 연결 등
        // 여기서는 간단하게 항상 healthy를 반환
        return true;
    }
}
