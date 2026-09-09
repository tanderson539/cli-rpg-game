package com.tanderson.util;

/**
 * Serves as a collection of Enums to be used by the game.
 */
public class EnumTypes {
    /**
     * Just a simple enum for the various possible states when removing an item from an inventory.
     */
    public enum ItemRemovalState {SUCCESS, FAILURE, EQUALS_ZERO }

    /**
     * Enum describing the various states when crafting an item.
     */
    public enum ItemCraftingStates {SUCCESS, MISSING_INGREDIENTS, CONTAINER_FULL}

    /**
     * Enum for the various equipment slots.
     */
    public enum EquippableItemSlots{HEAD, CHEST, LEGS, BOOT, GLOVES, BACK, NECK, RIGHT_HAND, LEFT_HAND, RING_1, RING_2, BAG}

    /**
     * Enum for the various types of items.
     */
    public enum ItemTypes {CURRENCY, RAW_MATERIAL, PROCESSED_MATERIAL, EQUIPPABLE, QUEST_ITEM, GENERIC, UNASSIGNED}
}
