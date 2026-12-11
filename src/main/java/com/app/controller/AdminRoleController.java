package com.app.controller;

import com.app.model.Worker;
import com.app.repository.UserRoleRepository;
import com.app.repository.WorkerRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/admin")
public class AdminRoleController {

    private final WorkerRepository workerRepository;
    private final UserRoleRepository userRoleRepository;

    public AdminRoleController(WorkerRepository w, UserRoleRepository r) {
        this.workerRepository = w;
        this.userRoleRepository = r;
    }

    @GetMapping("/workers-roles")
    public String page(Model model) {
        model.addAttribute("workers", workerRepository.findAll());
        model.addAttribute("roles", userRoleRepository.findAll());
        return "admin/workers-roles";
    }

    @PostMapping("/workers-roles/{id}")
    public String changeRole(@PathVariable Long id, @RequestParam Long roleId) {
        Worker worker = workerRepository.findById(id).orElseThrow();
        worker.setUserRole(userRoleRepository.findById(roleId).orElseThrow());
        workerRepository.save(worker);
        return "redirect:/admin/workers-roles";
    }
}
