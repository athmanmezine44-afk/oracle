package com.GestionNote.exam.Repository.Oracle;

import com.GestionNote.exam.Entity.Oracle.Etudiant;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface EtudiantRepository extends JpaRepository<Etudiant,Long> {
    @Query("SELECT e FROM Etudiant e ORDER BY e.nom, e.prenom")
    List<Etudiant> findAllEtudiants();
}
