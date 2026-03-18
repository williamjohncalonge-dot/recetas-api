package com.bench.recetas.model;


import jakarta.validation.constraints.NotBlank;
import software.amazon.awssdk.enhanced.dynamodb.mapper.annotations.DynamoDbBean;
import software.amazon.awssdk.enhanced.dynamodb.mapper.annotations.DynamoDbPartitionKey;

import java.util.Set;
import jakarta.validation.constraints.NotEmpty;

@DynamoDbBean
public class Recipe {

    private String id;

    @NotBlank
    private String name;

    @NotEmpty
    private Set<String> ingredients;

    @NotEmpty
    private Set<String> steps;

    @NotBlank
    private String difficulty;

    public Recipe() {}

    @DynamoDbPartitionKey
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public Set<String> getIngredients() { return ingredients; }
    public void setIngredients(Set<String> ingredients) { this.ingredients = ingredients; }

    public Set<String> getSteps() { return steps; }
    public void setSteps(Set<String> steps) { this.steps = steps; }

    public String getDifficulty() { return difficulty; }
    public void setDifficulty(String difficulty) { this.difficulty = difficulty; }
}