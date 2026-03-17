package com.bench.recetas.unit.controller;

import com.bench.recetas.controller.RecipeController;
import com.bench.recetas.service.RecipeService;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

class RecipeControllerTest {

    @Test
    void shouldCallServiceWhenGettingRecipes() {

        RecipeService service = Mockito.mock(RecipeService.class);

        RecipeController controller = new RecipeController(service);

        controller.getAll(0,0);

        Mockito.verify(service).findAll(0,0);
    }
}