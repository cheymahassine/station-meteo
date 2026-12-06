package com.stationmeteo.station_meteo.repository;

import com.stationmeteo.station_meteo.model.Capteur;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CapteurRepository extends JpaRepository<Capteur, String> {
}