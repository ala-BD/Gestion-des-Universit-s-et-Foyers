package com.example.demo.Services;

import com.example.demo.Entities.Université;
import java.util.List;

public interface UniversitéService {
    Université addUniversité(Université université);
    Université updateUniversité(Long id, Université université);
    void deleteUniversité(Long id);
    Université getUniversitéById(Long id);
    List<Université> getAllUniversités();
}
