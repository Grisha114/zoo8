package com.app.controller;
import com.app.model.AnimalWelfareCondition;
import com.app.repository.AnimalWelfareConditionRepository;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/welfares")
public class WelfareController {
    private final AnimalWelfareConditionRepository welfareRepository;
    public WelfareController(AnimalWelfareConditionRepository r) { this.welfareRepository = r; }

    @GetMapping
    public String list(Model model) {
        model.addAttribute("welfares", welfareRepository.findAll());
        return "welfares/list";
    }

    @GetMapping("/new")
    public String newForm(Model model) {
        model.addAttribute("item", new AnimalWelfareCondition());
        return "welfares/form";
    }

    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable Long id, Model model) {
        model.addAttribute("item", welfareRepository.findById(id).orElseThrow());
        return "welfares/form";
    }

    @PostMapping("/save")
    public String save(@Valid @ModelAttribute("item") AnimalWelfareCondition item, BindingResult result) {
        if (result.hasErrors()) return "welfares/form";
        welfareRepository.save(item);
        return "redirect:/welfares";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        welfareRepository.deleteById(id);
        return "redirect:/welfares";
    }
}
