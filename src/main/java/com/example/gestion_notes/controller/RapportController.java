package com.example.gestion_notes.controller;

import com.example.gestion_notes.dto.MoyenneEtudiantDTO;
import com.example.gestion_notes.dto.StatistiquesClasseDTO;
import com.example.gestion_notes.service.RapportService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import java.util.List;

@Controller
@RequestMapping("/rapports")
public class RapportController {
    
    @Autowired
    private RapportService rapportService;
    
    @GetMapping("/merite")
    public String afficherParMerite(Model model) {
        List<MoyenneEtudiantDTO> etudiants = rapportService.getEtudiantsParMerite();
        model.addAttribute("etudiants", etudiants);
        model.addAttribute("pageTitle", "Résultats par Ordre de Mérite");
        return "rapports/merite";
    }
    
    @GetMapping("/premier-dernier")
    public String afficherPremierDernier(Model model) {
        StatistiquesClasseDTO stats = rapportService.getStatistiquesClasse();
        model.addAttribute("stats", stats);
        model.addAttribute("pageTitle", "Premier et Dernier de la Classe");
        return "rapports/premier-dernier";
    }
    
    @GetMapping("/admis")
    public String afficherAdmis(Model model) {
        List<MoyenneEtudiantDTO> admis = rapportService.getEtudiantsAdmis();
        model.addAttribute("admis", admis);
        model.addAttribute("pageTitle", "Étudiants Admis");
        return "rapports/admis";
    }
    
    @GetMapping("/moyenne-classe")
    public String afficherMoyenneClasse(Model model) {
        StatistiquesClasseDTO stats = rapportService.getStatistiquesClasse();
        model.addAttribute("stats", stats);
        model.addAttribute("pageTitle", "Moyenne de la Classe");
        return "rapports/moyenne-classe";
    }
    
    @GetMapping("/au-dessus-moyenne")
    public String afficherAuDessusMoyenne(Model model) {
        StatistiquesClasseDTO stats = rapportService.getStatistiquesClasse();
        model.addAttribute("stats", stats);
        model.addAttribute("pageTitle", "Étudiants au-dessus de la Moyenne");
        return "rapports/au-dessus-moyenne";
    }
    
    @GetMapping("/statistiques")
    public String afficherStatistiques(Model model) {
        StatistiquesClasseDTO stats = rapportService.getStatistiquesClasse();
        model.addAttribute("stats", stats);
        model.addAttribute("pageTitle", "Statistiques Complètes");
        return "rapports/statistiques";
    }
}