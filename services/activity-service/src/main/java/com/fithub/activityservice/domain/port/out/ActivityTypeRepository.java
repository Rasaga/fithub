package com.fithub.activityservice.domain.port.out;

import com.fithub.activityservice.domain.model.ActivityType;

import java.util.Optional;

public interface ActivityTypeRepository {

    Optional<ActivityType> findByCode(String code);
}
