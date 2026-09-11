package com.tanderson.items.containers;

import com.tanderson.items.Item;
import com.tanderson.data.factories.ItemFactory;
import com.tanderson.items.ItemRecord;
import com.tanderson.items.ItemRemovalState;
import com.tanderson.items.components.StackableComponent;

import java.util.ArrayList;
import java.util.List;

/**
 * Defines an item container that has a specified number of slots that can be filled.
 * Each slots can only hold one item up to a maximum quantity defined by the Stackable component
 * attached to that specific item.
 *
 * Most commonly used for item storage and player/entity inventories.
 */
public abstract class SlottedItemContainer implements ItemContainer {
    private final List<ItemContainerSlot> slots;

    public SlottedItemContainer(int capacity) {
        this.slots = new ArrayList<>(capacity);

        for (int i = 0; i < capacity; i++) {
            slots.add(new ItemContainerSlot(i));
        }
    }

    /**
     * Checks if an Item Container contains a specific item.
     * @param itemId The String Item ID to search for.
     * @return A boolean representing if the container contains a specific item.
     */
    @Override
    public boolean hasItem(String itemId) {
        for  (ItemContainerSlot slot : slots) {
            if (slot.isItemNull()) {
                continue;
            }

            if (slot.getItemId().equals(itemId)) {
                return true;
            }
        }

        return false;
    }

    /**
     * Checks if an Item Container contains a certain quantity or more of a certain item.
     * @param itemId The String Item ID to search for.
     * @param quantity The Integer quantity of the item to check for.
     * @return A boolean representing if the container contains enough of a specific item. True for yes, false for no.
     */
    @Override
    public boolean hasEnoughItem(String itemId, int quantity) {
        int quantityToCheck = quantity;

        for (ItemContainerSlot slot : slots) {
            if (quantityToCheck <= 0) {
                return true;
            }

            if (slot.isItemNull()) {
                continue;
            }

            if (slot.getItemId().equals(itemId)) {
                quantityToCheck -= slot.getItemQuantity();
            }
        }

        return quantityToCheck <= 0;
    }

    /**
     * Used by external systems, such as the Crafting system, to tell how many
     * slots would be freed by removing an item and quantity from a container.
     * Typically used to tell if an item can be crafted regardless of if the
     * container is full already.
     * @param itemId The String Item ID to check.
     * @param quantity The Integer quantity of the item above to check for.
     * @return An Integer number of slots that would be freed by removing this item and this quantity.
     */
    public int slotsFreedByRemoving(String itemId, int quantity) {
        int slotsFreed = 0;
        int quantityLeftToCheck = quantity;

        for (ItemContainerSlot slot : slots) {
            if (slot.isItemNull()) {
                continue;
            }

            if (slot.getItemId().equals(itemId)) {
                if (slot.getItemQuantity() <= quantityLeftToCheck) {
                    slotsFreed++;
                    quantityLeftToCheck -= slot.getItemQuantity();
                } else {
                    break;
                }
            }
        }

        return slotsFreed;
    }

    /**
     * Returns the Integer total quantity of a specific item in an item container.
     * @param itemId The String Item ID to search for.
     * @return Integer value for the quantity of an item in a container.
     */
    @Override
    public int getQuantityOfItem(String itemId) {
        int  quantity = 0;
        for  (ItemContainerSlot slot : slots) {
            if (slot.isItemNull()) {
                continue;
            }

            if (slot.getItemId().equals(itemId)) {
                quantity +=  slot.getItemQuantity();
            }
        }

        return quantity;
    }

    /**
     * Retrieves and returns the contents of an item container in the form of item records.
     * Useful for systems to check possession of multiple items, trades, drops.
     * @return The raw contents of an item container in ItemRecord form without indices.
     */
    @Override
    public List<ItemRecord> getContents() {
        List<ItemRecord> items = new ArrayList<>();

        for   (ItemContainerSlot slot : slots) {
            if (slot.isItemNull()) {
                continue;
            }

            items.add(slot.getItemRecord());
        }

        return items;
    }

