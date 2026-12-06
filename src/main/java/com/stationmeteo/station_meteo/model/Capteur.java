package com.stationmeteo.station_meteo.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

@Entity
public class Capteur {

    @Id
    @NotBlank(message = "L'identifiant est obligatoire (ex: C01)")
    @Pattern(regexp = "^[A-Z0-9]{2,10}$", message = "L'identifiant doit contenir 2 à 10 majuscules/chiffres (ex: C01)")
    private String id;

    @NotBlank(message = "Le nom du capteur est obligatoire")
    @Size(min = 3, max = 50, message = "Le nom doit contenir entre 3 et 50 caractères")
    private String nom;

    @NotBlank(message = "Le type de capteur est obligatoire (ex: Temp/Hum)")
    private String type;

    private boolean actif = true;

    @ManyToOne
    @JoinColumn(name = "emplacement_id")
    private Emplacement emplacement;

    public Capteur() {
    }

    public Capteur(String id, String nom, String type, boolean actif, Emplacement emplacement) {
        this.id = id;
        this.nom = nom;
        this.type = type;
        this.actif = actif;
        this.emplacement = emplacement;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }

    public boolean isActif() { return actif; }
    public void setActif(boolean actif) { this.actif = actif; }

    public Emplacement getEmplacement() { return emplacement; }
    public void setEmplacement(Emplacement emplacement) { this.emplacement = emplacement; }
}