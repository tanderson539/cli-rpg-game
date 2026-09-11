package com.tanderson;

import com.tanderson.data.factories.ItemFactory;
import com.tanderson.player.PlayerInventory;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Inventory Tests")
public class InventoryTests {

    private final PlayerInventory inv = new PlayerInventory(4);

    @BeforeAll
    static void initAll(){
        ItemFactory.initFactory();
   }

    @BeforeEach
    void setUp(){
        inv.addItem("ore_copper", 1);
        inv.addItem("ore_gold", 1);
    }

    @Test
    @DisplayName("can create an inventory with the correct size.")
    void testInvSize (){
        assertEquals(4, inv.getCapacity());
    }

    @Test
    @DisplayName("can add items to a player inventory.")
    void testAddItems(){
        assertEquals(2, inv.getUsedSlots());
        assertEquals(1, inv.getQuantityOfItem("ore_copper"));
        assertEquals("Copper Ore", inv.getItem(0).getItem().getName());

        assertEquals("Gold Ore", inv.getItem(1).getItem().getName());
        assertEquals(1, inv.getQuantityOfItem("ore_gold"));
    }

    @Test
    @DisplayName("Copper Ore is not Stackable")
    void testIsStackable(){
        assertTrue(ItemFactory.isStackable("ore_copper"));
        assertTrue(inv.getItem(0).getItem().isStackable());
    }

    @Test
    @DisplayName("can test inventory size methods properly.")
    void testInventorySize() {
        assertEquals(4, inv.getCapacity());
        assertEquals(2, inv.getUsedSlots());
        assertEquals(2, inv.getUnusedSlots());
        assertFalse(inv.isFull());
        assertFalse(inv.isEmpty());

        inv.removeItem(0);
        inv.removeItem(1);

        assertFalse(inv.isFull());
        assertTrue(inv.isEmpty());
    }

    @Test
    @DisplayName("can remove items from a player inventory.")
    void testRemoveItems(){
        assertEquals(1, inv.getItem(0).getQuantity());
        assertEquals("Copper Ore", inv.getItem(0).getItem().getName());
        inv.removeItem("ore_copper", 1);
        assertEquals(4, inv.getCapacity());
        assertNull(inv.getItem(0));

        inv.addItem("ore_copper", 1);

        assertEquals(1, inv.getItem(0).getQuantity());
        inv.removeItem(0, 1);
        assertEquals(4, inv.getCapacity());
        assertNull(inv.getItem(0));
    }

    @Test
    @DisplayName("can increase the amount of slots in the container.")
    void testIncreaseSlots(){
        int newSize = inv.increaseCapacity(4);
        assertEquals(8, inv.getCapacity());
        assertEquals(8, newSize);
    }

    @Test
    @DisplayName("can accurately tell how many slots are freed by removing items.")
    void testAccurateSlots(){
        inv.addItem("ore_copper", 128);
        inv.addItem("ore_copper", 127);

        assertTrue(inv.hasEnoughItem("ore_copper", 1));
        assertTrue(inv.hasEnoughItem("ore_copper", 128));
        assertTrue(inv.hasEnoughItem("ore_copper", 256));

        assertFalse(inv.hasEnoughItem("ore_copper", 257));

        assertEquals(256, inv.getQuantityOfItem("ore_copper"));
        assertEquals(0, inv.slotsFreedByRemoving("ore_copper", 23));
        assertEquals(1, inv.slotsFreedByRemoving("ore_copper", 130));
        assertEquals(2, inv.slotsFreedByRemoving("ore_copper", 256));
    }

}
