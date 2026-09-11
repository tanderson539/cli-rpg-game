package com.tanderson;

import com.tanderson.data.factories.ItemFactory;
import com.tanderson.items.components.RecipeComponent;
import com.tanderson.player.Player;
import com.tanderson.systems.crafting.BasicRecipe;
import com.tanderson.systems.crafting.CraftingManager;
import com.tanderson.systems.crafting.CraftingResult;
import com.tanderson.systems.rds.RDSManager;
import com.tanderson.systems.rds.RDSRandom;
import org.junit.jupiter.api.*;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Crafting Tests")
public class CraftingTests {

    public Player p;

    public CraftingManager cm;

    @BeforeAll
    static void initAll() {
        ItemFactory.initFactory();
    }

    @BeforeEach
    void setup() {
        this.p = new Player("Test Player", new RDSManager(new RDSRandom()));
        this.cm = new CraftingManager();
    }

    @Disabled
    @Test
    @DisplayName("can confirm if a player can craft a Copper Ingot")
    void canCraftACopperIngot() {
        p.getInventory().addItem("ore_copper", 2);
        p.getInventory().addItem("ore_coal", 1);
        p.getInventory().addItem("tool_hammer_stone", 1);

        CraftingResult res = cm.canCraft((BasicRecipe) ItemFactory.createItem("ingot_copper").getRecipe(), p.getInventory());

        assertEquals(CraftingResult.SUCCESS, res);
    }

    @Test
    @DisplayName("can craft a copper ingot")
    void craftCopperIngot() {
        p.getInventory().addItem("ore_copper", 2);
        p.getInventory().addItem("ore_coal", 1);
        p.getInventory().addItem("tool_hammer_stone", 1);

        assertEquals(CraftingResult.SUCCESS, cm.canCraft(ItemFactory.createItem("ingot_copper").getComponent(RecipeComponent.class).get().getRecipe(), p.getInventory()));

        assertEquals(2, p.getInventory().getQuantityOfItem("ore_copper"));
        assertEquals(1, p.getInventory().getQuantityOfItem("ore_coal"));
        assertEquals(3, p.getInventory().getUsedSlots());

        cm.craftItem((BasicRecipe) ItemFactory.createItem("ingot_copper").getRecipe(), p.getInventory());

        assertEquals(1, p.getInventory().getQuantityOfItem("ingot_copper"));
        assertEquals(0, p.getInventory().getQuantityOfItem("ore_copper"));
        assertEquals(0, p.getInventory().getQuantityOfItem("ore_coal"));
        assertEquals(1, p.getInventory().getQuantityOfItem("tool_hammer_stone"));
        assertEquals(2, p.getInventory().getUsedSlots());
    }

    @Test
    @DisplayName("can craft iron ingot")
    void craftIronIngot() {
        p.getInventory().addItem("ore_iron", 2);
        p.getInventory().addItem("ore_coal", 1);

        assertEquals(CraftingResult.SUCCESS, cm.canCraft(ItemFactory.createItem("ingot_iron").getComponent(RecipeComponent.class).get().getRecipe(), p.getInventory()));

        assertEquals(2, p.getInventory().getQuantityOfItem("ore_iron"));
        assertEquals(1, p.getInventory().getQuantityOfItem("ore_coal"));
        assertEquals(2, p.getInventory().getUsedSlots());

        cm.craftItem((BasicRecipe) ItemFactory.createItem("ingot_iron").getRecipe(), p.getInventory());

        assertEquals(1, p.getInventory().getQuantityOfItem("ingot_iron"));
        assertEquals(0, p.getInventory().getQuantityOfItem("ore_iron"));
        assertEquals(0, p.getInventory().getQuantityOfItem("ore_coal"));
        assertEquals(1, p.getInventory().getUsedSlots());
    }
//
//    @Test
//    @DisplayName("can craft silver ingot")
//    void craftSilverIngot() {
//        p.getInventory().addItem("ore_silver", 2);
//        p.getInventory().addItem("ore_coal", 1);
//
//        assertTrue(cm.canCraft(ItemFactory.createItem("ingot_silver").getComponent(RecipeComponent.class).get().getRecipe()));
//
//        assertEquals(2, p.getInventory().getAmountOfItem("ore_silver"));
//        assertEquals(1, p.getInventory().getAmountOfItem("ore_coal"));
//        assertEquals(2, p.getInventory().getUsedInventorySize());
//
//        cm.craftItem(ItemFactory.createItem("ingot_silver"));
//
//        assertEquals(1, p.getInventory().getAmountOfItem("ingot_silver"));
//        assertEquals(0, p.getInventory().getAmountOfItem("ore_silver"));
//        assertEquals(0, p.getInventory().getAmountOfItem("ore_coal"));
//        assertEquals(1, p.getInventory().getUsedInventorySize());
//    }
//
//    @Test
//    @DisplayName("can craft gold ingot")
//    void craftGoldIngot() {
//        p.getInventory().addItem(new Ore_Gold(), 2);
//        p.getInventory().addItem(new Ore_Coal(), 1);
//
//        assertTrue(cm.canCraft(new Ingot_Gold().getCraftingRecipe()));
//
//        assertEquals(2, p.getInventory().getAmountOfItem(new Ore_Gold()));
//        assertEquals(1, p.getInventory().getAmountOfItem(new Ore_Coal()));
//        assertEquals(2, p.getInventory().getUsedInventorySize());
//
//        cm.craftItem(new Ingot_Gold());
//
//        assertEquals(2, p.getInventory().getAmountOfItem(new Ingot_Gold()));
//        assertEquals(0, p.getInventory().getAmountOfItem(new Ore_Gold()));
//        assertEquals(0, p.getInventory().getAmountOfItem(new Ore_Coal()));
//        assertEquals(1, p.getInventory().getUsedInventorySize());
//    }
//
//    @Test
//    @DisplayName("Can craft stone hammer")
//    void craftStoneHammer() {
//        p.getInventory().addItem(new Ore_Stone(), 1);
//        p.getInventory().addItem(new TreeBranch(), 2);
//
//        assertTrue(cm.canCraft(new Tool_Hammer_Stone().getCraftingRecipe()));
//
//        assertEquals(2, p.getInventory().getAmountOfItem(new TreeBranch()));
//        assertEquals(1, p.getInventory().getAmountOfItem(new Ore_Stone()));
//        assertEquals(2, p.getInventory().getUsedInventorySize());
//
//        cm.craftItem(new Tool_Hammer_Stone());
//
//        assertEquals(1, p.getInventory().getAmountOfItem(new Tool_Hammer_Stone()));
//        assertEquals(0, p.getInventory().getAmountOfItem(new Ore_Stone()));
//        assertEquals(0, p.getInventory().getAmountOfItem(new TreeBranch()));
//        assertEquals(1, p.getInventory().getUsedInventorySize());
//    }
}
