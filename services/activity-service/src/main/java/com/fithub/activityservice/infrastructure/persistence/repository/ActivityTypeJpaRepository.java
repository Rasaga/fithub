package com.fithub.activityservice.infrastructure.persistence.repository;

import com.fithub.activityservice.infrastructure.persistence.entity.ActivityTypeEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ActivityTypeJpaRepository
        extends JpaRepository<ActivityTypeEntity, Long> {

    Optional<ActivityTypeEntity> findByCode(String code);
}
