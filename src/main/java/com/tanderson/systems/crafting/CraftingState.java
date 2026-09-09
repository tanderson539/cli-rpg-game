package com.tanderson.systems.crafting;

import com.tanderson.items.Item;

public class CraftingState {
    private CraftingResult result;
    private Item item;
    private int quantity;

    public CraftingState(CraftingResult result, Item item, int quantity) {
        this.result = result;
        this.item = item;
        this.quantity = quantity;
    }

    public static CraftingState success(Item item,  int quantity) {
        return new CraftingState(CraftingResult.SUCCESS,item,quantity);
    }

    public static CraftingState failure(CraftingResult result) {
        return new CraftingState(result,null,0);
    }

    public CraftingResult getResult() {
        return result;
    }

    public void setResult(CraftingResult result) {
        this.result = result;
    }

    public Item getItem() {
        return item;
    }

    public void setItem(Item item) {
        this.item = item;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }
}
