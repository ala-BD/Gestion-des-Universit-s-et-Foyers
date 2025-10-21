package com.example.demo.Controllers;

import com.example.demo.Entities.Bloc;
import com.example.demo.Services.BlocService;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/blocs")
@CrossOrigin(origins = "*")
public class BlocController {
    public BlocController(BlocService blocService) {
        this.blocService = blocService;
    }

    @Autowired
    private BlocService blocService;
    @Operation(description ="Ajouter un bloc")
    @PostMapping("/add")
    public Bloc addBloc(@RequestBody Bloc bloc) {
        return blocService.addBloc(bloc);
    }


    @Operation(description ="Modifier un bloc")
    @PutMapping("/update/{id}")
    public Bloc updateBloc(@PathVariable Long id, @RequestBody Bloc bloc) {
        return blocService.updateBloc(id, bloc);
    }


    @Operation(description ="Supprimer un bloc")
    @DeleteMapping("/delete/{id}")
    public String deleteBloc(@PathVariable Long id) {
        blocService.deleteBloc(id);
        return "Bloc supprimé avec succès ✅";
    }

    @Operation(description ="Afficher un bloc unique")
    @GetMapping("/{id}")
    public Bloc getBlocById(@PathVariable Long id) {
        return blocService.getBlocById(id);
    }


    @Operation(description ="Afficher tous les blocs")
    @GetMapping("/all")
    public List<Bloc> getAllBlocs() {
        return blocService.getAllBlocs();
    }
}
