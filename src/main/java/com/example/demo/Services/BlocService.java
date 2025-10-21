package com.example.demo.Services;

import com.example.demo.Entities.Bloc;
import java.util.List;

public interface BlocService {
    Bloc addBloc(Bloc bloc);
    Bloc updateBloc(Long id, Bloc bloc);
    void deleteBloc(Long id);
    Bloc getBlocById(Long id);
    List<Bloc> getAllBlocs();
}
