package com.example.demo.Services;

import com.example.demo.DTO.ProjetDetailDTO;
import com.example.demo.Entities.ProjetDetail;
import com.example.demo.repositories.ProjetDetailRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.format.DateTimeFormatter;

@Service
@RequiredArgsConstructor
public class ServiceDTO {

    private final ProjetDetailRepository projetDetailRepository;

    // 🔹 Ajout d’un projet
    public ProjetDetail addProjet(ProjetDetail projetDetail) {
        return projetDetailRepository.save(projetDetail);
    }

    // 🔹 Récupération d’un projet sous forme de DTO
    public ProjetDetailDTO getDetailsProjet(Long id) {
        ProjetDetail detail = projetDetailRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Projet non trouvé avec id = " + id));

        return convertToDto(detail);
    }

    // 🔹 Conversion Entité → DTO
    private ProjetDetailDTO convertToDto(ProjetDetail detail) {
        ProjetDetailDTO dto = new ProjetDetailDTO();
        dto.setDescription(detail.getDescription());
        dto.setTechnolgie(detail.getTechnolgie());

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        dto.setDateDebut(detail.getDateDebut().format(formatter));

        return dto;
    }
}
