package com.tanderson.command.commands;

import com.tanderson.GameContext;
import com.tanderson.command.RegisteredSlashCommand;
import com.tanderson.log.ConsoleLogger;

@RegisteredSlashCommand(aliases = {"dev"})
public class DevModeCmd implements Command {
    @Override
    public String execute(String[] args, GameContext context) {
        if (context.isDevMode()) {
            context.setDevMode(false);
            ConsoleLogger.info("Player disabled Dev Mode");
            return "Dev mode disabled";
        } else {
            context.setDevMode(true);
            ConsoleLogger.info("Player enabled Dev Mode");
            return "Dev mode enabled";
        }
    }
}
