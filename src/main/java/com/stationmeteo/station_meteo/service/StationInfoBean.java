package com.stationmeteo.station_meteo.service;

import org.springframework.stereotype.Component;

@Component
public class StationInfoBean {

    public String getNomStation() {
        return "Station Météo Connectée";
    }

    public String getVersion() {
        return "1.0.0";
    }

    public String getMessageBienvenue() {
        return "Bienvenue sur la Plateforme de Supervision Environnementale";
    }
}