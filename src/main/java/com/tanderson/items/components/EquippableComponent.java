package com.tanderson.items.components;

import com.tanderson.items.ItemComponent;
import com.tanderson.util.EnumTypes;

public class EquippableComponent implements ItemComponent {
    EnumTypes.EquippableItemSlots slot;

    public EquippableComponent(String slot) {
        this.slot = this.parseSlot(slot);
    }

    public EnumTypes.EquippableItemSlots getSlot() {
        return slot;
    }

    public void setSlot(EnumTypes.EquippableItemSlots slot) {
        this.slot = slot;
    }

    public EnumTypes.EquippableItemSlots parseSlot(String slot) {
        //HEAD, CHEST, LEGS, BOOT, GLOVES, BACK, NECK, RIGHT_HAND, LEFT_HAND, RING_1, RING_2, BAG
        return switch (slot) {
            case "HEAD" -> EnumTypes.EquippableItemSlots.HEAD;
            case "CHEST" -> EnumTypes.EquippableItemSlots.CHEST;
            case "LEGS" -> EnumTypes.EquippableItemSlots.LEGS;
            case "BOOT" -> EnumTypes.EquippableItemSlots.BOOT;
            case "GLOVES" -> EnumTypes.EquippableItemSlots.GLOVES;
            case "BACK" -> EnumTypes.EquippableItemSlots.BACK;
            case "NECK" -> EnumTypes.EquippableItemSlots.NECK;
            case "RIGHT_HAND" -> EnumTypes.EquippableItemSlots.RIGHT_HAND;
            case "LEFT_HAND" -> EnumTypes.EquippableItemSlots.LEFT_HAND;
            case "RING_1" -> EnumTypes.EquippableItemSlots.RING_1;
            case "RING_2" -> EnumTypes.EquippableItemSlots.RING_2;
            case "BAG" -> EnumTypes.EquippableItemSlots.BAG;
            default -> {
                throw new IllegalArgumentException("Invalid slot type: " + slot);
            }
        };
    }
}
