package com.tanderson.player;

import com.tanderson.items.ItemRecord;
import com.tanderson.items.ItemRemovalState;
import com.tanderson.items.containers.ItemContainerActionResult;
import com.tanderson.items.containers.SlottedItemContainer;

public class PlayerInventory extends SlottedItemContainer {

    private boolean isDirty;

    public PlayerInventory(int capacity) {
        super(capacity);
    }

    @Override
    public ItemContainerActionResult addItem(ItemRecord item) {
        this.isDirty = true;

        return super.addItem(item);
    }

    @Override
    public ItemContainerActionResult addItem(String item_id, int quantity) {
        this.isDirty = true;

        return super.addItem(item_id, quantity);
    }

    @Override
    public ItemRemovalState removeItem(int idx, int quantity) {
        this.isDirty = true;

        return super.removeItem(idx, quantity);
    }

    @Override
    public ItemRemovalState removeItem(int idx) {
        this.isDirty = true;

        return super.removeItem(idx);
    }

    @Override
    public ItemRemovalState removeItem(String item_id, int quantity) {
        this.isDirty = true;

        return super.removeItem(item_id, quantity);
    }

    @Override
    public int increaseCapacity (int amountToIncrease) {
        this.isDirty = true;

        return super.increaseCapacity(amountToIncrease);
    }

    public boolean isDirty() {
        return this.isDirty;
    }

    public void markClean() {
        this.isDirty = false;
    }
}
