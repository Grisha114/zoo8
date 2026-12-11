package com.app.repository;
import com.app.model.Worker;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;
public interface WorkerRepository extends JpaRepository<Worker, Long> {
    List<Worker> findBySurnameWorkerContainingIgnoreCase(String name);
    Optional<Worker> findByLoginWorker(String login);
    boolean existsByLoginWorker(String login);
}
