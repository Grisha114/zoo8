package com.app.controller.api;

import com.app.model.AnimalType;
import com.app.repository.AnimalTypeRepository;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/animaltypes")
@Tag(name = "AnimalType", description = "CRUD операции с сущностью AnimalType")
@SecurityRequirement(name = "JWT")
public class AnimalTypeApiController {

    private final AnimalTypeRepository repository;

    public AnimalTypeApiController(AnimalTypeRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<AnimalType> getAll() {
        return repository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<AnimalType> getById(@PathVariable Long id) {
        return repository.findById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<AnimalType> create(@Valid @RequestBody AnimalType item) {
        return ResponseEntity.ok(repository.save(item));
    }

    @PutMapping("/{id}")
    public ResponseEntity<AnimalType> update(@PathVariable Long id, @Valid @RequestBody AnimalType item) {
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
