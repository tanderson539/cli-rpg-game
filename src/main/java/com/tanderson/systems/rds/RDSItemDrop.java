package com.tanderson.systems.rds;

import com.tanderson.data.dto.tables.Table_ItemDropDto;

public class RDSItemDrop extends RDSDrop{
    private String itemId;
    private int dropAmountMax;
    private int dropAmountMin;

    public RDSItemDrop(String itemId, int dropAmountMax, int dropAmountMin) {
        this.itemId = itemId;
        this.dropAmountMax = dropAmountMax;
        this.dropAmountMin = dropAmountMin;
    }

    public RDSItemDrop(Table_ItemDropDto drop) {
        this.itemId = drop.getItem_id();
        this.dropAmountMax = drop.getMax_drop();
        this.dropAmountMin = drop.getMin_drop();
    }

    /**
     * Runs RDSRandom to decide how much of an item to drop using the dropAmountMin and dropAmountMax.
     * @param rand An instance of the RDSRandom object for use in determining random numbers.
     * @return An Integer amount of this item to drop to the player.
     */
    private int getDropAmount(RDSRandom rand) {
        if(dropAmountMin == dropAmountMax){
            return dropAmountMax;
        }

        return rand.genInt(dropAmountMin, dropAmountMax);
    }

    public String getItemId() {
        return itemId;
    }

    public void setItemId(String itemId) {
        this.itemId = itemId;
    }

    public int getDropAmountMax() {
        return dropAmountMax;
    }

    public void setDropAmountMax(int dropAmountMax) {
        this.dropAmountMax = dropAmountMax;
    }

    public int getDropAmountMin() {
        return dropAmountMin;
    }

    public void setDropAmountMin(int dropAmountMin) {
        this.dropAmountMin = dropAmountMin;
    }
}
