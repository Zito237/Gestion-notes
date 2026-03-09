package com.example.gestion_notes.controller;

import com.example.gestion_notes.model.Note;
import com.example.gestion_notes.service.EtudiantService;
import com.example.gestion_notes.service.MatiereService;
import com.example.gestion_notes.service.NoteService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@Controller
@RequestMapping("/notes")
public class NoteController {
    
    @Autowired
    private NoteService noteService;
    
    @Autowired
    private EtudiantService etudiantService;
    
    @Autowired
    private MatiereService matiereService;
    
    @GetMapping
    public String listNotes(Model model) {
        List<Note> notes = noteService.getAllNotes();
        model.addAttribute("notes", notes);
        model.addAttribute("pageTitle", "Liste des Notes");
        return "notes/list";
    }
    
    @GetMapping("/nouvelle")
    public String showCreateForm(Model model) {
        model.addAttribute("note", new Note());
        model.addAttribute("etudiants", etudiantService.getAllEtudiants());
        model.addAttribute("matieres", matiereService.getAllMatieres());
        model.addAttribute("pageTitle", "Nouvelle Note");
        return "notes/form";
    }
    
    @PostMapping
    public String createNote(@Valid @ModelAttribute Note note,
                            BindingResult result, Model model) {
        if (result.hasErrors()) {
            model.addAttribute("etudiants", etudiantService.getAllEtudiants());
            model.addAttribute("matieres", matiereService.getAllMatieres());
            model.addAttribute("pageTitle", "Nouvelle Note");
            return "notes/form";
        }
        
        // Vérifier si une note existe déjà pour cet étudiant et cette matière
        if (note.getEtudiant() != null && note.getMatiere() != null &&
            noteService.existsNoteForEtudiantAndMatiere(
                note.getEtudiant().getId(),
                note.getMatiere().getId()
            )) {
            model.addAttribute("error", 
                "Une note existe déjà pour cet étudiant dans cette matière");
            model.addAttribute("etudiants", etudiantService.getAllEtudiants());
            model.addAttribute("matieres", matiereService.getAllMatieres());
            model.addAttribute("pageTitle", "Nouvelle Note");
            return "notes/form";
        }
        
        noteService.saveNote(note);
        return "redirect:/notes";
    }

    @GetMapping("/saisie-par-matiere")
    public String showSaisieParMatiere(Model model) {
        model.addAttribute("matieres", matiereService.getAllMatieres());
        model.addAttribute("pageTitle", "Saisie des Notes par Matière");
        return "notes/notes-saisie";
    }
    
    @PostMapping("/saisie-par-matiere")
    public String processSaisieParMatiere(@RequestParam Long matiereId, Model model) {
        return matiereService.getMatiereById(matiereId)
            .map(matiere -> {
                model.addAttribute("matiere", matiere);
                model.addAttribute("etudiants", etudiantService.getAllEtudiants());
                model.addAttribute("pageTitle", "Saisie des Notes - " + matiere.getNom());
                return "notes/notes-saisie";
            })
            .orElse("redirect:/notes");
    }
    
    @PostMapping("/saisie-multiple")
    public String createMultipleNotes(@RequestParam Long matiereId,
                                     @RequestParam List<Long> etudiantIds,
                                     @RequestParam List<Double> valeurs,
                                     Model model) {
        for (int i = 0; i < etudiantIds.size(); i++) {
            Long etudiantId = etudiantIds.get(i);
            Double valeur = valeurs.get(i);
            
            if (valeur != null) {
                noteService.saveNote(etudiantId, matiereId, valeur);
            }
        }
        
        return "redirect:/notes";
    }
    
    @GetMapping("/{id}/supprimer")
    public String deleteNote(@PathVariable Long id) {
        noteService.deleteNote(id);
        return "redirect:/notes";
    }
    @GetMapping("/saisie-multiple")
    public String showSaisieMultiple(Model model) {
        model.addAttribute("matieres", matiereService.getAllMatieres());
        model.addAttribute("etudiants", etudiantService.getAllEtudiants());
        model.addAttribute("pageTitle", "Saisie Multiple des Notes");
        return "notes/saisie-multiple"; // or whichever template you want
    }
}