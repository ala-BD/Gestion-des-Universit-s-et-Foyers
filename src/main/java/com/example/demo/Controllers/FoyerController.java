package com.example.demo.Controllers;

import com.example.demo.Entities.Foyer;
import com.example.demo.Services.FoyerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/foyers")
@CrossOrigin(origins = "*") // autorise les appels depuis Postman ou un front
public class FoyerController {

    @Autowired
    private FoyerService foyerService;

    @PostMapping("/add")
    public Foyer addFoyer(@RequestBody Foyer foyer) {
        return foyerService.addFoyer(foyer);
    }

    @PutMapping("/update/{id}")
    public Foyer updateFoyer(@PathVariable Long id, @RequestBody Foyer foyer) {
        return foyerService.updateFoyer(id, foyer);
    }

    @DeleteMapping("/delete/{id}")
    public String deleteFoyer(@PathVariable Long id) {
        foyerService.deleteFoyer(id);
        return "Foyer supprimé avec succès ✅";
    }

    @GetMapping("/{id}")
    public Foyer getFoyerById(@PathVariable Long id) {
        return foyerService.getFoyerById(id);
    }

    @GetMapping("/all")
    public List<Foyer> getAllFoyers() {
        return foyerService.getAllFoyers();
    }
}
