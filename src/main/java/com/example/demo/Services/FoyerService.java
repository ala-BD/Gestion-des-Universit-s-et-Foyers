package com.example.demo.Services;

import com.example.demo.Entities.Foyer;
import java.util.List;

public interface FoyerService {

    Foyer addFoyer(Foyer foyer);
    Foyer updateFoyer(Long id, Foyer foyerDetails);
    void deleteFoyer(Long id);
    Foyer getFoyerById(Long id);
    List<Foyer> getAllFoyers();
}
