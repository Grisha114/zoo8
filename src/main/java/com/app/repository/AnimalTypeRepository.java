package com.app.repository;
import com.app.model.AnimalType;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface AnimalTypeRepository extends JpaRepository<AnimalType, Long> {
    List<AnimalType> findByAnimalTypeNameContainingIgnoreCase(String name);
}
