package com.app.repository;
import com.app.model.Animal;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface AnimalRepository extends JpaRepository<Animal, Long> {
    List<Animal> findByAnimalNameContainingIgnoreCase(String name);
}
