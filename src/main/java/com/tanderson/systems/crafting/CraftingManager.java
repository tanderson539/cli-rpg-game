package com.tanderson.systems.crafting;

import com.tanderson.items.Item;
import com.tanderson.data.factories.ItemFactory;
import com.tanderson.items.containers.SlottedItemContainer;

public class CraftingManager {

    public CraftingResult canCraft(BasicRecipe recipe, SlottedItemContainer container){
        int slotsFreed = 0;

        for (CraftingIngredient ingredient : recipe.getRecipe()) {
            if (container.hasEnoughItem(ingredient.getItemId(), ingredient.getAmountRequired())) {
                slotsFreed += container.slotsFreedByRemoving(ingredient.getItemId(), ingredient.getAmountRequired());
            } else {
                return CraftingResult.MISSING_INGREDIENTS;
            }
        }

        if (container.getUnusedSlots() < recipe.slotsRequired()) {
            return slotsFreed >= recipe.slotsRequired() ? CraftingResult.SUCCESS : CraftingResult.CONTAINER_FULL;
        }

        return CraftingResult.SUCCESS;
    }

    public CraftingState craftItem(BasicRecipe recipe, SlottedItemContainer container){
        CraftingResult canCraft = this.canCraft(recipe, container);

        if (canCraft != CraftingResult.SUCCESS) {
            return new CraftingState(canCraft, null, 0);
        }

        for (CraftingIngredient ingredient : recipe.getRecipe()) {
            if (container.hasEnoughItem(ingredient.getItemId(), ingredient.getAmountRequired())) {
                if (ingredient.isConsumed()) {
                    container.removeItem(ingredient.getItemId(), ingredient.getAmountRequired());
                }
            } else {
                return  new CraftingState(CraftingResult.MISSING_INGREDIENTS, null, 0);
            }
        }

        Item itemCreated = ItemFactory.createItem(recipe.getItemId());

        container.addItem(itemCreated.getItemId(), recipe.getQuantityToProduce());

        return CraftingState.success(itemCreated, recipe.getQuantityToProduce());
    }
}
