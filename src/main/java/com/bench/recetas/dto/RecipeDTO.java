package com.bench.recetas.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Data;

import java.util.Set;

@Data
public class RecipeDTO {

    private String id;

    @NotBlank(message = "Name is required")
    @Size(max = 100, message = "Name cannot exceed 100 characters")
    private String name;

    @NotEmpty(message = "Ingredients are required")
    @Size(min = 1, max = 10, message = "ingredients must be no more than 10")
    private Set<String> ingredients;

    @NotEmpty(message = "Steps are required")
    @Size(min = 1, max = 10, message = "steps must be no more than 10")
    private Set<String> steps;

    @NotBlank(message = "Difficulty is required")
    @Pattern(
            regexp = "easy|medium|hard",
            message = "Difficulty must be easy, medium or hard"
    )
    private String difficulty;

    public RecipeDTO() {}

    public RecipeDTO(String id, String name, Set<String> ingredients, Set<String> steps, String difficulty) {
        this.id = id;
        this.name = name;
        this.ingredients = ingredients;
        this.steps = steps;
        this.difficulty = difficulty;
    }

}
