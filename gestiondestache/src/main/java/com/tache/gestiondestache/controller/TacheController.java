package com.tache.gestiondestache.controller;

import com.tache.gestiondestache.model.Statut;
import com.tache.gestiondestache.model.Tache;
import com.tache.gestiondestache.service.TacheCrudService;
import com.tache.gestiondestache.service.TacheStatusService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/taches")
public class TacheController {

    private final TacheCrudService tacheCrudService;
    private final TacheStatusService tacheStatusService;

    public TacheController(TacheCrudService tacheCrudService, TacheStatusService tacheStatusService) {
        this.tacheCrudService = tacheCrudService;
        this.tacheStatusService = tacheStatusService;
    }

    // Afficher toutes les tâches
    @GetMapping()
    public String listeTaches(Model model) {
        model.addAttribute("taches", tacheCrudService.findAll());
        model.addAttribute("tache", new Tache());
        return "taches/index";
    }

    // Ajouter une tâche
    @PostMapping("/ajouter")
    public String ajouterTache(@ModelAttribute Tache tache) {
        tacheCrudService.create(tache);
        return "redirect:/taches";
    }

    // Afficher formulaire
    @GetMapping("/modifier/{id}")
    public String afficherFormulaireModification(@PathVariable Long id, Model model) {
        model.addAttribute("tache", tacheCrudService.findById(id));
        model.addAttribute("statuts", Statut.values());
        return "taches/modifier";
    }

    // Traitement modification
    @PutMapping("/modifier/{id}")
    public String modifierTache(@PathVariable Long id, @ModelAttribute Tache tache) {
        tacheCrudService.update(id, tache);
        return "redirect:/taches";
    }
    // Supprimer tâche
    @GetMapping("/supprimer/{id}")
    public String supprimer(@PathVariable Long id) {
        tacheCrudService.delete(id);
        return "redirect:/taches";
    }

    // Marquer tâche comme terminée ou en_cours
    @GetMapping("/terminer/{id}")
    public String terminerTache(@PathVariable Long id) {
        tacheStatusService.marquerCommeTerminee(id);
        return "redirect:/taches";
    }
}
