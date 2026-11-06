package com.ollo.api.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.ollo.api.dto.PendingAlarmResponseDto;
import com.ollo.api.mapper.PendingAlarmMapper;
import com.ollo.api.model.PendingAlarm;
import com.ollo.api.repository.PendingAlarmRepository;



@Service 
public class AlarmServiceImpl implements AlarmService{
    private  final PendingAlarmRepository pendingAlarmRepository;
     private  final PendingAlarmMapper pendingAlarmMapper;


     public AlarmServiceImpl(PendingAlarmRepository pendingAlarmRepository, PendingAlarmMapper pendingAlarmMapper) {
        this.pendingAlarmRepository = pendingAlarmRepository;
        this.pendingAlarmMapper = pendingAlarmMapper;
     }



     @Transactional(readOnly = true)
     @Override
    public List<PendingAlarmResponseDto> findPending(){
      List<PendingAlarm> pendingAlarmList = pendingAlarmRepository.findAllByOrderByRaisedAtDesc();
        List<PendingAlarmResponseDto> pendingAlarmResponseDtoList= new ArrayList<>();
      for(PendingAlarm pendingAlarm :pendingAlarmList){
        
        pendingAlarmResponseDtoList.add(pendingAlarmMapper.toDto(pendingAlarm));
      }
    
    
    return pendingAlarmResponseDtoList;
    }


}
