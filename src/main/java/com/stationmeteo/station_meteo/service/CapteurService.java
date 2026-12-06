package com.stationmeteo.station_meteo.service;

import com.stationmeteo.station_meteo.model.Capteur;
import com.stationmeteo.station_meteo.model.Emplacement;
import com.stationmeteo.station_meteo.repository.CapteurRepository;
import com.stationmeteo.station_meteo.repository.EmplacementRepository;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CapteurService {

    private final CapteurRepository capteurRepository;
    private final EmplacementRepository emplacementRepository;

    public CapteurService(CapteurRepository capteurRepository, EmplacementRepository emplacementRepository) {
        this.capteurRepository = capteurRepository;
        this.emplacementRepository = emplacementRepository;
    }

    @PostConstruct
    public void initData() {
        if (emplacementRepository.count() == 0) {
            Emplacement serre = emplacementRepository.save(new Emplacement("Serre A1", "Serre agricole principale"));
            Emplacement toit = emplacementRepository.save(new Emplacement("Toit Bât. B", "Station extérieure sur le toit"));
            emplacementRepository.save(new Emplacement("Laboratoire IoT", "Salle de test intérieure"));

            if (capteurRepository.count() == 0) {
                capteurRepository.save(new Capteur("C01", "Capteur Serre", "Temp/Hum", true, serre));
                capteurRepository.save(new Capteur("C02", "Capteur Ext", "Temp/Hum", true, toit));
            }
        }
    }

    public List<Capteur> findAllCapteurs() {
        return capteurRepository.findAll();
    }

    public List<Emplacement> findAllEmplacements() {
        return emplacementRepository.findAll();
    }

    public Optional<Capteur> findCapteurById(String id) {
        return capteurRepository.findById(id);
    }

    public Emplacement findEmplacementById(Long id) {
        return emplacementRepository.findById(id).orElse(null);
    }

    public boolean existsById(String id) {
        return capteurRepository.existsById(id);
    }

    public void saveCapteur(Capteur capteur, Long emplacementId) {
        capteur.setEmplacement(findEmplacementById(emplacementId));
        capteurRepository.save(capteur);
    }

    public void deleteCapteur(String id) {
        capteurRepository.deleteById(id);
    }
}