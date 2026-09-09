package com.tanderson.command.commands;

import com.tanderson.GameContext;
import com.tanderson.command.RegisteredCommand;
import com.tanderson.log.ConsoleLogger;

@RegisteredCommand(aliases = {"exit", "quit", "x"})
public class ExitCmd implements Command {

    @Override
    public String execute(String[] args, GameContext context) {
        ConsoleLogger.info("Exiting game due to player command...");
        System.exit(0);
        return "exiting...";
    }
}
