package com.example.gestion_notes.service;

import com.example.gestion_notes.model.Matiere;
import com.example.gestion_notes.repository.MatiereRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.List;
import java.util.Optional;

@Service
public class MatiereService {
    
    @Autowired
    private MatiereRepository matiereRepository;
    
    public List<Matiere> getAllMatieres() {
        return matiereRepository.findAll();
    }
    
    public Optional<Matiere> getMatiereById(Long id) {
        return matiereRepository.findById(id);
    }
    
    public Optional<Matiere> getMatiereByCode(String code) {
        return matiereRepository.findByCode(code);
    }
    
    public Matiere saveMatiere(Matiere matiere) {
        return matiereRepository.save(matiere);
    }
    
    public void deleteMatiere(Long id) {
        matiereRepository.deleteById(id);
    }
    
    public boolean existsByCode(String code) {
        return matiereRepository.existsByCode(code);
    }

//    public Collection<Object> findAll() {
//    }
}