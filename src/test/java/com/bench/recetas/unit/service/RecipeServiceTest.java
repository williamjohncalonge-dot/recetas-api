package com.bench.recetas.unit.service;

import com.bench.recetas.dto.RecipeDTO;
import com.bench.recetas.model.PaginatedResponse;
import com.bench.recetas.repository.RecipeRepository;
import com.bench.recetas.service.RecipeService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import static org.mockito.Mockito.*;

class RecipeServiceTest {

    private RecipeRepository repository;
    private RecipeService service;

    @BeforeEach
    void setUp() {
        repository = Mockito.mock(RecipeRepository.class);
        service = new RecipeService(repository);
    }

    @Test
    void shouldReturnRecipesPage() {

        when(repository.findAll(0,0)).thenReturn(null);

        // Act
        PaginatedResponse<RecipeDTO> result = service.findAll(0,0);

        // Assert
        verify(repository).findAll(0,0);
    }
}