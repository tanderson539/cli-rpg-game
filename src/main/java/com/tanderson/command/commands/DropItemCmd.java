package com.tanderson.command.commands;

import com.tanderson.GameContext;
import com.tanderson.command.RegisteredCommand;
import com.tanderson.log.ConsoleLogger;

@RegisteredCommand(aliases = {"drop", "d"})
public class DropItemCmd implements Command {
    @Override
    public String execute(String[] args, GameContext context) {

        if(args.length <= 1){
            ConsoleLogger.warn("Command " + args[0] + " was given with too few arguments.");
            return "too few arguments, please type an inventory index and an amount";
        }else {
            try{
                int idx = Integer.parseInt(args[0]) - 1;
                int amount = Integer.parseInt(args[1]);

                context.getPlayer().getInventory().removeItem(idx, amount);
                ConsoleLogger.info("Player dropped an item successfully.");
                return "Dropped item successfully!";
            } catch (NumberFormatException e) {
                ConsoleLogger.error("Player attempted the drop command but did not provide integer arguments.");
                ConsoleLogger.error(e.getMessage());
                return "Input must Integers.";
            }
        }
    }
}
