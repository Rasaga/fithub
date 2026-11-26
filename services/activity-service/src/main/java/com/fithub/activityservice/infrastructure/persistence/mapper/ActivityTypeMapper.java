package com.fithub.activityservice.infrastructure.persistence.mapper;

import com.fithub.activityservice.domain.model.ActivityType;
import com.fithub.activityservice.infrastructure.persistence.entity.ActivityTypeEntity;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ActivityTypeMapper {

    ActivityType toDomain(ActivityTypeEntity entity);

    ActivityTypeEntity toEntity(ActivityType domain);
}
