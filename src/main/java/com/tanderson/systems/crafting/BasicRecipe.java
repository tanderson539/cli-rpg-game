package com.tanderson.systems.crafting;

import com.tanderson.items.Item;
import com.tanderson.items.ItemFactory;
import com.tanderson.items.components.DTOs.RecipeComponentDto;

import java.util.ArrayList;

/**
 * An object representing a crafting recipe comprising solely of items to create an output.
 */
public class BasicRecipe implements CraftingRecipe {
    private ArrayList<CraftingIngredient> ingredients;
    private String item_id;
    private int quantityToProduce;
    private String recipeId;

    public BasicRecipe(String item_id, int quantityToProduce, ArrayList<CraftingIngredient> ingredients) {
        this.ingredients = ingredients;
        this.quantityToProduce = quantityToProduce;
        this.item_id = item_id;
    }

    public BasicRecipe(RecipeComponentDto recipe) {
        this.item_id = recipe.getItemId();
        this.quantityToProduce = recipe.getProduces();
        this.ingredients = new ArrayList<>();
        recipe.getIngredients().forEach(ing -> {
            CraftingIngredient ingredient = new CraftingIngredient(ing.getItem_id(), ing.getAmount(), ing.isConsumed());

            this.ingredients.add(ingredient);
        });
    }

    public BasicRecipe(String item_id, int quantityToProduce){
        this.ingredients = new ArrayList<>();
        this.quantityToProduce = quantityToProduce;
        this.item_id = item_id;
    }

    /**
     * Adds ingredients to a recipe array list.
     * @param item_id The item
     * @param quantity
     */
    public void addIngredient(String item_id, int quantity){
        this.ingredients.add(new CraftingIngredient(item_id, quantity, true));
    }

    public void addIngredient(String item_id, int amount, boolean isConsumed){
        this.ingredients.add(new CraftingIngredient(item_id, amount, isConsumed));
    }

    public void addIngredient(CraftingIngredient ingredient){
        this.ingredients.add(ingredient);
    }

    public void removeIngredient(String itemId) {
        this.ingredients.removeIf(ingredient -> ingredient.getItemId().equals(itemId));
    }

    public void removeIngredient(CraftingIngredient ingredient) {
        this.removeIngredient(ingredient.getItemId());
    }

    public int slotsRequired() {
        if (!ItemFactory.isStackable(this.item_id)) return this.quantityToProduce;

        Item itemToCraft = ItemFactory.createItem(this.item_id);
        int maxStackSize = itemToCraft.getMaxStackSize();
        return (int) Math.ceil((double) this.quantityToProduce / maxStackSize);
    }

    public ArrayList<CraftingIngredient> getRecipe() {
        return ingredients;
    }

    public void setRecipe(ArrayList<CraftingIngredient> ingredients) {
        this.ingredients = ingredients;
    }

    public int getQuantityToProduce() {
        return quantityToProduce;
    }

    public void setQuantityToProduce(int quantityToProduce) {
        this.quantityToProduce = quantityToProduce;
    }

    public String getItemId() {
        return item_id;
    }

    public void setItemId(String itemId) {
        this.item_id = itemId;
    }

    @Override
    public String toString() {
        String itemName = ItemFactory.getItemDto(this.item_id).getItem_name();
        StringBuilder out = new StringBuilder(itemName + ": ");

        String ingredientName = "";

        for(CraftingIngredient ingredient : this.ingredients){
            ingredientName = ItemFactory.getItemDto(ingredient.getItemId()).getItem_name();
            out.append(ingredient.getAmountRequired()).append("x ").append(ingredientName).append(" ");
        }
        return out.toString();
    }

}
