package com.tanderson.items.containers;

import com.tanderson.items.ItemRecord;
import com.tanderson.items.ItemRemovalState;

import java.util.List;

public interface ItemContainer {

    boolean hasItem(String itemId);
    boolean hasEnoughItem(String itemId, int quantity);

    int getQuantityOfItem(String itemId);
    List<ItemRecord> getContents();

    ItemContainerActionResult addItem(ItemRecord item);
    ItemRemovalState removeItem(String item_id, int quantity);

    boolean canAccept(ItemRecord record);
    boolean canRemove(String itemId, int quantity);

    int getCapacity();
    int getUsedSlots();

    default boolean isFull() { return getUsedSlots() >= getCapacity(); }
    default boolean isEmpty() { return getUsedSlots() == 0; }
}
