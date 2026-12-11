package com.app.controller;

import com.app.model.UserRole;
import com.app.model.Worker;
import com.app.repository.UserRoleRepository;
import com.app.repository.WorkerRepository;
import jakarta.validation.Valid;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
public class AuthPageController {

    private final WorkerRepository workerRepository;
    private final UserRoleRepository userRoleRepository;
    private final PasswordEncoder passwordEncoder;

    public AuthPageController(WorkerRepository w, UserRoleRepository r, PasswordEncoder p) {
        this.workerRepository = w;
        this.userRoleRepository = r;
        this.passwordEncoder = p;
    }

    @GetMapping("/login")
    public String loginPage() {
        return "login";
    }

    @GetMapping("/register")
    public String registerForm(Model model) {
        model.addAttribute("item", new Worker());
        return "register";
    }

    @PostMapping("/register")
    public String register(@Valid @ModelAttribute("item") Worker item, BindingResult result, Model model) {
        if (result.hasErrors()) return "register";

        if (workerRepository.existsByLoginWorker(item.getLoginWorker())) {
            model.addAttribute("error", "Такой логин уже занят");
            return "register";
        }

        UserRole userRole = userRoleRepository.findAll().stream()
                .filter(r -> "USER".equals(r.getUserRoleName()))
                .findFirst()
                .orElseGet(() -> {
                    UserRole newRole = new UserRole();
                    newRole.setUserRoleName("USER");
                    return userRoleRepository.save(newRole);
                });

        item.setPasswordWorker(passwordEncoder.encode(item.getPasswordWorker()));
        item.setUserRole(userRole);
        workerRepository.save(item);

        return "redirect:/login";
    }
}
