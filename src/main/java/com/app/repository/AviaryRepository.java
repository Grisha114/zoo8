package com.app.repository;
import com.app.model.Aviary;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface AviaryRepository extends JpaRepository<Aviary, Long> {
    List<Aviary> findByImprovementContainingIgnoreCase(String name);
}
