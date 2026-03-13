package com.bench.recetas.unit.service;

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

        // Arrange
        Pageable pageable = PageRequest.of(0,10);
        Page emptyPage = new PageImpl<>(List.of());

        when(repository.findAll(pageable)).thenReturn(emptyPage);

        // Act
        Page result = service.findAll(pageable);

        // Assert
        verify(repository).findAll(pageable);
    }
}