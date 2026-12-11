package com.app.controller.api;

import com.app.model.AnimalWelfareCondition;
import com.app.repository.AnimalWelfareConditionRepository;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/welfares")
@Tag(name = "AnimalWelfareCondition", description = "CRUD операции с сущностью AnimalWelfareCondition")
@SecurityRequirement(name = "JWT")
public class AnimalWelfareConditionApiController {

    private final AnimalWelfareConditionRepository repository;

    public AnimalWelfareConditionApiController(AnimalWelfareConditionRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<AnimalWelfareCondition> getAll() {
        return repository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<AnimalWelfareCondition> getById(@PathVariable Long id) {
        return repository.findById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<AnimalWelfareCondition> create(@Valid @RequestBody AnimalWelfareCondition item) {
        return ResponseEntity.ok(repository.save(item));
    }

    @PutMapping("/{id}")
    public ResponseEntity<AnimalWelfareCondition> update(@PathVariable Long id, @Valid @RequestBody AnimalWelfareCondition item) {
        if (!repository.existsById(id)) return ResponseEntity.notFound().build();
        item.setId(id);
        return ResponseEntity.ok(repository.save(item));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        if (!repository.existsById(id)) return ResponseEntity.notFound().build();
        repository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
