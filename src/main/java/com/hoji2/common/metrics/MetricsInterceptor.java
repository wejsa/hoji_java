package com.hoji2.common.metrics;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

/**
 * 메트릭 수집 인터셉터
 * API 호출 정보를 자동으로 메트릭으로 수집합니다.
 */
@Component
@RequiredArgsConstructor
public class MetricsInterceptor implements HandlerInterceptor {

    private final CustomMetrics customMetrics;

    @Override
    public void afterCompletion(HttpServletRequest request, HttpServletResponse response,
                               Object handler, Exception ex) {
        String endpoint = request.getRequestURI();
        String method = request.getMethod();
        int status = response.getStatus();

        // API 호출 메트릭 기록
        customMetrics.incrementApiCall(endpoint, method, status);

        // 에러 발생 시 에러 메트릭 기록
        if (ex != null) {
            customMetrics.incrementError(ex.getClass().getSimpleName(), "EXCEPTION");
        } else if (status >= 400) {
            String errorType = status >= 500 ? "SERVER_ERROR" : "CLIENT_ERROR";
            customMetrics.incrementError(errorType, String.valueOf(status));
        }
    }
}
