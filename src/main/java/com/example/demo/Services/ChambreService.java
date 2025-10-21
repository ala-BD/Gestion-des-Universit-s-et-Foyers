package com.example.demo.Services;

import com.example.demo.Entities.Chambre;
import java.util.List;

public interface ChambreService {
    Chambre addChambre(Chambre chambre);
    Chambre updateChambre(Long id, Chambre chambre);
    void deleteChambre(Long id);
    Chambre getChambreById(Long id);
    List<Chambre> getAllChambres();
}
