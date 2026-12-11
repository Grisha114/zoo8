package com.app.controller;
import com.app.model.Habitat;
import com.app.repository.HabitatRepository;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/habitats")
public class HabitatController {
    private final HabitatRepository habitatRepository;
    public HabitatController(HabitatRepository r) { this.habitatRepository = r; }

    @GetMapping
    public String list(Model model) {
        model.addAttribute("habitats", habitatRepository.findAll());
        return "habitats/list";
    }

    @GetMapping("/new")
    public String newForm(Model model) {
        model.addAttribute("item", new Habitat());
        return "habitats/form";
    }

    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable Long id, Model model) {
        model.addAttribute("item", habitatRepository.findById(id).orElseThrow());
        return "habitats/form";
    }

    @PostMapping("/save")
    public String save(@Valid @ModelAttribute("item") Habitat item, BindingResult result) {
        if (result.hasErrors()) return "habitats/form";
        habitatRepository.save(item);
        return "redirect:/habitats";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        habitatRepository.deleteById(id);
        return "redirect:/habitats";
    }
}
