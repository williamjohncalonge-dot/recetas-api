package com.bench.recetas.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class RecipeDTO {

    private Long id;

    @NotBlank(message = "Name is required")
    @Size(max = 100, message = "Name cannot exceed 100 characters")
    private String name;

    @NotBlank(message = "Ingredients are required")
    @Size(max = 1000, message = "Ingredients too long")
    private String ingredients;

    @NotBlank(message = "Steps are required")
    @Size(max = 2000, message = "Steps too long")
    private String steps;

    @NotBlank(message = "Difficulty is required")
    @Pattern(
            regexp = "easy|medium|hard",
            message = "Difficulty must be easy, medium or hard"
    )
    private String difficulty;

    public RecipeDTO() {}

    public RecipeDTO(Long id, String name, String ingredients, String steps, String difficulty) {
        this.id = id;
        this.name = name;
        this.ingredients = ingredients;
        this.steps = steps;
        this.difficulty = difficulty;
    }

}
