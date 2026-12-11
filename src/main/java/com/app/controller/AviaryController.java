package com.app.controller;
import com.app.model.Aviary;
import com.app.repository.AviaryRepository;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/aviaries")
public class AviaryController {
    private final AviaryRepository aviaryRepository;
    public AviaryController(AviaryRepository r) { this.aviaryRepository = r; }

    @GetMapping
    public String list(Model model) {
        model.addAttribute("aviaries", aviaryRepository.findAll());
        return "aviaries/list";
    }

    @GetMapping("/new")
    public String newForm(Model model) {
        model.addAttribute("item", new Aviary());
        return "aviaries/form";
    }

    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable Long id, Model model) {
        model.addAttribute("item", aviaryRepository.findById(id).orElseThrow());
        return "aviaries/form";
    }

    @PostMapping("/save")
    public String save(@Valid @ModelAttribute("item") Aviary item, BindingResult result) {
        if (result.hasErrors()) return "aviaries/form";
        aviaryRepository.save(item);
        return "redirect:/aviaries";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        aviaryRepository.deleteById(id);
        return "redirect:/aviaries";
    }
}
