package com.chaohu.campusparttime.exception;

import lombok.Getter;

@Getter
public class BusinessException extends RuntimeException {
    private final Integer code;
    private final String message;

    public BusinessException(String message) {
        super(message);
        this.code = 500;
        this.message = message;
    }

    public BusinessException(Integer code, String message) {
        super(message);
        this.code = code;
        this.message = message;
    }

    public BusinessException(String message, Throwable cause) {
        super(message, cause);
        this.code = 500;
        this.message = message;
    }

    public BusinessException(Integer code, String message, Throwable cause) {
        super(message, cause);
        this.code = code;
        this.message = message;
    }

    // 常用业务异常
    public static BusinessException of(String message) {
        return new BusinessException(message);
    }

    public static BusinessException of(Integer code, String message) {
        return new BusinessException(code, message);
    }

    // 预定义异常
    public static BusinessException USER_NOT_FOUND = new BusinessException(404, "用户不存在");
    public static BusinessException USER_DISABLED = new BusinessException(403, "用户已被禁用");
    public static BusinessException INVALID_CREDENTIALS = new BusinessException(401, "用户名或密码错误");
    public static BusinessException UNAUTHORIZED = new BusinessException(401, "未授权访问");
    public static BusinessException FORBIDDEN = new BusinessException(403, "权限不足");
    public static BusinessException TOKEN_EXPIRED = new BusinessException(401, "Token已过期");
    public static BusinessException TOKEN_INVALID = new BusinessException(401, "Token无效");
    public static BusinessException DATA_NOT_FOUND = new BusinessException(404, "数据不存在");
    public static BusinessException DATA_DUPLICATE = new BusinessException(400, "数据已存在");
    public static BusinessException PARAM_ERROR = new BusinessException(400, "参数错误");
    public static BusinessException OPERATION_FAILED = new BusinessException(500, "操作失败");
}