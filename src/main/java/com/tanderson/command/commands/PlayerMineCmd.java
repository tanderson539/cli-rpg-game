package com.tanderson.command.commands;

import com.tanderson.GameContext;
import com.tanderson.command.RegisteredCommand;
import com.tanderson.log.LogLevel;
import com.tanderson.log.Logger;

@RegisteredCommand(aliases = {"mine", "m"})
public class PlayerMineCmd implements Command {
    @Override
    public String execute(String[] args, GameContext context) {
        context.getPlayer().mine();
        Logger.info("Ran mine command.");

        return "";
    }
}
