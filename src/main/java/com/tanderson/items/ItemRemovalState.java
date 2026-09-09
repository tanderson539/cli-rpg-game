package com.tanderson.items;

import com.tanderson.items.containers.ItemContainerActionResult;

public class ItemRemovalState {
    private final ItemContainerActionResult result;
    private final Item itemRemoved;
    private final int quantityRemoved;

    public ItemRemovalState(ItemContainerActionResult result, ItemRecord itemRemoved) {
        this.result = result;
        this.itemRemoved = itemRemoved.getItem();
        this.quantityRemoved = itemRemoved.getQuantity();
    }

    public ItemRemovalState(ItemContainerActionResult result, Item itemRemoved, int quantityRemoved) {
        this.result = result;
        this.itemRemoved = itemRemoved;
        this.quantityRemoved = quantityRemoved;
    }

    public static ItemRemovalState success(Item item, int quantity) {
        return new ItemRemovalState(ItemContainerActionResult.SUCCESS, item, quantity);
    }

    public static ItemRemovalState failure(ItemContainerActionResult status) {
        return new ItemRemovalState(status, null, 0);
    }

    public boolean isSuccess() {
        return result == ItemContainerActionResult.SUCCESS;
    }

    public ItemContainerActionResult getResult() {
        return result;
    }

    public Item getItemRemoved() {
        return itemRemoved;
    }

    public int getQuantityRemoved() {
        return quantityRemoved;
    }
}
