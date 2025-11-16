package com.example.demo.Controllers;

import com.example.demo.DTO.ProjetDetailDTO;
import com.example.demo.Entities.ProjetDetail;
import com.example.demo.Services.ServiceDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/projets")
public class ProjetDetailController {

    private final ServiceDTO serviceDTO;

    // ✅ Endpoint pour ajouter un projet
    @PostMapping("/add")
    public ProjetDetail createProjet(@RequestBody ProjetDetail projetDetail) {
        return serviceDTO.addProjet(projetDetail);
    }

    // ✅ Endpoint pour afficher le DTO du projet
    @GetMapping("/{id}/details")
    public ProjetDetailDTO getDetailsProjet(@PathVariable Long id) {
        return serviceDTO.getDetailsProjet(id);
    }
}
