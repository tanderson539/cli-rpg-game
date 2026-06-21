package com.tanderson.items.components;

import com.tanderson.items.ItemComponent;
import com.tanderson.items.ItemFactory;
import com.tanderson.items.components.DTOs.IngredientDto;
import com.tanderson.systems.crafting.CraftingIngredient;

import java.util.ArrayList;
import java.util.List;

public class RecipeComponent implements ItemComponent {
    /**
     * The amount of the item the crafting action produces.
     */
    int produces;

    /**
     * The amount of time in game-ticks it takes to craft the item.
     */
    int crafting_time;

    /**
     * The amount of experience gained for crafting this item.
     */
    int experience_gained;

    /**
     * The skill level required to craft this item.
     */
    int required_skill_level;

    /**
     * An array of crafting ingredients required to craft this item.
     * As defined in CraftingIngredient, ingredients can require more than 1 of an item
     * and can be consumed or not.
     */
    List<CraftingIngredient> ingredients;

    public RecipeComponent(List<IngredientDto> ingredients, int produces, int crafting_time, int experience_gained, int required_level) {
        this.ingredients = this.parseCraftingIngredients(ingredients);
        this.produces = produces;
        this.crafting_time = crafting_time;
        this.experience_gained = experience_gained;
        this.required_skill_level = required_level;
    }

    private List<CraftingIngredient> parseCraftingIngredients(List<IngredientDto> ingredients) {
        List<CraftingIngredient> craftingIngredients = new ArrayList<>();

        for (IngredientDto ingredient : ingredients) {
            CraftingIngredient cIngredient = new CraftingIngredient(ItemFactory.createItem(ingredient.getItem_id()), ingredient.getAmount(), ingredient.isConsumed());
            craftingIngredients.add(cIngredient);
        }

        return craftingIngredients;
    }
}
