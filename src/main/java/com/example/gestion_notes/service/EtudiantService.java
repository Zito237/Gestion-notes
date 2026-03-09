package com.example.gestion_notes.service;

import com.example.gestion_notes.model.Etudiant;
import com.example.gestion_notes.model.Note;
import com.example.gestion_notes.repository.EtudiantRepository;
import com.example.gestion_notes.repository.NoteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.List;
import java.util.Optional;

@Service
public class EtudiantService {
    
    @Autowired
    private EtudiantRepository etudiantRepository;
    @Autowired
    private NoteRepository noteRepository;
    
    public List<Etudiant> getAllEtudiants() {
        return etudiantRepository.findAll();
    }
    
    public Optional<Etudiant> getEtudiantById(Long id) {
        return etudiantRepository.findById(id);
    }
    
    public Optional<Etudiant> getEtudiantByMatricule(String matricule) {
        return etudiantRepository.findByMatricule(matricule);
    }
    
    public Etudiant saveEtudiant(Etudiant etudiant) {
        return etudiantRepository.save(etudiant);
    }
    
    public void deleteEtudiant(Long id) {
        etudiantRepository.deleteById(id);
    }
    
    public boolean existsByMatricule(String matricule) {
        return etudiantRepository.existsByMatricule(matricule);
    }
    
    public List<Etudiant> saveAllEtudiants(List<Etudiant> etudiants) {
        return etudiantRepository.saveAll(etudiants);
    }

    public double calculerMoyenneGenerale(Long etudiantId) {
        List<Note> notes = noteRepository.findByEtudiantIdWithMatiere(etudiantId);

        if (notes.isEmpty()) return 0.0;

        double sommeNotesPonderees = notes.stream()
                .mapToDouble(n -> n.getValeur() * n.getMatiere().getCoef())
                .sum();

        double sommeCoefficients = notes.stream()
                .mapToDouble(n -> n.getMatiere().getCoef())
                .sum();

        return sommeCoefficients > 0 ? sommeNotesPonderees / sommeCoefficients : 0.0;
    }

    public boolean estAdmis(Long etudiantId) {
        return calculerMoyenneGenerale(etudiantId) >= 10.0;
    }

//    public Collection<Object> getAllEtudiantsgetAllEtudiantsfindAll() {
//    }
}