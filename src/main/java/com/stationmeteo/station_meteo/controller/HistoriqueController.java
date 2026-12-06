package com.stationmeteo.station_meteo.controller;

import com.stationmeteo.station_meteo.repository.MesureRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HistoriqueController {

    private final MesureRepository mesureRepository;

    public HistoriqueController(MesureRepository mesureRepository) {
        this.mesureRepository = mesureRepository;
    }

    @GetMapping("/historique")
    public String afficherHistorique(Model model) {
        model.addAttribute("mesures", mesureRepository.findAllByOrderByDateHeureDesc());
        return "historique";
    }
}
