package com.tanderson;

import com.tanderson.items.Item;
import com.tanderson.data.factories.ItemFactory;
import org.junit.jupiter.api.*;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

@DisplayName("Item Tests")
public class ItemTests {

    @BeforeAll
    static void initAll() {
        ItemFactory.initFactory();
    }

    @Test
    @DisplayName("can verify copper ore is stackable")
    void isCopperOreStackable() {
        Item copper_ore = ItemFactory.createItem("ore_copper");

        assertTrue(copper_ore.isStackable());
        assertTrue(ItemFactory.isStackable("ore_copper"));
    }

    @Test
    @DisplayName("can verify a Stone Hammer is NOT stackable")
    void isStoneHammerStackable() {
        Item stone_hammer = ItemFactory.createItem("tool_hammer_stone");

        assertFalse(stone_hammer.isStackable());
        assertFalse(ItemFactory.isStackable("tool_hammer_stone"));
    }
}
