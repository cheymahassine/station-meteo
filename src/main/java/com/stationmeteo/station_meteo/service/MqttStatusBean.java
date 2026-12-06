package com.stationmeteo.station_meteo.service;

import org.springframework.stereotype.Component;

@Component
public class MqttStatusBean {

    public String getStatut() {
        return "En attente de configuration (Port 1883)";
    }
}