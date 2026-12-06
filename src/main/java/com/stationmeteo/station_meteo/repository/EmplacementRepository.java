package com.stationmeteo.station_meteo.repository;

import com.stationmeteo.station_meteo.model.Emplacement;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmplacementRepository extends JpaRepository<Emplacement, Long> {
}
