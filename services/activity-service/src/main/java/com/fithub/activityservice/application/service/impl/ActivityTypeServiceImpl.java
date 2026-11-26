package com.fithub.activityservice.application.service.impl;

import com.fithub.activityservice.application.service.ActivityTypeService;
import com.fithub.activityservice.domain.exception.ActivityTypeNotFoundException;
import com.fithub.activityservice.domain.model.ActivityType;
import com.fithub.activityservice.domain.port.out.ActivityTypeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ActivityTypeServiceImpl implements ActivityTypeService {

    private final ActivityTypeRepository activityTypeRepository;

    @Override
    public ActivityType getActivityTypeByCode(String code) {
        return activityTypeRepository.findByCode(code)
                .orElseThrow(() -> new ActivityTypeNotFoundException(code));
    }
}