    /**
     * Adds an item record to the container. Accepts stackable and unstackable items.
     * @param item The ItemRecord to add.
     * @return The result enum representing if the action completed or not and why.
     */
    @Override
    public ItemContainerActionResult addItem(ItemRecord item) {
        if (item.isItemNull()) return ItemContainerActionResult.ITEM_NOT_FOUND;

        boolean isStackable = item.getItem().isStackable();

        if (isStackable) {
            return this.addStackableItem(item);
        } else {
            return this.addUnstackableItem(item);
        }
    }

    /**
     * Adds an item to the container based on an item_id string and an integer quantity.
     * @param item_id The String Item ID to add
     * @param quantity The Integer quantity of the item above to add.
     * @return The result enum representing if the action completed or not and why.
     */
    public ItemContainerActionResult addItem(String item_id, int quantity) {
        Item item = ItemFactory.createItem(item_id);

        return this.addItem(new ItemRecord(item, quantity));
    }

    /**
     * Helper method to add stackable items to the container.
     * @param item an ItemRecord to add to the container.
     * @return The result enum representing if the action completed or not and why.
     */
    private ItemContainerActionResult addStackableItem (ItemRecord item) {
        if (!ItemFactory.isStackable(item.getItemId())) throw new IllegalArgumentException("Item: " + item.getItemName() +  " is not stackable when it should be.");

        if (item.getQuantity() <= 0) return ItemContainerActionResult.INVALID_AMOUNT;

        int quantityToAdd = item.getQuantity();

        int itemMaxStack = item.getItem().getComponent(StackableComponent.class).get().getMaxStack();

        // fill existing stacks
        for (ItemContainerSlot slot : slots) {
            if (quantityToAdd <= 0) break;
            if (!slot.isItemNull() && slot.getItemId().equals(item.getItemId())) {
                int space = itemMaxStack - slot.getItemQuantity();
                int toAdd = Math.min(space, quantityToAdd);
                slot.getItemRecord().addAmount(toAdd);
                quantityToAdd -= toAdd;
            }
        }

        // fill empty slots
        for (ItemContainerSlot slot : slots) {
            if (quantityToAdd <= 0) break;
            if (slot.isItemNull()) {
                int toAdd = Math.min(itemMaxStack, quantityToAdd);
                slot.setItem(new ItemRecord(item.getItem(), toAdd));
                quantityToAdd -= toAdd;
            }
        }

        return quantityToAdd > 0 ? ItemContainerActionResult.CONTAINER_FULL : ItemContainerActionResult.SUCCESS;
    }

    /**
     * Helper method to add unstackable items to the container.
     * @param item an ItemRecord to add to the container.
     * @return The result enum representing if the action completed or not and why.
     */
    private ItemContainerActionResult addUnstackableItem (ItemRecord item) {
        if (ItemFactory.isStackable(item.getItemId())) throw new IllegalArgumentException("Item: " + item.getItemName() +  " is stackable when it shouldn't be.");

        if (item.getQuantity() <= 0) return ItemContainerActionResult.INVALID_AMOUNT;

        int idxToAdd = this.getNextIndexWithoutItem();

        if (idxToAdd == -1) return ItemContainerActionResult.CONTAINER_FULL;

        this.slots.get(idxToAdd).setItem(new ItemRecord(item.getItem(), 1));

        return ItemContainerActionResult.SUCCESS;
    }

    /**
     * Removes a quantity of an item in a container based on its index.
     * @param idx An Integer index to remove.
     * @param quantity The quantity of the item to remove. Cannot exceed the amount in the slot.
     * @return An ItemRemovalState object based on the item and quantity removed.
     */
    public ItemRemovalState removeItem(int idx, int quantity) {
        if (quantity <= 0) return ItemRemovalState.failure(ItemContainerActionResult.INVALID_AMOUNT);
        if (slots.get(idx).isItemNull()) return ItemRemovalState.failure(ItemContainerActionResult.ITEM_NOT_FOUND);

        ItemContainerSlot slot = slots.get(idx);
        Item itemRemoved = slot.getItemRecord().getItem();

        if (!this.hasEnoughItem(itemRemoved.getItemId(), quantity)) return ItemRemovalState.failure(ItemContainerActionResult.INSUFFICIENT_QUANTITY);
        if (!itemRemoved.isStackable() && quantity > 1) return ItemRemovalState.failure(ItemContainerActionResult.INVALID_AMOUNT);

        if (quantity == slot.getItemQuantity()) {
            slot.setItem(null);
        } else {
            slot.setItem(new ItemRecord(itemRemoved, slot.getItemQuantity() - quantity));
        }

        return ItemRemovalState.success(itemRemoved, quantity);
    }

