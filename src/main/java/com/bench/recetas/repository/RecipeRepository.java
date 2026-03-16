package com.bench.recetas.repository;

import com.bench.recetas.model.Recipe;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Repository;
import software.amazon.awssdk.enhanced.dynamodb.DynamoDbEnhancedClient;
import software.amazon.awssdk.enhanced.dynamodb.DynamoDbTable;
import software.amazon.awssdk.enhanced.dynamodb.Key;
import software.amazon.awssdk.enhanced.dynamodb.TableSchema;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public class RecipeRepository {

    private final DynamoDbTable<Recipe> table;

    public RecipeRepository(
            DynamoDbEnhancedClient enhancedClient,
            @Value("${dynamodb.table.name}") String tableName) {

        this.table = enhancedClient.table(
                tableName,
                TableSchema.fromBean(Recipe.class)
        );
    }

    public Optional<Recipe> findById(String id) {

        Recipe recipe = table.getItem(Key.builder()
                .partitionValue(id)
                .build());

        return Optional.ofNullable(recipe);
    }

    public Recipe save(Recipe recipe) {
        if (recipe.getId() == null) {
            recipe.setId(UUID.randomUUID().toString());
        }
        table.putItem(recipe);
        return recipe;
    }

    public List<Recipe> saveAll(List<Recipe> recipes) {

        List<Recipe> savedRecipes = new ArrayList<>();

        for (Recipe recipe : recipes) {
            if (recipe.getId() == null) {
                recipe.setId(UUID.randomUUID().toString());
            }
            table.putItem(recipe);
            savedRecipes.add(recipe);
        }

        return savedRecipes;
    }

    public void deleteById(String id) {

        table.deleteItem(Key.builder()
                .partitionValue(id)
                .build());
    }

    public void deleteAllById(List<String> ids) {

        ids.forEach(this::deleteById);
    }

    public List<Recipe> findAll() {

        List<Recipe> result = new ArrayList<>();

        table.scan().items().forEach(result::add);

        return result;
    }

//    public List<Recipe> findAll(int limit) {
//
//        List<Recipe> result = new ArrayList<>();
//
//        table.scan(r -> r.limit(limit))
//                .items()
//                .forEach(result::add);
//
//        return result;
//    }
}
