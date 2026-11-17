package com.ollo.api.service;

import org.springframework.stereotype.Service;

@Service
public class DeviceStatusServiceImpl implements DeviceStatusService{

private volatile boolean online= false;


    @Override
    public void updateStatus(String status){
            online = "online".equals(status);
    }


    @Override
    public boolean isOnline(){
        return online;
    }
}
