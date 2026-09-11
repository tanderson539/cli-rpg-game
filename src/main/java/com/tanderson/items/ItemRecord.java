package com.tanderson.items;

import com.tanderson.data.factories.ItemFactory;
import com.tanderson.items.components.StackableComponent;
import com.tanderson.util.EnumTypes;

public class ItemRecord {
    private Item item;
    private int quantity;

    public ItemRecord(Item item, int quantity) {
        this.item = item;
        this.quantity = 0;

        if (quantity < 0) throw new IllegalArgumentException("Item quantity must be positive.");

        if (item == null) {
            if (quantity != 0) throw new IllegalArgumentException("Null Item quantity cannot be anything OTHER than 0.");
        } else {
            if (quantity == 0)throw new IllegalArgumentException("Item amount must be greater than 0");

            boolean isStackable = item.isStackable();

            if (isStackable) {
                int maxStackSize = item.getComponent(StackableComponent.class).get().getMaxStack();

                if (quantity > maxStackSize) {
                    throw new IllegalArgumentException("Item amount cannot be greater than " + maxStackSize + ".");
                }
            } else {
                if (quantity > 1) throw new IllegalArgumentException("Quantity of an unstackable item cannot be anything OTHER than 1.");
            }
        }

        this.quantity = quantity;
    }

    public ItemRecord(Item item) {
        if (item != null) {
            this.item = item;
            this.quantity = 1;
        } else {
            this.item = null;
            this.quantity = 0;
        }
    }

    public ItemRecord() {
        this.item = null;
        this.quantity = 0;
    }

    public ItemRecord(String item_id) {
        this.item = ItemFactory.createItem(item_id);
        this.quantity = 1;
    }

    public Item getItem() {
        return item;
    }

    public String getItemId() {
        return item.getItemId();
    }

    public String getItemName() {
        return item.getName();
    }

    public void addAmount(int amount) {
        this.quantity += amount;
    }

    public EnumTypes.ItemRemovalState removeAmount(int amountToRemove) {
        if(this.quantity - amountToRemove > 0) {
            this.quantity -= amountToRemove;
            return EnumTypes.ItemRemovalState.SUCCESS;
        }else if (this.quantity - amountToRemove == 0){
            this.quantity -= amountToRemove;
            this.item = null;
            return EnumTypes.ItemRemovalState.EQUALS_ZERO;
        } else{

            return EnumTypes.ItemRemovalState.FAILURE;
        }
    }

    public boolean isItemNull(){
        return this.item == null;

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
