package com.example.demo.Controllers;

import com.example.demo.Entities.Chambre;
import com.example.demo.Services.ChambreService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/chambres")
@CrossOrigin(origins = "*")
@Tag(name = "Gestion Chambre", description = "CRUD complet pour la gestion des chambres")
public class ChambreController {

    @Autowired
    private ChambreService chambreService;

    @Operation(description = "Ajouter une chambre")
    @PostMapping("/add")
    public Chambre addChambre(@RequestBody Chambre chambre) {
        return chambreService.addChambre(chambre);
    }

    @Operation(description = "Modifier une chambre")
    @PutMapping("/update/{id}")
    public Chambre updateChambre(@PathVariable Long id, @RequestBody Chambre chambre) {
        return chambreService.updateChambre(id, chambre);
    }

    @Operation(description = "Supprimer une chambre")
    @DeleteMapping("/delete/{id}")
    public String deleteChambre(@PathVariable Long id) {
        chambreService.deleteChambre(id);
        return "Chambre supprimée avec succès ✅";
    }

    @Operation(description = "Afficher une chambre par ID")
    @GetMapping("/{id}")
    public Chambre getChambreById(@PathVariable Long id) {
        return chambreService.getChambreById(id);
    }

    @Operation(description = "Afficher toutes les chambres")
    @GetMapping("/all")
    public List<Chambre> getAllChambres() {
        return chambreService.getAllChambres();
    }
}
