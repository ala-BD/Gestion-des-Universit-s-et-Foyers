package com.example.demo.Services;

import com.example.demo.Entities.Bloc;
import com.example.demo.repositories.BlocRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class BlocServiceImpl implements BlocService {

    @Autowired
    private BlocRepository blocRepository;

    @Override
    public Bloc addBloc(Bloc bloc) {
        return blocRepository.save(bloc);
    }

    @Override
    public Bloc updateBloc(Long id, Bloc blocDetails) {
        Bloc bloc = blocRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Bloc non trouvé avec id : " + id));

        bloc.setNomBloc(blocDetails.getNomBloc());
        bloc.setCapaciteBloc(blocDetails.getCapaciteBloc());
        bloc.setFoyer(blocDetails.getFoyer());
        bloc.setChambres(blocDetails.getChambres());

        return blocRepository.save(bloc);
    }

    @Override
    public void deleteBloc(Long id) {
        blocRepository.deleteById(id);
    }

    @Override
    public Bloc getBlocById(Long id) {
        return blocRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Bloc non trouvé avec id : " + id));
    }

    @Override
    public List<Bloc> getAllBlocs() {
        return blocRepository.findAll();
    }
}
