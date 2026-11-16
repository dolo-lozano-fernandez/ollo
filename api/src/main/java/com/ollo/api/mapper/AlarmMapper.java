package com.ollo.api.mapper;

import com.ollo.api.dto.AlarmHistoryResponseDto;
import com.ollo.api.model.Alarm;
import com.ollo.api.model.Sensor;
import org.springframework.stereotype.Component;

@Component
public class AlarmMapper {

    public AlarmHistoryResponseDto toHistory(Alarm alarm){
        Sensor sensor = alarm.getSensor();
        String acknowledgedBy = alarm.getAcknowledgedBy() != null
                ? alarm.getAcknowledgedBy().getUserName()
                : null;

        return new AlarmHistoryResponseDto(
                sensor.getName(),
                sensor.getUnit(),
                alarm.getLimitType(),
                alarm.getPriority(),
                alarm.getMessage(),
                alarm.getTriggerValue(),
                alarm.getLimitValue(),
                alarm.getRaisedAt(),
                alarm.getClearedAt(),
                alarm.getAcknowledgedAt(),
                acknowledgedBy,
                alarm.getAckComment(),
                sensor.getTag()
        );
    }
}
