package com.chaohu.campusparttime.exception;

/**
 * 用户上下文异常
 */
public class UserContextException extends RuntimeException {

    public UserContextException(String message) {
        super(message);
    }

    public UserContextException(String message, Throwable cause) {
        super(message, cause);
    }


}