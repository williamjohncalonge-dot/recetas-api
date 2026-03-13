package com.bench.recetas.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@Entity
public class Recipe {

    @Id
    @GeneratedValue
    private Long id;

    private String name;

    private String ingredients;

    private String steps;

    private String difficulty;
}