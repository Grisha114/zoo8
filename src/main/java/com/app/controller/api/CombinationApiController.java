package com.app.controller.api;

import com.app.model.Combination;
import com.app.repository.CombinationRepository;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/combinations")
@Tag(name = "Combination", description = "CRUD операции с сущностью Combination")
@SecurityRequirement(name = "JWT")
public class CombinationApiController {

    private final CombinationRepository repository;

    public CombinationApiController(CombinationRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<Combination> getAll() {
        return repository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Combination> getById(@PathVariable Long id) {
        return repository.findById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Combination> create(@Valid @RequestBody Combination item) {
        return ResponseEntity.ok(repository.save(item));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Combination> update(@PathVariable Long id, @Valid @RequestBody Combination item) {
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
