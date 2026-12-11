package com.app.controller;
import com.app.model.Combination;
import com.app.repository.CombinationRepository;
import com.app.repository.PositionRepository;
import com.app.repository.WorkerRepository;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

// Контроллер сущности "Совместительство" — демонстрирует связь один-к-одному
// между Worker и Combination: у одного сотрудника может быть максимум одна запись.
@Controller
@RequestMapping("/combinations")
public class CombinationController {
    private final CombinationRepository combinationRepository;
    private final WorkerRepository workerRepository;
    private final PositionRepository positionRepository;

    public CombinationController(CombinationRepository c, WorkerRepository w, PositionRepository p) {
        this.combinationRepository = c; this.workerRepository = w; this.positionRepository = p;
    }

    @GetMapping
    public String list(Model model) {
        model.addAttribute("combinations", combinationRepository.findAll());
        return "combinations/list";
    }

    @GetMapping("/new")
    public String newForm(Model model) {
        model.addAttribute("item", new Combination());
        model.addAttribute("workers", workerRepository.findAll());
        model.addAttribute("positions", positionRepository.findAll());
        return "combinations/form";
    }

    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable Long id, Model model) {
        model.addAttribute("item", combinationRepository.findById(id).orElseThrow());
        model.addAttribute("workers", workerRepository.findAll());
        model.addAttribute("positions", positionRepository.findAll());
        return "combinations/form";
    }

    @PostMapping("/save")
    public String save(@Valid @ModelAttribute("item") Combination item, BindingResult result, Model model) {
        if (result.hasErrors()) {
            model.addAttribute("workers", workerRepository.findAll());
            model.addAttribute("positions", positionRepository.findAll());
            return "combinations/form";
        }
        combinationRepository.save(item);
        return "redirect:/combinations";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        combinationRepository.deleteById(id);
        return "redirect:/combinations";
    }
}
