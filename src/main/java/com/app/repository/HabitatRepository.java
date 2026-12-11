package com.app.repository;
import com.app.model.Habitat;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface HabitatRepository extends JpaRepository<Habitat, Long> {
    List<Habitat> findByHabitatNameContainingIgnoreCase(String name);
}
