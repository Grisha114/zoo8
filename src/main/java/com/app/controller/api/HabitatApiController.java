package com.app.controller.api;

import com.app.model.Habitat;
import com.app.repository.HabitatRepository;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/habitats")
@Tag(name = "Habitat", description = "CRUD операции с сущностью Habitat")
@SecurityRequirement(name = "JWT")
public class HabitatApiController {

    private final HabitatRepository repository;

    public HabitatApiController(HabitatRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<Habitat> getAll() {
        return repository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Habitat> getById(@PathVariable Long id) {
        return repository.findById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Habitat> create(@Valid @RequestBody Habitat item) {
        return ResponseEntity.ok(repository.save(item));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Habitat> update(@PathVariable Long id, @Valid @RequestBody Habitat item) {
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
