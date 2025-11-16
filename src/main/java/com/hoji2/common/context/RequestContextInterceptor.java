package com.hoji2.common.context;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

import java.util.UUID;

/**
 * 요청 컨텍스트 인터셉터
 * HTTP 헤더에서 컨텍스트 정보를 추출하여 ThreadLocal에 저장합니다.
 */
@Slf4j
@Component
public class RequestContextInterceptor implements HandlerInterceptor {

    private static final String HEADER_REQUEST_ID = "X-Request-ID";
    private static final String HEADER_USER_ID = "X-User-ID";
    private static final String HEADER_USER_AGENT = "User-Agent";

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) {
        // 요청 ID 생성 또는 추출
        String requestId = request.getHeader(HEADER_REQUEST_ID);
        if (requestId == null || requestId.isEmpty()) {
            requestId = UUID.randomUUID().toString();
        }

        // 사용자 ID 추출
        String userId = request.getHeader(HEADER_USER_ID);

        // User Agent 추출
        String userAgent = request.getHeader(HEADER_USER_AGENT);

        // 클라이언트 IP 추출
        String clientIp = getClientIp(request);

        // 컨텍스트 설정
        RequestContext context = RequestContext.builder()
                .requestId(requestId)
                .userId(userId)
                .userAgent(userAgent)
                .clientIp(clientIp)
                .build();

        RequestContext.set(context);

        // 응답 헤더에 Request ID 추가
        response.setHeader(HEADER_REQUEST_ID, requestId);

        return true;
    }

    @Override
    public void afterCompletion(HttpServletRequest request, HttpServletResponse response,
                               Object handler, Exception ex) {
        // 컨텍스트 정리 (메모리 누수 방지)
        RequestContext.clear();
    }

    /**
     * 클라이언트 IP 추출
     * 프록시 환경을 고려하여 다양한 헤더에서 IP를 추출합니다.
     */
    private String getClientIp(HttpServletRequest request) {
        String ip = request.getHeader("X-Forwarded-For");
        if (ip == null || ip.isEmpty() || "unknown".equalsIgnoreCase(ip)) {
            ip = request.getHeader("Proxy-Client-IP");
        }
        if (ip == null || ip.isEmpty() || "unknown".equalsIgnoreCase(ip)) {
            ip = request.getHeader("WL-Proxy-Client-IP");
        }
        if (ip == null || ip.isEmpty() || "unknown".equalsIgnoreCase(ip)) {
            ip = request.getHeader("HTTP_CLIENT_IP");
        }
        if (ip == null || ip.isEmpty() || "unknown".equalsIgnoreCase(ip)) {
            ip = request.getHeader("HTTP_X_FORWARDED_FOR");
        }
        if (ip == null || ip.isEmpty() || "unknown".equalsIgnoreCase(ip)) {
            ip = request.getRemoteAddr();
        }

        // 여러 IP가 있는 경우 첫 번째 IP 사용
        if (ip != null && ip.contains(",")) {
            ip = ip.split(",")[0].trim();
        }

        return ip;
    }
}
