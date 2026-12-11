package com.app.security;

import com.app.model.Worker;
import com.app.repository.WorkerRepository;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.*;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class UserDetailsServiceImpl implements UserDetailsService {

    private final WorkerRepository workerRepository;

    public UserDetailsServiceImpl(WorkerRepository workerRepository) {
        this.workerRepository = workerRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String login) throws UsernameNotFoundException {
        Worker worker = workerRepository.findByLoginWorker(login)
                .orElseThrow(() -> new UsernameNotFoundException("Пользователь не найден: " + login));

        String roleName = worker.getUserRole() != null ? worker.getUserRole().getUserRoleName() : "USER";

        return new User(worker.getLoginWorker(), worker.getPasswordWorker(),
                List.of(new SimpleGrantedAuthority("ROLE_" + roleName)));
    }
}
