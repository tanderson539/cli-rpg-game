package com.tanderson.items.containers;

import com.tanderson.items.Item;
import com.tanderson.items.ItemRecord;

/**
 * This object holds an ItemRecord, or an object containing an Item object and an integer quantity, and an integer index.
 * SlottedItemContainers depend on this object to fill all of their slots. This was implemented instead of an ItemRecord
 * to allow slots to contain null, thus allowing empty slots.
 */
public class ItemContainerSlot {
    private int index;
    private ItemRecord item;

    public ItemContainerSlot(int index, ItemRecord item) {
        this.index = index;
        this.item = item;
    }

    public ItemContainerSlot(int index) {
        this.index = index;
        this.item = null;
    }

    /**
     * For use when you need to know if an Item in an ItemContainerSlot is null.
     * @return A boolean representing if the ItemRecord of an ItemContainerSlot is null.
     */
    public boolean isItemNull(){
        return this.item == null;
    }

    /**
     * Returns the index of a particular ItemContainerSlot.
     * @return The index of a particular ItemContainerSlot.
     */
    public int getIndex() {
        return index;
    }

    /**
     * Resets the index of a particular ItemContainerSlot.
     * @param index Resets the index of a particular ItemContainerSlot.
     */
    public void setIndex(int index) {
        this.index = index;
    }

    /**
     *
     * @return
     */
    public ItemRecord getItemRecord() {
        return item;
    }

    /**
     *
     * @param item
     */
    public void setItem(ItemRecord item) {
        this.item = item;
    }

    /**
     * Returns the Item object associated with a particular ItemContainerSlot.
     * @return The Item object associated with a particular ItemContainerSlot.
     */
    public Item getItem() {
        if (this.isItemNull()) {
            return null;
        }

        return this.item.getItem();
    }

    /**
     * Returns the quantity of an ItemRecord object in this ItemContainerSlot.
     * @return The quantity of the item in this ItemContainerSlot.
     */
    public int getItemQuantity() {
        if (this.isItemNull()) {
            return 0;
        }

        return this.getItemRecord().getQuantity();
    }

    /**
     * Returns the String ID of the item in this particular ItemContainerSlot.
     * @return The String ID of the item.
     */
    public String getItemId() {
        if (this.isItemNull()) {
            return null;
        }

        return this.item.getItemId();
    }

    /**
     * Returns the String name of the item in this particular ItemContainerSlot.
     * @return the String name of the item.
     */
    public String getItemName() {
        if (this.isItemNull()) {
            return null;
        }

        return this.item.getItemName();
    }

    /**
     * Creates and returns a String representation of the ItemContainerSlot for use in printing.
     * @return The string representation of the ItemContainerSlot.
     */
    @Override
    public String toString(){
        if(this.isItemNull()){
            return "";
        }

        if(this.item.getItem().isStackable()){
            return "[Slot " + (this.index + 1) + "] - " + item.getItem().getName() + " x" + item.getQuantity();
        }

        return "[Slot " + (this.index + 1) + "] - " + item.getItem().getName();
    }
}
