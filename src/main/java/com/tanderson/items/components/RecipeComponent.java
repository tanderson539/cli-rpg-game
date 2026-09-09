package com.tanderson.items.components;

import com.tanderson.items.ItemComponent;
import com.tanderson.items.ItemFactory;
import com.tanderson.items.components.DTOs.IngredientDto;
import com.tanderson.items.components.DTOs.RecipeComponentDto;
import com.tanderson.systems.crafting.BasicRecipe;
import com.tanderson.systems.crafting.CraftingIngredient;

import java.util.ArrayList;
import java.util.List;

public class RecipeComponent implements ItemComponent {
    /**
     * The amount of the item the crafting action produces.
     */
    private final int produces;

    private final String producedItemId;

    /**
     * The amount of time in game-ticks it takes to craft the item.
     */
    private final int crafting_time;

    /**
     * The amount of experience gained for crafting this item.
     */
    private final int experience_gained;

    /**
     * The skill level required to craft this item.
     */
    private final int required_skill_level;

    /**
     * An array of crafting ingredients required to craft this item.
     * As defined in CraftingIngredient, ingredients can require more than 1 of an item
     * and can be consumed or not.
     */
    private final List<CraftingIngredient> ingredients;

    public RecipeComponent(RecipeComponentDto recipeComponentDto){
        this.ingredients = this.parseCraftingIngredients(recipeComponentDto.getIngredients());
        this.produces = recipeComponentDto.getProduces();
        this.crafting_time = recipeComponentDto.getCraftTimeSeconds();
        this.experience_gained = recipeComponentDto.getExperienceGained();
        this.required_skill_level = recipeComponentDto.getRequiredSkillLevel();
        this.producedItemId = recipeComponentDto.getItemId();
    }

    private List<CraftingIngredient> parseCraftingIngredients(List<IngredientDto> ingredients) {
        List<CraftingIngredient> craftingIngredients = new ArrayList<>();

        for (IngredientDto ingredient : ingredients) {
            CraftingIngredient cIngredient = new CraftingIngredient(ingredient.getItem_id(), ingredient.getAmount(), ingredient.isConsumed());
            craftingIngredients.add(cIngredient);
        }

        return craftingIngredients;
    }

    public List<CraftingIngredient> getCraftingIngredients() {
        return this.ingredients;
    }

    public BasicRecipe getRecipe() {
        return new BasicRecipe(this.producedItemId, this.produces, new ArrayList<>(this.ingredients));
    }
}
