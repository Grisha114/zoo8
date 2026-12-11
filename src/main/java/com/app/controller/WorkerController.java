package com.app.controller;
import com.app.model.Worker;
import com.app.repository.UserRoleRepository;
import com.app.repository.WorkerRepository;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/workers")
public class WorkerController {
    private final WorkerRepository workerRepository;
    private final UserRoleRepository userRoleRepository;

    public WorkerController(WorkerRepository w, UserRoleRepository r) {
        this.workerRepository = w; this.userRoleRepository = r;
    }

    @GetMapping
    public String list(Model model) {
        model.addAttribute("workers", workerRepository.findAll());
        return "workers/list";
    }

    @GetMapping("/new")
    public String newForm(Model model) {
        model.addAttribute("item", new Worker());
        model.addAttribute("roles", userRoleRepository.findAll());
        return "workers/form";
    }

    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable Long id, Model model) {
        model.addAttribute("item", workerRepository.findById(id).orElseThrow());
        model.addAttribute("roles", userRoleRepository.findAll());
        return "workers/form";
    }

    @PostMapping("/save")
    public String save(@Valid @ModelAttribute("item") Worker item, BindingResult result, Model model) {
        if (result.hasErrors()) {
            model.addAttribute("roles", userRoleRepository.findAll());
            return "workers/form";
        }
        workerRepository.save(item);
        return "redirect:/workers";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        workerRepository.deleteById(id);
        return "redirect:/workers";
    }
}
