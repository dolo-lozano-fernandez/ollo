package com.ollo.api.model;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

class AlarmStateTest {

    @Test
    void valorEnZonaNormalDevuelveNormal() {

        BigDecimal valor = new BigDecimal("50");
        BigDecimal ll = new BigDecimal("10");
        BigDecimal l  = new BigDecimal("20");
        BigDecimal h  = new BigDecimal("80");
        BigDecimal hh = new BigDecimal("90");

        AlarmState resultado = AlarmState.evaluate(valor, ll, l, h, hh);

        assertEquals(AlarmState.NORMAL, resultado);
    }


    @Test
    void valorEnZonaLLDevuelveLL(){
        BigDecimal valor= new BigDecimal("5");
        BigDecimal ll = new BigDecimal("10");
        BigDecimal l  = new BigDecimal("20");
        BigDecimal h  = new BigDecimal("80");
        BigDecimal hh = new BigDecimal("90");

        AlarmState resultado =AlarmState.evaluate(valor,ll,l,h,hh);
        assertEquals(AlarmState.LOW_LOW,resultado);
    }


    @Test
    void valorEnZonaLDevuelveL(){
        BigDecimal valor= new BigDecimal("15");
        BigDecimal ll = new BigDecimal("10");
        BigDecimal l  = new BigDecimal("20");
        BigDecimal h  = new BigDecimal("80");
        BigDecimal hh = new BigDecimal("90");

        AlarmState resultado =AlarmState.evaluate(valor,ll,l,h,hh);
        assertEquals(AlarmState.LOW,resultado);
    }

    @Test
    void valorEnZonaHhDevuelveHh(){
        BigDecimal valor= new BigDecimal("95");
        BigDecimal ll = new BigDecimal("10");
        BigDecimal l  = new BigDecimal("20");
        BigDecimal h  = new BigDecimal("80");
        BigDecimal hh = new BigDecimal("90");

        AlarmState resultado =AlarmState.evaluate(valor,ll,l,h,hh);
        assertEquals(AlarmState.HIGH_HIGH,resultado);
    }

    @Test
    void valorEnZonaHDevuelveH(){
        BigDecimal valor= new BigDecimal("85");
        BigDecimal ll = new BigDecimal("10");
        BigDecimal l  = new BigDecimal("20");
        BigDecimal h  = new BigDecimal("80");
        BigDecimal hh = new BigDecimal("90");

        AlarmState resultado =AlarmState.evaluate(valor,ll,l,h,hh);
        assertEquals(AlarmState.HIGH,resultado);
    }


    @Test
    void valorEnLimiteLlDevuelveLow(){
        BigDecimal valor= new BigDecimal("10");
        BigDecimal ll = new BigDecimal("10");
        BigDecimal l  = new BigDecimal("20");
        BigDecimal h  = new BigDecimal("80");
        BigDecimal hh = new BigDecimal("90");

        AlarmState resultado =AlarmState.evaluate(valor,ll,l,h,hh);
        assertEquals(AlarmState.LOW,resultado);
    }


    @Test
    void valorEnLimiteHhDevuelveHigh(){
        BigDecimal valor= new BigDecimal("90");
        BigDecimal ll = new BigDecimal("10");
        BigDecimal l  = new BigDecimal("20");
        BigDecimal h  = new BigDecimal("80");
        BigDecimal hh = new BigDecimal("90");

        AlarmState resultado =AlarmState.evaluate(valor,ll,l,h,hh);
        assertEquals(AlarmState.HIGH,resultado);
    }

    @Test
    void valorEnLimiteLDevuelveNormal(){
        BigDecimal valor= new BigDecimal("20");
        BigDecimal ll = new BigDecimal("10");
        BigDecimal l  = new BigDecimal("20");
        BigDecimal h  = new BigDecimal("80");
        BigDecimal hh = new BigDecimal("90");

        AlarmState resultado =AlarmState.evaluate(valor,ll,l,h,hh);
        assertEquals(AlarmState.NORMAL,resultado);
    }

    @Test
    void valorEnLimiteHDevuelveNormal(){
        BigDecimal valor= new BigDecimal("80");
        BigDecimal ll = new BigDecimal("10");
        BigDecimal l  = new BigDecimal("20");
        BigDecimal h  = new BigDecimal("80");
        BigDecimal hh = new BigDecimal("90");

        AlarmState resultado =AlarmState.evaluate(valor,ll,l,h,hh);
        assertEquals(AlarmState.NORMAL,resultado);
    }

}