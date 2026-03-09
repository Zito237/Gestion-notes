package com.example.gestion_notes.service;

import com.example.gestion_notes.model.Note;
import com.example.gestion_notes.model.Etudiant;
import com.example.gestion_notes.model.Matiere;
import com.example.gestion_notes.repository.NoteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.List;
import java.util.Optional;

@Service
public class NoteService {
    
    @Autowired
    private NoteRepository noteRepository;
    
    @Autowired
    private EtudiantService etudiantService;
    
    @Autowired
    private MatiereService matiereService;
    
    public List<Note> getAllNotes() {
        return noteRepository.findAll();
    }
    
    public Optional<Note> getNoteById(Long id) {
        return noteRepository.findById(id);
    }
    
    public List<Note> getNotesByEtudiant(Long etudiantId) {
        return etudiantService.getEtudiantById(etudiantId)
            .map(noteRepository::findByEtudiant)
            .orElse(List.of());
    }
    
    public List<Note> getNotesByMatiere(Long matiereId) {
        return matiereService.getMatiereById(matiereId)
            .map(noteRepository::findByMatiere)
            .orElse(List.of());
    }
    
    public Note saveNote(Note note) {
        return noteRepository.save(note);
    }

    public Note saveNote(Long etudiantId, Long matiereId, double valeur) {
        Optional<Etudiant> etudiant = etudiantService.getEtudiantById(etudiantId);
        Optional<Matiere> matiere = matiereService.getMatiereById(matiereId);

        if (etudiant.isPresent() && matiere.isPresent()) {
            // Check if a note already exists for this student/subject pair
            Optional<Note> existing = noteRepository
                    .findByEtudiantIdAndMatiereId(etudiantId, matiereId);

            Note note = existing.orElse(new Note());  // update if exists, create if not
            note.setEtudiant(etudiant.get());
            note.setMatiere(matiere.get());
            note.setValeur(valeur);
            return noteRepository.save(note);
        }
        return null;
    }
    
    public void deleteNote(Long id) {
        noteRepository.deleteById(id);
    }
    
    public boolean existsNoteForEtudiantAndMatiere(Long etudiantId, Long matiereId) {
        return noteRepository.existsByEtudiantIdAndMatiereId(etudiantId, matiereId);
    }

//    public Collection<Object> findAll() {
//    }
}