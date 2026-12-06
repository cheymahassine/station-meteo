package com.stationmeteo.station_meteo.controller;

import com.stationmeteo.station_meteo.service.StationService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@Controller
public class HomeController {

    private final StationService stationService;

    // Injection par constructeur du StationService
    public HomeController(StationService stationService) {
        this.stationService = stationService;
    }

    @GetMapping("/")
    public String accueil(Model model) {
        // On formate la date/heure actuelle pour l'afficher proprement
        String dateHeure = LocalDateTime.now()
                .format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss"));

        // On envoie les données vers la page HTML via le Model
        model.addAttribute("nomStation", stationService.getStationInfoBean().getNomStation());
        model.addAttribute("version", stationService.getStationInfoBean().getVersion());
        model.addAttribute("messageBienvenue", stationService.getStationInfoBean().getMessageBienvenue());
        model.addAttribute("statutMqtt", stationService.getMqttStatusBean().getStatut());
        model.addAttribute("dateHeure", dateHeure);

        // Retourne le nom du fichier HTML dans src/main/resources/templates/ (sans .html)
        return "index";
    }
}
