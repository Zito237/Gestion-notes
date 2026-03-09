package com.example.gestion_notes.service;

import com.example.gestion_notes.dto.MoyenneEtudiantDTO;
import com.example.gestion_notes.dto.StatistiquesClasseDTO;
import com.example.gestion_notes.model.Etudiant;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class RapportService {
    
    @Autowired
    private EtudiantService etudiantService;
    
    public List<MoyenneEtudiantDTO> getEtudiantsParMerite() {
        return etudiantService.getAllEtudiants().stream()
            .map(e -> new MoyenneEtudiantDTO(
                e.getMatricule(),
                e.getNom(),
                e.getPrenom(),
                etudiantService.calculerMoyenneGenerale(e.getId())
            ))
            .sorted(Comparator.comparing(MoyenneEtudiantDTO::getMoyenne).reversed())
            .collect(Collectors.toList());
    }
    
    public StatistiquesClasseDTO getStatistiquesClasse() {
        List<MoyenneEtudiantDTO> etudiants = getEtudiantsParMerite();
        
        if (etudiants.isEmpty()) {
            return new StatistiquesClasseDTO();
        }
        
        double moyenneClasse = etudiants.stream()
            .mapToDouble(MoyenneEtudiantDTO::getMoyenne)
            .average()
            .orElse(0.0);
        
        long nombreAdmis = etudiants.stream()
            .filter(e -> e.getMoyenne() >= 10.0)
            .count();
        
        List<MoyenneEtudiantDTO> etudiantsAuDessusMoyenne = etudiants.stream()
            .filter(e -> e.getMoyenne() >= moyenneClasse)
            .collect(Collectors.toList());
        
        StatistiquesClasseDTO stats = new StatistiquesClasseDTO();
        stats.setMoyenneClasse(moyenneClasse);
        stats.setNombreEtudiants(etudiants.size());
        stats.setNombreAdmis((int) nombreAdmis);
        stats.setTauxReussite(etudiants.size() > 0 ? (nombreAdmis * 100.0 / etudiants.size()) : 0.0);
        stats.setPremier(etudiants.get(0));
        stats.setDernier(etudiants.get(etudiants.size() - 1));
        stats.setEtudiantsAuDessusMoyenne(etudiantsAuDessusMoyenne);
        
        return stats;
    }

    public List<MoyenneEtudiantDTO> getEtudiantsAdmis() {
        return etudiantService.getAllEtudiants().stream()
                .filter(e -> etudiantService.estAdmis(e.getId()))  // ✅ via service
                .map(e -> new MoyenneEtudiantDTO(
                        e.getMatricule(),
                        e.getNom(),
                        e.getPrenom(),
                        etudiantService.calculerMoyenneGenerale(e.getId())  // ✅ via service
                ))
                .sorted(Comparator.comparing(MoyenneEtudiantDTO::getMoyenne).reversed())
                .collect(Collectors.toList());
    }
}