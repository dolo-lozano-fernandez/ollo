package com.ollo.api.service;


public interface DeviceStatusService {

    void updateStatus(String status);
    boolean isOnline();
}
