package com.tanderson.data.factories;

import com.tanderson.data.dto.recipes.RecipeDto;
import com.tanderson.data.loaders.RecipeDataLoader;
import com.tanderson.log.ConsoleLogger;
import com.tanderson.systems.crafting.BasicRecipe;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class RecipeRegistry {
    private static final HashMap<String, BasicRecipe> recipeRegistry = new HashMap<>();
    private static final HashMap<String, List<BasicRecipe>> recipesByStation = new HashMap<>();

    public static void initRegistry() {
        recipeRegistry.clear();

        try {
            RecipeDataLoader loader = new RecipeDataLoader();
            List<RecipeDto> recipes = loader.loadRecipes("src/main/resources/data/recipes.json");

            ConsoleLogger.info("Found " + recipes.size() + " recipes to register.");

            for (RecipeDto dto : recipes) {
                ConsoleLogger.trace("Registering recipe for item ID: " + dto.getItemId());

                BasicRecipe recipe = new BasicRecipe(dto);

                RecipeRegistry.addItem(dto.getRecipeId(), recipe);

                if (recipesByStation.containsKey(dto.getCraftingStation())) {
                    ConsoleLogger.trace("Registering " + dto.getItemId() + " into existing crafting station group: " +dto.getCraftingStation());
                    recipesByStation.get(dto.getCraftingStation()).add(recipe);
                } else {
                    ConsoleLogger.trace("Registering " + dto.getItemId() + " into new crafting station group: " +dto.getCraftingStation());
                    List<BasicRecipe> list = new ArrayList<>();
                    list.add(recipe);
                    recipesByStation.put(dto.getCraftingStation(), list);
                }
            }
        } catch (IOException e) {
            ConsoleLogger.error(e.getMessage());
        }
    }

    public static void addItem(String recipeId, BasicRecipe recipe) {
        recipeRegistry.put(recipeId, recipe);
    }

    public static BasicRecipe createRecipe(String recipeId) {
        return recipeRegistry.get(recipeId);
    }

    public static boolean recipeExists(String recipeId) {
        return recipeRegistry.containsKey(recipeId);
    }

    public static boolean itemRecipeExists(String stationId, String itemId) {
        if (!recipesByStation.containsKey(stationId)) {
            return false;
        }

        for (BasicRecipe recipe : recipesByStation.get(stationId)) {
            if (recipe.getItemId().equals(itemId)) {
                return true;
            }
        }

        return false;
    }

    public static BasicRecipe getRecipeByItem(String stationId, String itemId) {
        if (!recipesByStation.containsKey(stationId)) {
            throw new IllegalArgumentException("Station ID does not exist.");
        }

        for (BasicRecipe recipe : recipesByStation.get(stationId)) {
            if (recipe.getItemId().equals(itemId)) {
                return recipe;
            }
        }

        throw new IllegalArgumentException("Item ID does not exist.");
    }

    public static String printRecipes(String stationId) {
        StringBuilder out = new StringBuilder("Craftable Items from " + stationId + ":\n");

        List<BasicRecipe> recipes = recipesByStation.get(stationId);

        for (int i = 0; i < recipes.size(); i++) {
            out.append(i+1).append(": ").append(recipes.get(i).toString()).append("\n");
        }

        return out.toString();
    }
}
