package com.hoji2.common.exception;

import com.hoji2.common.dto.ResultCode;
import lombok.Getter;

/**
 * 비즈니스 로직 처리 중 발생하는 예외
 */
@Getter
public class BusinessException extends RuntimeException {

    private final ResultCode resultCode;
    private final String customMessage;

    public BusinessException(ResultCode resultCode) {
        super(resultCode.getMessage());
        this.resultCode = resultCode;
        this.customMessage = null;
    }

    public BusinessException(ResultCode resultCode, String customMessage) {
        super(customMessage);
        this.resultCode = resultCode;
        this.customMessage = customMessage;
    }

    public BusinessException(ResultCode resultCode, Throwable cause) {
        super(resultCode.getMessage(), cause);
        this.resultCode = resultCode;
        this.customMessage = null;
    }

    public String getErrorMessage() {
        return customMessage != null ? customMessage : resultCode.getMessage();
    }
}
