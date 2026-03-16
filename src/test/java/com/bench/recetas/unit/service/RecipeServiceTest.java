package com.bench.recetas.unit.service;

import com.bench.recetas.dto.RecipeDTO;
import com.bench.recetas.repository.RecipeRepository;
import com.bench.recetas.service.RecipeService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;

import java.util.List;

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

        when(repository.findAll()).thenReturn(null);

        // Act
        List<RecipeDTO> result = service.findAll();

        // Assert
        verify(repository).findAll();
    }
}