package com.bench.recetas.controller;

import com.bench.recetas.dto.RecipeDTO;
import com.bench.recetas.model.Recipe;
import com.bench.recetas.service.RecipeService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/v1/recipes")
public class RecipeController {

    private final RecipeService service;

    public RecipeController(RecipeService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<Page<RecipeDTO>> getAllPageable(@PageableDefault(size = 10, sort= "name") Pageable pageable) {
        Page<RecipeDTO> recipes = service.findAll(pageable);
        return ResponseEntity.ok().body(recipes);
    }

    @PostMapping
    public ResponseEntity<RecipeDTO> create(@Valid @RequestBody RecipeDTO recipe) {
        RecipeDTO created = service.save(recipe);
        URI location = URI.create("/api/v1/recipes/" + created.getId());
        return ResponseEntity.created(location).body(created);
    }

    @PostMapping("/bulk")
    public ResponseEntity<List<RecipeDTO>> createMany(@RequestBody List<@Valid RecipeDTO> recipes) {
        List<RecipeDTO> created = service.saveAll(recipes);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/bulk")
    public ResponseEntity<Void> deleteMany(@RequestBody List<Long> ids) {
        service.deleteMany(ids);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<RecipeDTO> update(@PathVariable Long id, @Valid @RequestBody RecipeDTO recipe) {
        RecipeDTO updated = service.update(id, recipe);
        return ResponseEntity.ok(updated);
    }

}
