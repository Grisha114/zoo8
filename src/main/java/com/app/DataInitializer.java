package com.app;

import com.app.model.UserRole;
import com.app.model.Worker;
import com.app.repository.UserRoleRepository;
import com.app.repository.WorkerRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {

    private final UserRoleRepository userRoleRepository;
    private final WorkerRepository workerRepository;
    private final PasswordEncoder passwordEncoder;

    public DataInitializer(UserRoleRepository ur, WorkerRepository w, PasswordEncoder p) {
        this.userRoleRepository = ur;
        this.workerRepository = w;
        this.passwordEncoder = p;
    }

    @Override
    public void run(String... args) {
        UserRole adminRole = userRoleRepository.findAll().stream()
                .filter(r -> "ADMIN".equals(r.getUserRoleName()))
                .findFirst()
                .orElseGet(() -> {
                    UserRole r = new UserRole();
                    r.setUserRoleName("ADMIN");
                    return userRoleRepository.save(r);
                });

        userRoleRepository.findAll().stream()
                .filter(r -> "USER".equals(r.getUserRoleName()))
                .findFirst()
                .orElseGet(() -> {
                    UserRole r = new UserRole();
                    r.setUserRoleName("USER");
                    return userRoleRepository.save(r);
                });

        if (!workerRepository.existsByLoginWorker("admin")) {
            Worker admin = new Worker();
            admin.setSurnameWorker("Администратор");
            admin.setFirstNameWorker("Системы");
            admin.setLoginWorker("admin");
            admin.setPasswordWorker(passwordEncoder.encode("admin123"));
            admin.setUserRole(adminRole);
            workerRepository.save(admin);
            System.out.println("Создан администратор: логин admin / пароль admin123");
        }
    }
}
