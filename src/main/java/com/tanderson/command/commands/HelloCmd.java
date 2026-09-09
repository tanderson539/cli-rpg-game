package com.tanderson.command.commands;

import com.tanderson.GameContext;
import com.tanderson.command.RegisteredCommand;
import com.tanderson.log.ConsoleLogger;

@RegisteredCommand(aliases = {"hello", "hi", "hey", "sup"})
public class HelloCmd implements Command {
    @Override
    public String execute(String[] args, GameContext context) {
        ConsoleLogger.info("Hello command run.");
        return "Hi!";
    }
}
