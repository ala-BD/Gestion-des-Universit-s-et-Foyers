package com.example.demo.Services;

import com.example.demo.DTO.ProjetDetailDTO;
import com.example.demo.Entities.ProjetDetail;
import com.example.demo.Mappers.ProjetDetailMapper;
import com.example.demo.repositories.ProjetDetailRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ServiceDTO {

    private final ProjetDetailRepository projetDetailRepository;
    private final ProjetDetailMapper projetDetailMapper; // injection automatique par Spring

    // Ajouter un projet
    public ProjetDetail addProjet(ProjetDetail projetDetail) {
        return projetDetailRepository.save(projetDetail);
    }

    // Récupérer un projet sous forme DTO
    public ProjetDetailDTO getDetailsProjet(Long id) {
        ProjetDetail detail = projetDetailRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Projet non trouvé avec id = " + id));

        return projetDetailMapper.toDTO(detail); // conversion automatique
    }
}
