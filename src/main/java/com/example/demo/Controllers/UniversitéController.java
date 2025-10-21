package com.example.demo.Controllers;

import com.example.demo.Entities.Université;
import com.example.demo.Services.UniversitéService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/universites")
@CrossOrigin(origins = "*")
public class UniversitéController {

    @Autowired
    private UniversitéService universitéService;

    @PostMapping("/add")
    public Université addUniversité(@RequestBody Université université) {
        return universitéService.addUniversité(université);
    }

    @PutMapping("/update/{id}")
    public Université updateUniversité(@PathVariable Long id, @RequestBody Université université) {
        return universitéService.updateUniversité(id, université);
    }

    @DeleteMapping("/delete/{id}")
    public String deleteUniversité(@PathVariable Long id) {
        universitéService.deleteUniversité(id);
        return "Université supprimée avec succès ✅";
    }

    @GetMapping("/{id}")
    public Université getUniversitéById(@PathVariable Long id) {
        return universitéService.getUniversitéById(id);
    }

    @GetMapping("/all")
    public List<Université> getAllUniversités() {
        return universitéService.getAllUniversités();
    }
}