    /**
     * Removes an item based on an index in this container.
     * @param idx The Integer index of this container to remove and return.
     * @return An ItemRemovalState object based on the item removed.
     */
    public ItemRemovalState removeItem(int idx) {
        if (slots.get(idx).isItemNull()) return ItemRemovalState.failure(ItemContainerActionResult.ITEM_NOT_FOUND);

        ItemRecord itemRemoved = slots.get(idx).getItemRecord();

        slots.get(idx).setItem(null);

        return ItemRemovalState.success(itemRemoved.getItem(), itemRemoved.getQuantity());
    }

    /**
     * A more general removeItem function that, instead of inputting an index and quantity, utilizes an Item object to remove.
     * @param item_id Specifies which Item type to attempt to remove from the player inventory.
     * @param quantity Specifies the quantity of the above Item to attempt to remove from the player inventory.
     */
    @Override
    public ItemRemovalState removeItem(String item_id, int quantity) {
        if (quantity <= 0) return ItemRemovalState.failure(ItemContainerActionResult.INVALID_AMOUNT);
        if (!this.hasEnoughItem(item_id, quantity)) return ItemRemovalState.failure(ItemContainerActionResult.INSUFFICIENT_QUANTITY);

        if (ItemFactory.isStackable(item_id)) {
            return this.removeStackableItem(item_id, quantity);
        } else {
            return this.removeUnstackableItem(item_id, quantity);
        }
    }

    /**
     * Attempts to remove an integer quantity of an unstackable item from the player's inventory.
     * @param item_id The item to attempt to remove.
     * @param quantity The quantity of that item to attempt to remove.
     */
    private ItemRemovalState removeStackableItem(String item_id, int quantity) {
        int quantityToRemove = quantity;
        Item itemRemoved = null;

        for (ItemContainerSlot slot : slots) {
            if (quantityToRemove <= 0) break;
            if (slot.isItemNull()) continue;
            if (!slot.getItemId().equals(item_id)) continue;

            if (itemRemoved == null) itemRemoved = slot.getItem();

            int slotQuantity = slot.getItemQuantity();

            if (slotQuantity <= quantityToRemove) {
                quantityToRemove -= slotQuantity;
                slot.setItem(null);
            } else {
                slot.setItem(new ItemRecord(slot.getItem(), slotQuantity - quantityToRemove));
                quantityToRemove = 0;
            }
        }

        return quantityToRemove <= 0
                ? ItemRemovalState.success(itemRemoved, quantity)
                : ItemRemovalState.failure(ItemContainerActionResult.INSUFFICIENT_QUANTITY);
    }

    /**
     * Attempts to remove an integer quantity of a stackable item from the player's inventory.
     * @param item_id The item to attempt to remove.
     * @param quantity The quantity of that item to attempt to remove.
     */
    private ItemRemovalState removeUnstackableItem(String item_id, int quantity) {
        int quantityToRemove = quantity;
        Item itemRemoved = null;

        for (ItemContainerSlot slot : slots) {
            if (quantityToRemove <= 0) break;
            if (slot.isItemNull()) continue;
            if (!slot.getItemId().equals(item_id)) continue;

            if (itemRemoved == null) itemRemoved = slot.getItem();

            slot.setItem(null);
            quantityToRemove--;
        }

        return quantityToRemove <= 0
                ? ItemRemovalState.success(itemRemoved, quantity)
                : ItemRemovalState.failure(ItemContainerActionResult.INSUFFICIENT_QUANTITY);
    }

