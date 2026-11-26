package com.fithub.activityservice.domain.exception;

import lombok.Getter;

@Getter
public class ActivityException extends RuntimeException{

    private final ActivityErrorCode errorCode;

    public ActivityException(
            ActivityErrorCode errorCode,
            String message,
            Throwable cause) {
        super(message, cause);
        this.errorCode = errorCode;
    }
}
