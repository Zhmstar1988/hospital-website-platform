package com.hospital.common.core.exception;

import com.hospital.common.core.result.ErrorCode;
import lombok.Getter;

@Getter
public class BizException extends RuntimeException {
    private final int code;

    public BizException(String message) {
        super(message);
        this.code = 500;
    }

    public BizException(int code, String message) {
        super(message);
        this.code = code;
    }

    public BizException(ErrorCode errorCode) {
        super(errorCode.message);
        this.code = errorCode.code;
    }

    public BizException(ErrorCode errorCode, String message) {
        super(message);
        this.code = errorCode.code;
    }
}
