package com.example.gestion_notes.repository;

import com.example.gestion_notes.model.Note;
import com.example.gestion_notes.model.Etudiant;
import com.example.gestion_notes.model.Matiere;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface NoteRepository extends JpaRepository<Note, Long> {
    List<Note> findByEtudiant(Etudiant etudiant);
    List<Note> findByMatiere(Matiere matiere);
    Optional<Note> findByEtudiantAndMatiere(Etudiant etudiant, Matiere matiere);
    boolean existsByEtudiantIdAndMatiereId(Long etudiantId, Long matiereId);
    Optional<Note> findByEtudiantIdAndMatiereId(Long etudiantId, Long matiereId);

    List<Note> findByEtudiantId(Long id);

    @Query("SELECT n FROM Note n JOIN FETCH n.matiere WHERE n.etudiant.id = :etudiantId")
    List<Note> findByEtudiantIdWithMatiere(@Param("etudiantId") Long etudiantId);

}