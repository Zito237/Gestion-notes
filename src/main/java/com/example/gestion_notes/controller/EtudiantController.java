package com.example.gestion_notes.controller;

import com.example.gestion_notes.model.Etudiant;
import com.example.gestion_notes.service.EtudiantService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Collection;
import java.util.Map;
import java.util.stream.Collectors;

@Controller
@RequestMapping("/etudiants")
public class EtudiantController {
    
    @Autowired
    private EtudiantService etudiantService;

    @GetMapping
    public String listEtudiants(Model model) {
        List<Etudiant> etudiants = etudiantService.getAllEtudiants();

        Map<Long, Double> moyennesMap = etudiants.stream()
                .collect(Collectors.toMap(
                        Etudiant::getId,
                        e -> etudiantService.calculerMoyenneGenerale(e.getId())
                ));

        Map<Long, Boolean> admisMap = etudiants.stream()
                .collect(Collectors.toMap(
                        Etudiant::getId,
                        e -> etudiantService.estAdmis(e.getId())
                ));

        long nbAdmis    = admisMap.values().stream().filter(v -> v).count();
        long nbRefuses  = admisMap.values().stream().filter(v -> !v)
                .filter(v -> { return true; }) // compté uniquement si moyenne > 0
                .count();
        // Plus précis :
        long nbSansNotes = moyennesMap.values().stream().filter(v -> v == 0.0).count();
        long nbRefusesFinal = etudiants.size() - nbAdmis - nbSansNotes;

        model.addAttribute("etudiants", etudiants);
        model.addAttribute("moyennesMap", moyennesMap);
        model.addAttribute("admisMap", admisMap);
        model.addAttribute("nbAdmis", nbAdmis);
        model.addAttribute("nbRefuses", nbRefusesFinal);
        model.addAttribute("nbSansNotes", nbSansNotes);
        model.addAttribute("pageTitle", "Liste des Étudiants");

        return "etudiants/list";
    }
    
    @GetMapping("/nouveau")
    public String showCreateForm(Model model) {
        model.addAttribute("etudiant", new Etudiant());
        model.addAttribute("pageTitle", "Nouvel Étudiant");
        return "etudiants/form";
    }
    
    @PostMapping
    public String createEtudiant(@Valid @ModelAttribute Etudiant etudiant, 
                                BindingResult result, Model model) {
        if (result.hasErrors()) {
            model.addAttribute("pageTitle", "Nouvel Étudiant");
            return "etudiants/form";
        }
        
        if (etudiantService.existsByMatricule(etudiant.getMatricule())) {
            model.addAttribute("error", "Un étudiant avec ce matricule existe déjà");
            model.addAttribute("pageTitle", "Nouvel Étudiant");
            return "etudiants/form";
        }
        
        etudiantService.saveEtudiant(etudiant);
        return "redirect:/etudiants";
    }
    
    @GetMapping("/{id}")
    public String viewEtudiant(@PathVariable Long id, Model model) {
        return etudiantService.getEtudiantById(id)
            .map(etudiant -> {
                model.addAttribute("etudiant", etudiant);
                model.addAttribute("moyenne", etudiantService.calculerMoyenneGenerale(id));
                model.addAttribute("pageTitle", "Détails de l'Étudiant");
                return "etudiants/view";
            })
            .orElse("redirect:/etudiants");
    }
    
    @GetMapping("/{id}/modifier")
    public String showEditForm(@PathVariable Long id, Model model) {
        return etudiantService.getEtudiantById(id)
            .map(etudiant -> {
                model.addAttribute("etudiant", etudiant);
                model.addAttribute("pageTitle", "Modifier l'Étudiant");
                return "etudiants/form";
            })
            .orElse("redirect:/etudiants");
    }
    
    @PostMapping("/{id}")
    public String updateEtudiant(@PathVariable Long id, 
                                @Valid @ModelAttribute Etudiant etudiant,
                                BindingResult result, Model model) {
        if (result.hasErrors()) {
            model.addAttribute("pageTitle", "Modifier l'Étudiant");
            return "etudiants/form";
        }
        
        etudiant.setId(id);
        etudiantService.saveEtudiant(etudiant);
        return "redirect:/etudiants";
    }
    
    @GetMapping("/{id}/supprimer")
    public String deleteEtudiant(@PathVariable Long id) {
        etudiantService.deleteEtudiant(id);
        return "redirect:/etudiants";
    }
    
    @GetMapping("/multi")
    public String showMultiCreateForm(Model model) {
        model.addAttribute("pageTitle", "Saisie Multiple d'Étudiants");
        return "etudiants/multi";
    }
    
    @PostMapping("/multi")
    public String createMultipleEtudiants(@RequestParam int effectif, Model model) {
        model.addAttribute("effectif", effectif);
        model.addAttribute("pageTitle", "Saisie des Étudiants");
        return "etudiants/multi";
    }

}