package com.fithub.activityservice.application.service;

import com.fithub.activityservice.domain.model.ActivityType;

public interface ActivityTypeService {

    /**
     * Get an activity type by its code. Throw an exception if there isn't
     * any activity with that code.
     * @param code Activity type code
     * @return Activity type found
     */
    ActivityType getActivityTypeByCode(String code);
}
