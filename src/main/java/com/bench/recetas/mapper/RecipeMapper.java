package com.bench.recetas.mapper;

import com.bench.recetas.dto.RecipeDTO;
import com.bench.recetas.model.Recipe;

public class RecipeMapper {

    public static RecipeDTO toDTO(Recipe recipe) {
        return new RecipeDTO(
                recipe.getId(),
                recipe.getName(),
                recipe.getIngredients(),
                recipe.getSteps(),
                recipe.getDifficulty()
        );
    }

    public static Recipe toEntity(RecipeDTO dto) {

        Recipe recipe = new Recipe();

        recipe.setId(dto.getId());
        recipe.setName(dto.getName());
        recipe.setIngredients(dto.getIngredients());
        recipe.setSteps(dto.getSteps());
        recipe.setDifficulty(dto.getDifficulty());

        return recipe;
    }
}
