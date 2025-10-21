package com.example.demo.Services;

import com.example.demo.Entities.Université;
import com.example.demo.repositories.UniversitéRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UniversitéServiceImpl implements UniversitéService {

    @Autowired
    private UniversitéRepository universitéRepository;

    @Override
    public Université addUniversité(Université université) {
        return universitéRepository.save(université);
    }

    @Override
    public Université updateUniversité(Long id, Université universitéDetails) {
        Université université = universitéRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Université non trouvée avec id : " + id));

        université.setNomUniversite(universitéDetails.getNomUniversite());
        université.setAdresse(universitéDetails.getAdresse());
        université.setFoyer(universitéDetails.getFoyer());

        return universitéRepository.save(université);
    }

    @Override
    public void deleteUniversité(Long id) {
        if (!universitéRepository.existsById(id)) {
            throw new RuntimeException("Université non trouvée avec id : " + id);
        }
        universitéRepository.deleteById(id);
    }

    @Override
    public Université getUniversitéById(Long id) {
        return universitéRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Université non trouvée avec id : " + id));
    }

    @Override
    public List<Université> getAllUniversités() {
        return universitéRepository.findAll();
    }
}
