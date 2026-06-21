package com.tanderson.command.commands;

import com.tanderson.GameContext;
import com.tanderson.command.RegisteredCommand;
import com.tanderson.log.LogLevel;
import com.tanderson.log.Logger;

@RegisteredCommand(aliases = {"exit", "quit", "x"})
public class ExitCmd implements Command {

    @Override
    public String execute(String[] args, GameContext context) {
        Logger.info("Exiting game due to player command...");
        System.exit(0);
        return "exiting...";
    }
}