    /**
     * Checks if a container can accept a certain item into it's internal storage.
     * Defaults to true for the abstract class. Child classes can freely modify as needed.
     * @param record The item record to check.
     * @return A boolean representing if the container can accept an item.
     */
    @Override
    public boolean canAccept(ItemRecord record) {
        return true;
    }

    /**
     * Checks if a container can remove a certain item into it's internal storage.
     * @param itemId The String ID of the item to check.
     * @param quantity The Integer quantity of the above item to check.
     * @return a Boolean representing if the container has enough of a specific item and can remove it.
     */
    @Override
    public boolean canRemove(String itemId, int quantity) {
        return this.hasEnoughItem(itemId, quantity);
    }

    /**
     * Returns the capacity of this Slotted Item Container.
     * @return The Integer capacity of the Item Container.
     */
    @Override
    public int getCapacity() {
        return this.slots.size();
    }

    /**
     * Returns the total number of slots in this container that contain an item.
     * @return The Integer number of slots in this container that contain an item.
     */
    @Override
    public int getUsedSlots() {
        int  total = 0;

        for (ItemContainerSlot slot : slots) {
            if (!slot.isItemNull()) {
                total++;
            }
        }

        return total;
    }

    /**
     * Returns the total number of slots in this container that doesn't contain an item.
     * @return The Integer number of slots in this container that doesn't contain an item.
     */
    public int getUnusedSlots() {
        return this.getCapacity() - this.getUsedSlots();
    }

    /**
     * Returns a boolean representing if the container is full or not.
     * Full meaning every slot contains some sort of item, not necessarily that the items in
     * the container are ALSO at max quantity.
     * @return A Boolean representing if the container is full or not.
     */
    @Override
    public boolean isFull() {
        return this.getUsedSlots() == this.getCapacity();
    }

    /**
     * Checks if an Item Container contains no items.
     * TODO: Add properties to the container 'isEmpty' and 'isFull'? Passes logic to the add and remove methods rather than their own methods.
     * Will really only be needed if isEmpty and isFull are called a lot more often.
     * @return a boolean representing if the container contains no items.
     */
    @Override
    public boolean isEmpty() {
        return this.getUsedSlots() == 0;
    }

    /**
     * Returns the index of the next Item Container slot that does not contain an item by checking sequentially, starting from index 0.
     * TODO: If isFull and isEmpty properties are added, add an isFull check to the top of the method.
     * @return the index of the first slot with a null item.
     */
    private int getNextIndexWithoutItem(){
        for (ItemContainerSlot slot : slots) {
            if (slot.isItemNull()) {
                return slot.getIndex();
            }
        }

        return -1;
    }

    /**
     * Returns an ItemRecord of whatever is in the player inventory at a specific index (even null).
     * @param idx Integer index to return the ItemRecord with.
     * @return An ItemRecord from the player inventory at a specific index.
     */
    public ItemRecord getItem(int idx) {
        return slots.get(idx).getItemRecord();
    }

    /**
     * Performs a print of every item in a player's inventory that is not null.
     * Utilizes the overwritten toString() function of each inventory slot object.
     */
    public String printContainerContents(){
        StringBuilder sb = new StringBuilder();

        sb.append(this.getUsedSlots()).append("/").append(this.getCapacity()).append(" used slots.\n");

        for (ItemContainerSlot slot: slots) {
            String itemString = slot.toString();
            if (!itemString.isEmpty()) {
                sb.append(itemString).append("\n");
            }
        }

        return sb.toString();
    }

    /**
     * Increases the size of the container by a specified amount.
     * @param amountToIncrease An Integer amount of slots to increase this container by.
     * @return The Integer new size of the container.
     */
    public int increaseCapacity (int amountToIncrease) {
        int currentSize = this.getCapacity();

        for (int i = 0; i < amountToIncrease; i++) {
            this.slots.add(new ItemContainerSlot(i + currentSize));
        }

        return this.getCapacity();
    }
}
