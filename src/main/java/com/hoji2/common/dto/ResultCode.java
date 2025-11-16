package com.hoji2.common.dto;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

/**
 * API 응답 코드 정의
 */
@Getter
@RequiredArgsConstructor
public enum ResultCode {
    // 성공
    SUCCESS("0000", "Success"),

    // 클라이언트 에러 (4xxx)
    BAD_REQUEST("4000", "Bad Request"),
    INVALID_PARAMETER("4001", "Invalid Parameter"),
    UNAUTHORIZED("4010", "Unauthorized"),
    FORBIDDEN("4030", "Forbidden"),
    NOT_FOUND("4040", "Not Found"),
    METHOD_NOT_ALLOWED("4050", "Method Not Allowed"),
    CONFLICT("4090", "Conflict"),

    // 서버 에러 (5xxx)
    INTERNAL_SERVER_ERROR("5000", "Internal Server Error"),
    SERVICE_UNAVAILABLE("5030", "Service Unavailable"),

    // 비즈니스 에러 (사용자 정의)
    USER_NOT_FOUND("4041", "User Not Found"),
    USER_ALREADY_EXISTS("4091", "User Already Exists"),
    INVALID_USER_DATA("4002", "Invalid User Data");

    private final String code;
    private final String message;
}
