package com.tanderson.command.commands;

import com.tanderson.GameContext;
import com.tanderson.command.RegisteredSlashCommand;
import com.tanderson.items.ItemRecord;
import com.tanderson.log.ConsoleLogger;

import java.util.ArrayList;

@RegisteredSlashCommand(aliases = {"loot"})
public class LootCmd implements Command {
    @Override
    public String execute(String[] args, GameContext context) {
        if (context.isDevMode()) {
//            if(args.length > 1 && StringUtils.isNumeric(args[1])){
//                table = new OreItemTable(Integer.parseInt(args[1]));
//                Logger.info("Running loot command with a seed of: " + args[1]);
//            } else {
//                table = new OreItemTable();
//                Logger.info("Running loot command with no explicit seed");
//            }

            ArrayList<ItemRecord> items = context.getRdsManager().runTable("ore_table");

            ConsoleLogger.info("Running loot table...");

            if(items.isEmpty()){
                ConsoleLogger.info("Ran loot table and received nothing.");
                return "Nothing dropped!";
            }else {
                StringBuilder out = new StringBuilder("Ran loot table and received: \n");

                for (ItemRecord item : items) {
                    out.append(item.getQuantity()).append("x ").append(item.getItemName()).append("\n");
                }

                ConsoleLogger.info(out.toString());

                return out.toString();
            }
        } else {
            ConsoleLogger.warn("Player attempted to run loot while not in Dev Mode.");
            return "Invalid command";
        }
    }
}
