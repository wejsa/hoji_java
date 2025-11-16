package com.hoji2.common.logging;

import com.hoji2.config.properties.LoggingProperties;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.util.ContentCachingRequestWrapper;
import org.springframework.web.util.ContentCachingResponseWrapper;

import java.nio.charset.StandardCharsets;
import java.util.Collections;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * 요청/응답 로깅 인터셉터
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class LoggingInterceptor implements HandlerInterceptor {

    private static final String START_TIME_ATTRIBUTE = "startTime";
    private final LoggingProperties loggingProperties;

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) {
        if (!loggingProperties.isEnabled()) {
            return true;
        }

        request.setAttribute(START_TIME_ATTRIBUTE, System.currentTimeMillis());

        // 요청 로깅
        logRequest(request);

        return true;
    }

    @Override
    public void postHandle(HttpServletRequest request, HttpServletResponse response,
                          Object handler, ModelAndView modelAndView) {
        // postHandle에서는 특별한 작업 없음
    }

    @Override
    public void afterCompletion(HttpServletRequest request, HttpServletResponse response,
                               Object handler, Exception ex) {
        if (!loggingProperties.isEnabled()) {
            return;
        }

        Long startTime = (Long) request.getAttribute(START_TIME_ATTRIBUTE);
        long duration = startTime != null ? System.currentTimeMillis() - startTime : 0;

        // 응답 로깅
        logResponse(request, response, duration);
    }

    private void logRequest(HttpServletRequest request) {
        StringBuilder logMessage = new StringBuilder("\n========== REQUEST ==========\n");
        logMessage.append(String.format("URI: %s %s\n", request.getMethod(), request.getRequestURI()));

        // 쿼리 스트링
        if (request.getQueryString() != null) {
            logMessage.append(String.format("Query String: %s\n", request.getQueryString()));
        }

        // 헤더
        Map<String, String> headers = getHeaders(request);
        if (!headers.isEmpty()) {
            logMessage.append("Headers:\n");
            headers.forEach((key, value) -> logMessage.append(String.format("  %s: %s\n", key, value)));
        }

        // 요청 본문
        String requestBody = getRequestBody(request);
        if (requestBody != null && !requestBody.isEmpty()) {
            logMessage.append(String.format("Body: %s\n", truncate(requestBody)));
        }

        logMessage.append("============================");
        log.info(logMessage.toString());
    }

    private void logResponse(HttpServletRequest request, HttpServletResponse response, long duration) {
        StringBuilder logMessage = new StringBuilder("\n========== RESPONSE ==========\n");
        logMessage.append(String.format("URI: %s %s\n", request.getMethod(), request.getRequestURI()));
        logMessage.append(String.format("Status: %d\n", response.getStatus()));
        logMessage.append(String.format("Duration: %d ms\n", duration));

        // 응답 본문
        String responseBody = getResponseBody(response);
        if (responseBody != null && !responseBody.isEmpty()) {
            logMessage.append(String.format("Body: %s\n", truncate(responseBody)));
        }

        logMessage.append("=============================");
        log.info(logMessage.toString());
    }

    private Map<String, String> getHeaders(HttpServletRequest request) {
        return Collections.list(request.getHeaderNames()).stream()
                .collect(Collectors.toMap(
                        headerName -> headerName,
                        headerName -> isSensitiveHeader(headerName)
                                ? "***MASKED***"
                                : request.getHeader(headerName)
                ));
    }

    private boolean isSensitiveHeader(String headerName) {
        return loggingProperties.getSensitiveHeaders().stream()
                .anyMatch(sensitive -> headerName.equalsIgnoreCase(sensitive));
    }

    private String getRequestBody(HttpServletRequest request) {
        if (request instanceof ContentCachingRequestWrapper) {
            ContentCachingRequestWrapper wrapper = (ContentCachingRequestWrapper) request;
            byte[] buf = wrapper.getContentAsByteArray();
            if (buf.length > 0) {
                return new String(buf, 0, Math.min(buf.length, loggingProperties.getMaxBodyLength()),
                        StandardCharsets.UTF_8);
            }
        }
        return null;
    }

    private String getResponseBody(HttpServletResponse response) {
        if (response instanceof ContentCachingResponseWrapper) {
            ContentCachingResponseWrapper wrapper = (ContentCachingResponseWrapper) response;
            byte[] buf = wrapper.getContentAsByteArray();
            if (buf.length > 0) {
                return new String(buf, 0, Math.min(buf.length, loggingProperties.getMaxBodyLength()),
                        StandardCharsets.UTF_8);
            }
        }
        return null;
    }

    private String truncate(String text) {
        if (text.length() <= loggingProperties.getMaxBodyLength()) {
            return text;
        }
        return text.substring(0, loggingProperties.getMaxBodyLength()) + "... (truncated)";
    }
}
