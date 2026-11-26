package com.fithub.activityservice.infrastructure.persistence.adapter;

import com.fithub.activityservice.domain.model.ActivityType;
import com.fithub.activityservice.domain.port.out.ActivityTypeRepository;
import com.fithub.activityservice.infrastructure.persistence.mapper.ActivityTypeMapper;
import com.fithub.activityservice.infrastructure.persistence.repository.ActivityTypeJpaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@RequiredArgsConstructor
@Repository
public class ActivityTypePersistenceAdapter
    implements ActivityTypeRepository {

    private final ActivityTypeMapper activityTypeMapper;
    private final ActivityTypeJpaRepository activityTypeJpaRepo;

    @Override
    public Optional<ActivityType> findByCode(String code) {
        return activityTypeJpaRepo
                .findByCode(code)
                .map(activityTypeMapper::toDomain);
    }
}
