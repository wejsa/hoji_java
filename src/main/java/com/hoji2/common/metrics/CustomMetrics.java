package com.hoji2.common.metrics;

import io.micrometer.core.instrument.Counter;
import io.micrometer.core.instrument.MeterRegistry;
import io.micrometer.core.instrument.Timer;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.time.Duration;
import java.util.function.Supplier;

/**
 * 커스텀 메트릭 수집
 * Micrometer를 사용하여 비즈니스 메트릭을 수집합니다.
 */
@Component
@RequiredArgsConstructor
public class CustomMetrics {

    private final MeterRegistry meterRegistry;

    /**
     * API 호출 카운트 증가
     */
    public void incrementApiCall(String endpoint, String method, int status) {
        Counter.builder("api.calls")
                .tag("endpoint", endpoint)
                .tag("method", method)
                .tag("status", String.valueOf(status))
                .register(meterRegistry)
                .increment();
    }

    /**
     * 비즈니스 이벤트 카운트 증가
     */
    public void incrementBusinessEvent(String eventName) {
        Counter.builder("business.events")
                .tag("event", eventName)
                .register(meterRegistry)
                .increment();
    }

    /**
     * 에러 카운트 증가
     */
    public void incrementError(String errorType, String errorCode) {
        Counter.builder("errors.count")
                .tag("errorType", errorType)
                .tag("errorCode", errorCode)
                .register(meterRegistry)
                .increment();
    }

    /**
     * 처리 시간 측정
     */
    public void recordProcessingTime(String operation, long milliseconds) {
        Timer.builder("processing.time")
                .tag("operation", operation)
                .register(meterRegistry)
                .record(Duration.ofMillis(milliseconds));
    }

    /**
     * 처리 시간 측정 (람다)
     */
    public <T> T time(String operation, Supplier<T> supplier) {
        Timer timer = Timer.builder("processing.time")
                .tag("operation", operation)
                .register(meterRegistry);

        return timer.record(supplier);
    }

    /**
     * 처리 시간 측정 (Runnable)
     */
    public void time(String operation, Runnable runnable) {
        Timer timer = Timer.builder("processing.time")
                .tag("operation", operation)
                .register(meterRegistry);

        timer.record(runnable);
    }
}
