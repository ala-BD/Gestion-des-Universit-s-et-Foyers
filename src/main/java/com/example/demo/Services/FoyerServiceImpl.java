package com.example.demo.Services;

import com.example.demo.Entities.Foyer;
import com.example.demo.repositories.FoyerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class FoyerServiceImpl implements FoyerService {

    @Autowired
    private FoyerRepository foyerRepository;

    @Override
    public Foyer addFoyer(Foyer foyer) {
        return foyerRepository.save(foyer);
    }

    @Override
    public Foyer updateFoyer(Long id, Foyer foyerDetails) {
        Foyer foyer = foyerRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Foyer non trouvé avec id : " + id));

        foyer.setNomFoyer(foyerDetails.getNomFoyer());
        foyer.setCapaciteFoyer(foyerDetails.getCapaciteFoyer());
        foyer.setUniversite(foyerDetails.getUniversite());
        foyer.setBlocs(foyerDetails.getBlocs());

        return foyerRepository.save(foyer);
    }

    @Override
    public void deleteFoyer(Long id) {
        foyerRepository.deleteById(id);
    }

    @Override
    public Foyer getFoyerById(Long id) {
        return foyerRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Foyer non trouvé avec id : " + id));
    }

    @Override
    public List<Foyer> getAllFoyers() {
        return foyerRepository.findAll();
    }
}
