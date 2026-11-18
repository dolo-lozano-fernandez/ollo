package com.ollo.api.service;

import com.ollo.api.model.EventType;
import org.springframework.stereotype.Service;

@Service
public class DeviceStatusServiceImpl implements DeviceStatusService{
private final EventLogService eventLogService;
private volatile boolean online= false;

    public DeviceStatusServiceImpl(EventLogService eventLogService) {
        this.eventLogService = eventLogService;
    }

    @Override
    public void updateStatus(String status){

        boolean wasOnline= this.online;
        boolean isOnline= "online".equals(status);
        this.online = isOnline;
            if(wasOnline != isOnline){
                eventLogService.log(EventType.DEVICE_STATE_CHANGE, isOnline ? "El equipo recuperó la comunicación" : "El equipo perdió la comunicación", null,null);

            }
    }

    @Override
    public boolean isOnline(){
        return online;
    }
}
