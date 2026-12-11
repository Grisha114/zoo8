package com.app.controller;
import com.app.model.AnimalType;
import com.app.repository.AnimalTypeRepository;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/animaltypes")
public class AnimalTypeController {
    private final AnimalTypeRepository animalTypeRepository;
    public AnimalTypeController(AnimalTypeRepository r) { this.animalTypeRepository = r; }

    @GetMapping
    public String list(Model model) {
        model.addAttribute("types", animalTypeRepository.findAll());
        return "animaltypes/list";
    }

    @GetMapping("/new")
    public String newForm(Model model) {
        model.addAttribute("item", new AnimalType());
        return "animaltypes/form";
    }

    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable Long id, Model model) {
        model.addAttribute("item", animalTypeRepository.findById(id).orElseThrow());
        return "animaltypes/form";
    }

    @PostMapping("/save")
    public String save(@Valid @ModelAttribute("item") AnimalType item, BindingResult result) {
        if (result.hasErrors()) return "animaltypes/form";
        animalTypeRepository.save(item);
        return "redirect:/animaltypes";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        animalTypeRepository.deleteById(id);
        return "redirect:/animaltypes";
    }
}
