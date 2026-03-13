package com.bench.recetas.service;

import com.bench.recetas.dto.RecipeDTO;
import com.bench.recetas.exception.ResourceNotFoundException;
import com.bench.recetas.mapper.RecipeMapper;
import com.bench.recetas.model.Recipe;
import com.bench.recetas.repository.RecipeRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class RecipeService {

    private static final Logger log = LoggerFactory.getLogger(RecipeService.class);

    private final RecipeRepository repository;

    public RecipeService(RecipeRepository repository) {
        this.repository = repository;
    }

    public Page<RecipeDTO> findAll(Pageable pageable) { return repository.findAll(pageable).map(RecipeMapper::toDTO); }

    public RecipeDTO save(RecipeDTO recipe) {
        log.info("Creating recipe: {}", recipe.getName());
        Recipe saved = repository.save(RecipeMapper.toEntity(recipe));
        log.debug("Saved recipe with ID {}", saved.getId());
        return RecipeMapper.toDTO(saved);
    }

    public List<RecipeDTO> saveAll(List<RecipeDTO> recipes) {
        log.info("Creating recipe list sized {}", recipes.size());
        List<Recipe> saved = repository.saveAll(recipes.stream().map(RecipeMapper::toEntity).toList());
        log.debug("Saved recipe list sized {}", recipes.size());
        return saved.stream().map(RecipeMapper::toDTO).toList();
    }

    public void delete(Long id) { repository.deleteById(id); }

    public void deleteMany(List<Long> ids) { repository.deleteAllById(ids); }

    public RecipeDTO update(Long id, RecipeDTO recipe) {
        log.info("Updating recipe with id {}", recipe.getId());
        Recipe existing = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Recipe not found"));

        existing.setName(recipe.getName());
        existing.setIngredients(recipe.getIngredients());
        existing.setSteps(recipe.getSteps());
        existing.setDifficulty(recipe.getDifficulty());

        Recipe updated = repository.save(existing);
        log.debug("Updated recipe with id {}", recipe.getId());
        return RecipeMapper.toDTO(updated);
    }

}
