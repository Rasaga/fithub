package com.fithub.activityservice.application.service.impl;

import com.fithub.activityservice.domain.exception.ActivityTypeNotFoundException;
import com.fithub.activityservice.domain.model.ActivityType;
import com.fithub.activityservice.domain.port.out.ActivityTypeRepository;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
class ActivityTypeServiceImplTest {

    @Mock
    private ActivityTypeRepository activityTypeRepository;

    @InjectMocks
    private ActivityTypeServiceImpl activityTypeService;

    @Test
    @DisplayName("TEST getActivityTypeByCode - CASE OK")
    void getActivityTypeByCodeOK() {
        String codigoOk = "EXISTE";
        ActivityType activityType = new ActivityType();
        activityType.setCode(codigoOk);
        activityType.setId(1L);
        activityType.setName("OK");
        Mockito.when(activityTypeRepository.findByCode(codigoOk))
                .thenReturn(Optional.of(activityType));

        ActivityType result = activityTypeService.getActivityTypeByCode(codigoOk);
        assertNotNull(result.getCode());
        assertEquals(codigoOk, result.getCode());
        Mockito.verify(activityTypeRepository).findByCode(codigoOk);
    }

    @Test
    @DisplayName("TEST getActivityTypeByCode - Case KO")
    void getActivityTypeByCodeKO() {
        String codigoKo = "NO EXISTE";
        Mockito.when(activityTypeRepository.findByCode(codigoKo))
                .thenReturn(Optional.empty());

        assertThrows(ActivityTypeNotFoundException.class,
                () -> activityTypeService.getActivityTypeByCode(codigoKo));

        Mockito.verify(activityTypeRepository).findByCode(codigoKo);
    }
}