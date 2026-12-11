package com.app.controller;

import com.app.repository.AnimalRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class PublicCatalogController {

    private final AnimalRepository animalRepository;

    public PublicCatalogController(AnimalRepository animalRepository) {
        this.animalRepository = animalRepository;
    }

    @GetMapping("/catalog")
    public String catalog(Model model) {
        model.addAttribute("animals", animalRepository.findAll());
        return "catalog";
    }
}
