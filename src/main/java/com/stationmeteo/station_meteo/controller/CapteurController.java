package com.stationmeteo.station_meteo.controller;

import com.stationmeteo.station_meteo.model.Capteur;
import com.stationmeteo.station_meteo.service.CapteurService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/capteurs")
public class CapteurController {

    private final CapteurService capteurService;

    public CapteurController(CapteurService capteurService) {
        this.capteurService = capteurService;
    }

    // 1. READ : Afficher la liste de tous les capteurs
    @GetMapping
    public String listerCapteurs(Model model) {
        model.addAttribute("capteurs", capteurService.findAllCapteurs());
        return "capteurs";
    }

    // 2. CREATE (Formulaire vide)
    @GetMapping("/nouveau")
    public String afficherFormulaireAjout(Model model) {
        model.addAttribute("capteur", new Capteur());
        model.addAttribute("emplacements", capteurService.findAllEmplacements());
        model.addAttribute("modeEdition", false);
        return "capteur-form";
    }

    // 3. UPDATE (Formulaire pré-rempli)
    @GetMapping("/modifier/{id}")
    public String afficherFormulaireModification(@PathVariable String id, Model model) {
        Capteur capteur = capteurService.findCapteurById(id)
                .orElseThrow(() -> new IllegalArgumentException("Capteur introuvable : " + id));
        model.addAttribute("capteur", capteur);
        model.addAttribute("emplacements", capteurService.findAllEmplacements());
        model.addAttribute("modeEdition", true);
        return "capteur-form";
    }

    // 4. ENREGISTRER (Ajout ou Modification avec validation)
    @PostMapping("/enregistrer")
    public String enregistrerCapteur(
            @Valid @ModelAttribute("capteur") Capteur capteur,
            BindingResult result,
            @RequestParam("emplacementId") Long emplacementId,
            @RequestParam("modeEdition") boolean modeEdition,
            Model model) {

        // Vérifier si l'ID existe déjà lors d'un nouvel ajout
        if (!modeEdition && capteurService.existsById(capteur.getId())) {
            result.rejectValue("id", "error.capteur", "Cet identifiant existe déjà !");
        }

        // S'il y a des erreurs de validation, on reste sur le formulaire
        if (result.hasErrors()) {
            model.addAttribute("emplacements", capteurService.findAllEmplacements());
            model.addAttribute("modeEdition", modeEdition);
            return "capteur-form";
        }

        capteurService.saveCapteur(capteur, emplacementId);
        return "redirect:/capteurs";
    }

    // 5. DELETE : Supprimer un capteur
    @GetMapping("/supprimer/{id}")
    public String supprimerCapteur(@PathVariable String id) {
        capteurService.deleteCapteur(id);
        return "redirect:/capteurs";
    }
}
