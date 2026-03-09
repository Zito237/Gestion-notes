package com.example.gestion_notes.controller;

import com.example.gestion_notes.service.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
@RequiredArgsConstructor
public class HomeController {

    private final EtudiantService etudiantService;
    private final MatiereService matiereService;
    private final NoteService noteService;

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("nbEtudiants", etudiantService.getAllEtudiants().size());
        model.addAttribute("nbMatieres", matiereService.getAllMatieres().size());
        model.addAttribute("nbNotes", noteService.getAllNotes().size());
        return "index";
    }
}
