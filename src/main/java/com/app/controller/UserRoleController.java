package com.app.controller;
import com.app.model.UserRole;
import com.app.repository.UserRoleRepository;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/roles")
public class UserRoleController {
    private final UserRoleRepository userRoleRepository;
    public UserRoleController(UserRoleRepository r) { this.userRoleRepository = r; }

    @GetMapping
    public String list(Model model) {
        model.addAttribute("roles", userRoleRepository.findAll());
        return "roles/list";
    }

    @GetMapping("/new")
    public String newForm(Model model) {
        model.addAttribute("item", new UserRole());
        return "roles/form";
    }

    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable Long id, Model model) {
        model.addAttribute("item", userRoleRepository.findById(id).orElseThrow());
        return "roles/form";
    }

    @PostMapping("/save")
    public String save(@Valid @ModelAttribute("item") UserRole item, BindingResult result) {
        if (result.hasErrors()) return "roles/form";
        userRoleRepository.save(item);
        return "redirect:/roles";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        userRoleRepository.deleteById(id);
        return "redirect:/roles";
    }
}
