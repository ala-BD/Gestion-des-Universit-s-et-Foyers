package com.example.demo.Services;

import com.example.demo.Entities.Chambre;
import com.example.demo.repositories.ChambreRepositpry;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ChambreServiceImpl implements ChambreService {

    @Autowired
    private ChambreRepositpry chambreRepository;

    @Override
    public Chambre addChambre(Chambre chambre) {
        return chambreRepository.save(chambre);
    }

    @Override
    public Chambre updateChambre(Long id, Chambre chambreDetails) {
        Chambre chambre = chambreRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Chambre non trouvée avec id : " + id));

        chambre.setNumeroChambre(chambreDetails.getNumeroChambre());
        chambre.setTypeC(chambreDetails.getTypeC());
        chambre.setBloc(chambreDetails.getBloc());
        chambre.setReservations(chambreDetails.getReservations());

        return chambreRepository.save(chambre);
    }

    @Override
    public void deleteChambre(Long id) {
        if (!chambreRepository.existsById(id)) {
            throw new RuntimeException("Aucune chambre trouvée avec id : " + id);
        }
        chambreRepository.deleteById(id);
    }

    @Override
    public Chambre getChambreById(Long id) {
        return chambreRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Chambre non trouvée avec id : " + id));
    }

    @Override
    public List<Chambre> getAllChambres() {
        return chambreRepository.findAll();
    }
}
