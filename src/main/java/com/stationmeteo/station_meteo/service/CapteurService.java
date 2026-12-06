package com.stationmeteo.station_meteo.service;

import com.stationmeteo.station_meteo.model.Capteur;
import com.stationmeteo.station_meteo.model.Emplacement;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class CapteurService {

    private final List<Emplacement> emplacements = new ArrayList<>();
    private final List<Capteur> capteurs = new ArrayList<>();

    public CapteurService() {
        // On initialise quelques emplacements par défaut
        Emplacement serre = new Emplacement(1L, "Serre A1", "Serre agricole principale");
        Emplacement toit = new Emplacement(2L, "Toit Bât. B", "Station extérieure sur le toit");
        Emplacement labo = new Emplacement(3L, "Laboratoire IoT", "Salle de test intérieure");

        emplacements.add(serre);
        emplacements.add(toit);
        emplacements.add(labo);

        // On initialise 2 capteurs d'exemple
        capteurs.add(new Capteur("C01", "Capteur Serre", "Temp/Hum", true, serre));
        capteurs.add(new Capteur("C02", "Capteur Ext", "Temp/Hum", true, toit));
    }

    public List<Capteur> findAllCapteurs() {
        return capteurs;
    }

    public List<Emplacement> findAllEmplacements() {
        return emplacements;
    }

    public Optional<Capteur> findCapteurById(String id) {
        return capteurs.stream().filter(c -> c.getId().equalsIgnoreCase(id)).findFirst();
    }

    public Emplacement findEmplacementById(Long id) {
        return emplacements.stream()
                .filter(e -> e.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    public boolean existsById(String id) {
        return findCapteurById(id).isPresent();
    }

    public void saveCapteur(Capteur capteur, Long emplacementId) {
        capteur.setEmplacement(findEmplacementById(emplacementId));
        // Si le capteur existe déjà (modification), on le remplace
        capteurs.removeIf(c -> c.getId().equalsIgnoreCase(capteur.getId()));
        capteurs.add(capteur);
    }

    public void deleteCapteur(String id) {
        capteurs.removeIf(c -> c.getId().equalsIgnoreCase(id));
    }
}
