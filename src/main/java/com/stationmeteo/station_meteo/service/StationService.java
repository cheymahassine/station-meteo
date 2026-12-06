package com.stationmeteo.station_meteo.service;

import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class StationService {

    private final StationInfoBean stationInfoBean;
    private MqttStatusBean mqttStatusBean;

    // 1. INJECTION PAR CONSTRUCTEUR
    public StationService(StationInfoBean stationInfoBean) {
        this.stationInfoBean = stationInfoBean;
    }

    // 2. INJECTION PAR SETTER
    @Autowired
    public void setMqttStatusBean(MqttStatusBean mqttStatusBean) {
        this.mqttStatusBean = mqttStatusBean;
    }

    // Exécuté automatiquement par Spring dès que les injections sont finies
    @PostConstruct
    public void afficherLogsDemarrage() {
        System.out.println("=========================================");
        System.out.println("[BEAN CONSTRUCTEUR] Station : " + stationInfoBean.getNomStation() + " v" + stationInfoBean.getVersion());
        System.out.println("[BEAN SETTER] Statut MQTT : " + mqttStatusBean.getStatut());
        System.out.println("=========================================");
    }

    public StationInfoBean getStationInfoBean() {
        return stationInfoBean;
    }

    public MqttStatusBean getMqttStatusBean() {
        return mqttStatusBean;
    }
}