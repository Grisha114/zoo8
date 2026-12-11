package com.app.controller.api;

import com.app.model.Aviary;
import com.app.repository.AviaryRepository;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/aviaries")
@Tag(name = "Aviary", description = "CRUD операции с сущностью Aviary")
@SecurityRequirement(name = "JWT")
public class AviaryApiController {

    private final AviaryRepository repository;

    public AviaryApiController(AviaryRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<Aviary> getAll() {
        return repository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Aviary> getById(@PathVariable Long id) {
        return repository.findById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Aviary> create(@Valid @RequestBody Aviary item) {
        return ResponseEntity.ok(repository.save(item));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Aviary> update(@PathVariable Long id, @Valid @RequestBody Aviary item) {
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
