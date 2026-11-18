package com.ollo.api.service;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

import com.ollo.api.dto.AlarmHistoryResponseDto;
import com.ollo.api.exception.InvalidRequestException;
import com.ollo.api.mapper.AlarmMapper;
import com.ollo.api.model.EventType;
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
    private final AlarmMapper alarmMapper;
    private final EventLogService eventLogService;

    public AlarmServiceImpl(PendingAlarmRepository pendingAlarmRepository, PendingAlarmMapper pendingAlarmMapper, AlarmRepository alarmRepository, AppUserRepository appUserRepository, AlarmMapper alarmMapper, EventLogService eventLogService) {
        this.pendingAlarmRepository = pendingAlarmRepository;
        this.pendingAlarmMapper = pendingAlarmMapper;
        this.alarmRepository = alarmRepository;
        this.appUserRepository = appUserRepository;
        this.alarmMapper = alarmMapper;
        this.eventLogService = eventLogService;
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

        eventLogService.log(EventType.ALARM_ACKNOWLEDGED, "Reconoció la alarma de " + alarm.getSensor().getTag() + " (" + alarm.getLimitType() + ")", user,alarm.getSensor().getDevice());



    }

    @Override
    @Transactional(readOnly = true)
    public List<AlarmHistoryResponseDto> findHistory(Instant from, Instant to){
        if(from.isAfter(to)){
            throw  new InvalidRequestException("From must be before to");
        }

        List<Alarm> alarms = alarmRepository.findByRaisedAtBetweenOrderByRaisedAtDesc(from,to);
        List<AlarmHistoryResponseDto> alarmHistoryResponseList= new ArrayList<>();

        for(Alarm alarm :alarms){
            alarmHistoryResponseList.add(alarmMapper.toHistory(alarm));

        }
        return alarmHistoryResponseList;
    }
}
