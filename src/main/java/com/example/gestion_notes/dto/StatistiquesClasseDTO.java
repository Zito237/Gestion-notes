package com.example.gestion_notes.dto;

import lombok.Data;
import java.util.List;

@Data
public class StatistiquesClasseDTO {
    private double moyenneClasse;
    private int nombreEtudiants;
    private int nombreAdmis;
    private double tauxReussite;
    private MoyenneEtudiantDTO premier;
    private MoyenneEtudiantDTO dernier;
    private List<MoyenneEtudiantDTO> etudiantsAuDessusMoyenne;
}