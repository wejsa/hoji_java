package com.hoji2.common.context;

import lombok.Builder;
import lombok.Getter;

/**
 * 요청 컨텍스트 정보
 * ThreadLocal을 통해 전역에서 접근 가능합니다.
 */
@Getter
@Builder
public class RequestContext {

    private static final ThreadLocal<RequestContext> contextHolder = new ThreadLocal<>();

    private String requestId;
    private String userId;
    private String userAgent;
    private String clientIp;

    /**
     * 현재 스레드의 컨텍스트 설정
     */
    public static void set(RequestContext context) {
        contextHolder.set(context);
    }

    /**
     * 현재 스레드의 컨텍스트 조회
     */
    public static RequestContext get() {
        return contextHolder.get();
    }

    /**
     * 현재 스레드의 컨텍스트 제거
     */
    public static void clear() {
        contextHolder.remove();
    }

    /**
     * 요청 ID 조회 (null-safe)
     */
    public static String getRequestId() {
        RequestContext context = get();
        return context != null ? context.requestId : null;
    }

    /**
     * 사용자 ID 조회 (null-safe)
     */
    public static String getUserId() {
        RequestContext context = get();
        return context != null ? context.userId : null;
    }
}
