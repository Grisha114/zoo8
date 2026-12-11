package com.app.controller;
import com.app.model.Animal;
import com.app.repository.*;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/animals")
public class AnimalController {
    private final AnimalRepository animalRepository;
    private final AnimalTypeRepository animalTypeRepository;
    private final AnimalWelfareConditionRepository welfareRepository;
    private final WorkerRepository workerRepository;
    private final AviaryRepository aviaryRepository;
    private final HabitatRepository habitatRepository;

    public AnimalController(AnimalRepository a, AnimalTypeRepository t,
            AnimalWelfareConditionRepository w, WorkerRepository wr,
            AviaryRepository av, HabitatRepository h) {
        this.animalRepository = a; this.animalTypeRepository = t;
        this.welfareRepository = w; this.workerRepository = wr;
        this.aviaryRepository = av; this.habitatRepository = h;
    }

    private void addDropdowns(Model model) {
        model.addAttribute("types", animalTypeRepository.findAll());
        model.addAttribute("welfares", welfareRepository.findAll());
        model.addAttribute("workers", workerRepository.findAll());
        model.addAttribute("aviaries", aviaryRepository.findAll());
        model.addAttribute("habitats", habitatRepository.findAll());
    }

    @GetMapping
    public String list(Model model) {
        model.addAttribute("animals", animalRepository.findAll());
        return "animals/list";
    }

    @GetMapping("/new")
    public String newForm(Model model) {
        model.addAttribute("item", new Animal());
        addDropdowns(model);
        return "animals/form";
    }

    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable Long id, Model model) {
        model.addAttribute("item", animalRepository.findById(id).orElseThrow());
        addDropdowns(model);
        return "animals/form";
    }

    @PostMapping("/save")
    public String save(@Valid @ModelAttribute("item") Animal item, BindingResult result, Model model) {
        if (result.hasErrors()) { addDropdowns(model); return "animals/form"; }
        animalRepository.save(item);
        return "redirect:/animals";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        animalRepository.deleteById(id);
        return "redirect:/animals";
    }
}
