package com.stationmeteo.station_meteo.repository;

import com.stationmeteo.station_meteo.model.Mesure;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface MesureRepository extends JpaRepository<Mesure, Long> {
    // Récupère les mesures de la plus récente à la plus ancienne
    List<Mesure> findAllByOrderByDateHeureDesc();
}