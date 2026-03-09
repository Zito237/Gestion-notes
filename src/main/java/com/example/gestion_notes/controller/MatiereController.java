package com.example.gestion_notes.controller;

import com.example.gestion_notes.model.Matiere;
import com.example.gestion_notes.service.MatiereService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@Controller
@RequestMapping("/matieres")
public class MatiereController {
    
    @Autowired
    private MatiereService matiereService;
    
    @GetMapping
    public String listMatieres(Model model) {
        List<Matiere> matieres = matiereService.getAllMatieres();
        model.addAttribute("matieres", matieres);
        model.addAttribute("pageTitle", "Liste des Matières");
        return "matieres/list";
    }
    
    @GetMapping("/nouvelle")
    public String showCreateForm(Model model) {
        model.addAttribute("matiere", new Matiere());
        model.addAttribute("pageTitle", "Nouvelle Matière");
        return "matieres/form";
    }
    
    @PostMapping
    public String createMatiere(@Valid @ModelAttribute Matiere matiere,
                               BindingResult result, Model model) {
        if (result.hasErrors()) {
            model.addAttribute("pageTitle", "Nouvelle Matière");
            return "matieres/form";
        }
        
        if (matiereService.existsByCode(matiere.getCode())) {
            model.addAttribute("error", "Une matière avec ce code existe déjà");
            model.addAttribute("pageTitle", "Nouvelle Matière");
            return "matieres/form";
        }
        
        matiereService.saveMatiere(matiere);
        return "redirect:/matieres";
    }
    
    @GetMapping("/{id}/modifier")
    public String showEditForm(@PathVariable Long id, Model model) {
        return matiereService.getMatiereById(id)
            .map(matiere -> {
                model.addAttribute("matiere", matiere);
                model.addAttribute("pageTitle", "Modifier la Matière");
                return "matieres/form";
            })
            .orElse("redirect:/matieres");
    }
    
    @PostMapping("/{id}")
    public String updateMatiere(@PathVariable Long id,
                               @Valid @ModelAttribute Matiere matiere,
                               BindingResult result, Model model) {
        if (result.hasErrors()) {
            model.addAttribute("pageTitle", "Modifier la Matière");
            return "matieres/form";
        }
        
        matiere.setId(id);
        matiereService.saveMatiere(matiere);
        return "redirect:/matieres";
    }
    
    @GetMapping("/{id}/supprimer")
    public String deleteMatiere(@PathVariable Long id) {
        matiereService.deleteMatiere(id);
        return "redirect:/matieres";
    }
}