package com.tanderson.command.commands;

import com.tanderson.GameContext;
import com.tanderson.command.RegisteredCommand;
import com.tanderson.items.ItemRecord;
import com.tanderson.log.ConsoleLogger;

@RegisteredCommand(aliases = {"mine", "m"})
public class PlayerMineCmd implements Command {
    @Override
    public String execute(String[] args, GameContext context) {
        context.getPlayer().mine();
        ConsoleLogger.info("Ran mine command.");

        return "";
    }
}
