package com.hospital.common.core.result;

public enum ErrorCode {
    SUCCESS(200, "success"),
    BAD_REQUEST(400, "bad request"),
    UNAUTHORIZED(401, "unauthorized"),
    FORBIDDEN(403, "forbidden"),
    NOT_FOUND(404, "not found"),
    CONFLICT(409, "conflict"),
    INTERNAL_ERROR(500, "internal error"),

    // 业务错误 1xxxx
    PATIENT_NOT_FOUND(10001, "用户不存在"),
    DOCTOR_NOT_FOUND(10002, "医师不存在"),
    DEPARTMENT_NOT_FOUND(10003, "科室不存在"),
    APPOINTMENT_NOT_FOUND(10004, "预约挂号不存在"),
    MEDICINE_NOT_FOUND(10005, "药品不存在"),
    PRESCRIPTION_NOT_FOUND(10006, "处方不存在"),
    PAYMENT_NOT_FOUND(10007, "缴费单不存在"),

    STOCK_INSUFFICIENT(10101, "药品库存不足"),
    DUPLICATE_REGISTRATION(10102, "重复挂号"),
    ACCOUNT_EXISTS(10103, "账号已存在"),
    INVALID_CREDENTIALS(10104, "账号或密码错误"),
    APPOINTMENT_PAID(10105, "预约已支付"),
    APPOINTMENT_CANCELLED(10106, "预约已取消"),

    STOCK_DEDUCT_FAILED(10201, "库存扣减失败"),
    DOCTOR_VERIFY_FAILED(10202, "医师校验失败"),
    PAYMENT_FAILED(10203, "支付失败"),
    INVALID_STATE(10204, "状态异常");

    public final int code;
    public final String message;

    ErrorCode(int code, String message) {
        this.code = code;
        this.message = message;
    }
}
