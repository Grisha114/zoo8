package com.app.repository;
import com.app.model.AnimalWelfareCondition;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface AnimalWelfareConditionRepository extends JpaRepository<AnimalWelfareCondition, Long> {
    List<AnimalWelfareCondition> findByQualityConditionContainingIgnoreCase(String name);
}
