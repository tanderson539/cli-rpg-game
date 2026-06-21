package com.tanderson;

import com.tanderson.items.ItemFactory;
import com.tanderson.player.Inventory;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Inventory Tests")
public class InventoryTests {

    private final Inventory inv = new Inventory(4);

    @BeforeAll
    static void initAll(){
        ItemFactory.initFactory();
   }

    @BeforeEach
    void setUp(){
        inv.addItem(ItemFactory.createItem("ore_copper"), 2);
        inv.addItem(ItemFactory.createItem("ore_gold"), 1);
    }

    @Test
    @DisplayName("can add items to a player inventory.")
    void testAddItems(){

        assertEquals(4, inv.getInventory().size());
        assertEquals(2, inv.getUsedInventorySize());
        assertEquals(2, inv.getItem(0).getAmount());
        assertEquals("Copper Ore", inv.getItem(0).getItem().getName());

        assertEquals("Gold Ore", inv.getItem(1).getItem().getName());
        assertEquals(1, inv.getItem(1).getAmount());
    }

    @Test
    @DisplayName("Copper Ore is not Stackable")
    void testIsStackable(){
        assertTrue(ItemFactory.isStackable("ore_copper"));
        assertTrue(inv.getItem(0).getItem().isStackable());
    }

//    @Test
//    @DisplayName("can remove items from a player inventory.")
//    void testRemoveItems(){
//        assertEquals(1, inv.getItem(0).getAmount());
//        assertEquals("Copper Ore", inv.getItem(0).getItem().getName());
//        inv.removeItem(0, 1);
//        assertEquals(4, inv.getInventory().size());
//        assertNull(inv.getItem(0).getItem());
//
//        inv.addItem(ItemFactory.createItem("ore_copper"));
//        assertEquals(1, inv.getItem(0).getAmount());
//        assertEquals("Copper Ore", inv.getItem(0).getItem().getName());
//        inv.removeItem("ore_copper", 1);
//        assertEquals(4, inv.getInventory().size());
//        assertNull(inv.getItem(0).getItem());
//    }

}
