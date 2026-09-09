package com.tanderson.systems.crafting;

import com.tanderson.items.Item;

/**
 * Data Structure used in Crafting Recipes. Allows for ingredients in recipes to be consumed or not on crafting,
 * and allows modifiable items and amounts of that item required in crafting.
 */
public class CraftingIngredient {
    private String item_id;
    private int amountRequired;
    private boolean isConsumed;

    /**
     * Main Constructor
     * @param item_id The item id to associate with this CraftingIngredient
     * @param amountRequired The amount of the above item required in a recipe to craft an item.
     * @param isConsumed A boolean representing if the item and amount is consumed when crafting.
     */
    public CraftingIngredient(String item_id, int amountRequired, boolean isConsumed) {
        this.item_id = item_id;
        this.amountRequired = amountRequired;
        this.isConsumed = isConsumed;
    }

    /**
     * Modifies the amountRequired variable by a specific integer amount, negative or positive.
     * @param amountToAdjust A positive or negative integer representing how much to adjust the amountRequired variable by.
     */
    public void modifyAmountRequired(int amountToAdjust) {
        this.amountRequired += amountToAdjust;
    }

    /**
     * Returns the Item associated with this ingredient.
     * @return The Item associated with this ingredient.
     */
    public String getItemId() {
        return item_id;
    }

    /**
     * Sets the Item associated with this ingredient.
     * @param item_id The Item associated with this ingredient.
     */
    public void setItem(String item_id) {
        this.item_id = item_id;
    }

    /**
     * Returns the amount of this ingredient required in crafting
     * @return The amount of this ingredient required in crafting
     */
    public int getAmountRequired() {
        return amountRequired;
    }

    /**
     * Sets the amount of this ingredient required in crafting
     * @param amountRequired The amount of this ingredient required in crafting
     */
    public void setAmountRequired(int amountRequired) {
        this.amountRequired = amountRequired;
    }

    /**
     * Returns a boolean representing if the item and amount is consumed when crafting.
     * @return A boolean representing if the item and amount is consumed when crafting.
     */
    public boolean isConsumed() {
        return isConsumed;
    }

    /**
     * Sets the boolean representing if the item and amount is consumed when crafting.
     * @param consumed A boolean representing if the item and amount is consumed when crafting.
     */
    public void setConsumed(boolean consumed) {
        isConsumed = consumed;
    }
}
