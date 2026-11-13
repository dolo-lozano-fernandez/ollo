package com.ollo.api.service;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.ollo.api.dto.PendingAlarmResponseDto;
import com.ollo.api.exception.ResourceNotFoundException;
import com.ollo.api.mapper.PendingAlarmMapper;
import com.ollo.api.model.Alarm;
import com.ollo.api.model.AppUser;
import com.ollo.api.model.PendingAlarm;
import com.ollo.api.repository.AlarmRepository;
import com.ollo.api.repository.AppUserRepository;
import com.ollo.api.repository.PendingAlarmRepository;

/**
 * Implementación por defecto de {@link AlarmService}.
 */
@Service
public class AlarmServiceImpl implements AlarmService {

    private final PendingAlarmRepository pendingAlarmRepository;
    private final PendingAlarmMapper pendingAlarmMapper;
    private final AlarmRepository alarmRepository;
    private final AppUserRepository appUserRepository;

    public AlarmServiceImpl(PendingAlarmRepository pendingAlarmRepository, AppUserRepository appUserRepository, AlarmRepository alarmRepository, PendingAlarmMapper pendingAlarmMapper) {
        this.pendingAlarmRepository = pendingAlarmRepository;
        this.pendingAlarmMapper = pendingAlarmMapper;
        this.appUserRepository = appUserRepository;
        this.alarmRepository = alarmRepository;
    }

        /**
     * {@inheritDoc}
     *
     * <p>Esta implementación consulta la vista {@code v_pending_alarm}, que
     * agrupa las alarmas activas y las no reconocidas en una sola consulta.
     */
    @Transactional(readOnly = true)
    @Override
    public List<PendingAlarmResponseDto> findPending() {
        List<PendingAlarm> pendingAlarmList = pendingAlarmRepository.findAllByOrderByRaisedAtDesc();
        List<PendingAlarmResponseDto> pendingAlarmResponseDtoList = new ArrayList<>();
        for (PendingAlarm pendingAlarm : pendingAlarmList) {

            pendingAlarmResponseDtoList.add(pendingAlarmMapper.toDto(pendingAlarm));
        }

        return pendingAlarmResponseDtoList;
    }

    @Override
    @Transactional
    public void acknowledge(Long id, String comment, String username) {

        Alarm alarm = alarmRepository.findById(id).orElse(null);

        if (alarm == null) {
            throw new ResourceNotFoundException("Alarm not found");

        }

        AppUser user = appUserRepository.findByUserName(username).orElse(null);

        if (user == null) {
            throw new ResourceNotFoundException( "User not found");

        }

        if(comment == null || comment.isBlank()){
            comment = null;
        }

        if(comment != null){
           comment= comment.trim();
        }

        alarm.acknowledge(user, Instant.now(), comment);
        alarmRepository.save(alarm);
    }

}
