package com.app.controller;
import com.app.model.Position;
import com.app.repository.PositionRepository;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/positions")
public class PositionController {
    private final PositionRepository positionRepository;
    public PositionController(PositionRepository r) { this.positionRepository = r; }

    @GetMapping
    public String list(Model model) {
        model.addAttribute("positions", positionRepository.findAll());
        return "positions/list";
    }

    @GetMapping("/new")
    public String newForm(Model model) {
        model.addAttribute("item", new Position());
        return "positions/form";
    }

    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable Long id, Model model) {
        model.addAttribute("item", positionRepository.findById(id).orElseThrow());
        return "positions/form";
    }

    @PostMapping("/save")
    public String save(@Valid @ModelAttribute("item") Position item, BindingResult result) {
        if (result.hasErrors()) return "positions/form";
        positionRepository.save(item);
        return "redirect:/positions";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        positionRepository.deleteById(id);
        return "redirect:/positions";
    }
}
