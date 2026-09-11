package com.tanderson.player.skills.managers;

import com.tanderson.GameContext;
import com.tanderson.data.factories.DropTableRegistry;
import com.tanderson.display.TextAreaAppender;
import com.tanderson.items.ItemRecord;
import com.tanderson.log.ConsoleLogger;
import com.tanderson.player.PlayerInventory;
import com.tanderson.player.skills.MiningSkill;
import com.tanderson.systems.rds.RDSManager;

import java.util.ArrayList;
import java.util.HashMap;

/**
 * Separates out the logic for performing mining and setting up xp maps away from the player and into
 * its own system.
 */
public class MiningManager {

    private final MiningSkill miningSkill;
    private final PlayerInventory inventory;
    private final RDSManager rds;

    /**
     * oreXpMap uses an item (ore) as a key, with the Integer value being the amount of XP that ore is worth.
     */
    private final HashMap<String, Integer> oreXpMap;

    /**
     * Default constructor, requires a reference to the player miningSkill and player inventory.
     * Not 100% sure if it is best to keep both of these references in this class,
     * always open to suggestions.
     * @param miningSkill A reference to a player's miningSkill object.
     * @param inventory A reference to a player's inventory object.
     */
    public MiningManager(MiningSkill miningSkill, PlayerInventory inventory, RDSManager rds) {
        this.miningSkill = miningSkill;
        this.inventory = inventory;
        this.rds = rds;
        oreXpMap = this.setupOreXpMap();
    }

    /**
     * Performs a mining action by running the Ore RDS table and selecting an ore to
     * give to the player. Also grants XP to the player based on what ore was selected
     * using the oreXpMap.
     */
    public void mine(){

        ArrayList<ItemRecord> ores = rds.runTable("ore_table");

        for (ItemRecord ore : ores) {
            if (ore != null) {
                if (oreXpMap.containsKey(ore.getItem().getItemId())) {
                    miningSkill.grantXp(oreXpMap.get(ore.getItem().getItemId()));
                }

                inventory.addItem(ore);
            }
        }

        if(ores.isEmpty()){
            ConsoleLogger.info("Ran loot table and received nothing.");
            TextAreaAppender.appendln("Nothing dropped!");
        }else {
            StringBuilder out = new StringBuilder("Ran loot table and received: \n");

            for (ItemRecord item : ores) {
                out.append(item.getQuantity()).append("x ").append(item.getItemName()).append("\n");
            }

            ConsoleLogger.info(out.toString());

            TextAreaAppender.appendln(out.toString());
        }
    }

    /**
     * Sets up the oreXpMap by manually adding in all the ores that should grant xp, and the xp they should drop.
     * @return A complete hashmap oreXpMap with all ores and xp values added.
     */
    private HashMap<String, Integer> setupOreXpMap() {
        HashMap<String, Integer> oreHashMap = new HashMap<>();

        //Item / xp to grant
        oreHashMap.put("ore_copper", 5);
        oreHashMap.put("ore_iron", 7);
        oreHashMap.put("ore_coal", 10);
        oreHashMap.put("ore_silver", 15);
        oreHashMap.put("ore_gold", 20);

        return oreHashMap;
    }

    /**
     * Returns the oreXpMap HashMap.
     * @return The oreXpMap HashMap.
     */
    public HashMap<String, Integer> getOreXpMap() {
        return oreXpMap;
    }
}
