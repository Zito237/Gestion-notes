package com.example.gestion_notes.dto;

import lombok.Data;

@Data
public class MoyenneEtudiantDTO {
    private String matricule;
    private String nom;
    private String prenom;
    private double moyenne;
    
    public MoyenneEtudiantDTO(String matricule, String nom, String prenom, double moyenne) {
        this.matricule = matricule;
        this.nom = nom;
        this.prenom = prenom;
        this.moyenne = moyenne;
    }
}