package com.hospital.common.starter;

import com.hospital.common.core.exception.BizException;
import com.hospital.common.core.result.ErrorCode;
import com.hospital.common.core.result.Result;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@Slf4j
@Configuration
public class HospitalAutoConfiguration {

    @RestControllerAdvice
    public static class GlobalExceptionHandler {

        @ExceptionHandler(BizException.class)
        public Result<Void> handleBiz(BizException e) {
            log.warn("[BizException] code={}, msg={}", e.getCode(), e.getMessage());
            return Result.fail(e.getCode(), e.getMessage());
        }

        @ExceptionHandler(IllegalArgumentException.class)
        public Result<Void> handleIllegal(IllegalArgumentException e) {
            return Result.fail(ErrorCode.BAD_REQUEST.code, e.getMessage());
        }

        @ExceptionHandler(Exception.class)
        public Result<Void> handleDefault(Exception e) {
            log.error("[Exception]", e);
            return Result.fail(ErrorCode.INTERNAL_ERROR.code, "系统繁忙，请稍后重试");
        }
    }
}
