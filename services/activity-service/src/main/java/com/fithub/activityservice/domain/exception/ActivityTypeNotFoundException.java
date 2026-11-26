package com.fithub.activityservice.domain.exception;

public class ActivityTypeNotFoundException extends ActivityException{

    public ActivityTypeNotFoundException(String code) {
        super(
                ActivityErrorCode.ACTIVITY_TYPE_NOT_FOUND,
                String.format(ActivityErrorCode.ACTIVITY_TYPE_NOT_FOUND.getMessage(), code),
                null
        );
    }
}
