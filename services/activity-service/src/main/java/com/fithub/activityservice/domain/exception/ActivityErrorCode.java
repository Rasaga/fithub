package com.fithub.activityservice.domain.exception;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Getter
public enum ActivityErrorCode {

    ACTIVITY_TYPE_NOT_FOUND("ACT-001", "No se ha encontrado el tipo de actividad %s");

    private final String code;
    private final String message;
}
