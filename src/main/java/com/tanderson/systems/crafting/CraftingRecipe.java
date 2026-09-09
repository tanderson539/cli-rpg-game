package com.tanderson.systems.crafting;

import com.tanderson.items.Item;

import java.util.ArrayList;

public interface CraftingRecipe {
    ArrayList<CraftingIngredient> getRecipe();
    void setRecipe(ArrayList<CraftingIngredient> ingredients);

    void addIngredient(String item_id, int amount);
    void addIngredient(String item_id, int amount, boolean isConsumed);
    void addIngredient(CraftingIngredient ingredient);

    void removeIngredient(String item_id);
    void removeIngredient(CraftingIngredient ingredient);
}
