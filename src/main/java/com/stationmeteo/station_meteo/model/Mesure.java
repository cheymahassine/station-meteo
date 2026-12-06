package com.stationmeteo.station_meteo.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
public class Mesure {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Double temperature;
    private Double humidite;
    private LocalDateTime dateHeure;

    @ManyToOne
    @JoinColumn(name = "capteur_id")
    private Capteur capteur;

    public Mesure() {
    }

    public Mesure(Double temperature, Double humidite, LocalDateTime dateHeure, Capteur capteur) {
        this.temperature = temperature;
        this.humidite = humidite;
        this.dateHeure = dateHeure;
        this.capteur = capteur;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Double getTemperature() { return temperature; }
    public void setTemperature(Double temperature) { this.temperature = temperature; }

    public Double getHumidite() { return humidite; }
    public void setHumidite(Double humidite) { this.humidite = humidite; }

    public LocalDateTime getDateHeure() { return dateHeure; }
    public void setDateHeure(LocalDateTime dateHeure) { this.dateHeure = dateHeure; }

    public Capteur getCapteur() { return capteur; }
    public void setCapteur(Capteur capteur) { this.capteur = capteur; }
}