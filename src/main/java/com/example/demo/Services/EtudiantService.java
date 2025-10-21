package com.example.demo.Services;

import com.example.demo.Entities.Etudiant;
import java.util.List;

public interface EtudiantService {

    Etudiant addEtudiant(Etudiant etudiant);

    Etudiant updateEtudiant(Long id, Etudiant etudiantDetails);

    void deleteEtudiant(Long id);

    Etudiant getEtudiantById(Long id);

    List<Etudiant> getAllEtudiants();
}
