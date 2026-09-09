package com.tanderson.command.commands;

import com.tanderson.GameContext;
import com.tanderson.command.RegisteredSlashCommand;
import com.tanderson.systems.map.Map;

@RegisteredSlashCommand(aliases = {"map"})
public class RandomMapCmd implements Command {


    @Override
    public String execute(String[] args, GameContext context) {
        int width, height;

        switch(args.length) {
            case 0 -> {
                width = 16;
                height = 16;
            }
            case 1 -> {
                int x = Integer.parseInt(args[0]);
                width = x;
                height = x;
            }
            case 2 -> {
                width = Integer.parseInt(args[0]);
                height = Integer.parseInt(args[1]);
            }
            default -> {
                return "Too many arguments.";
            }
        }

        String out;

        Map map = new Map(width, height);

        out = map.printMap() + "\n\n";

        out += map.printNoiseMap() + "\n";

        return out;
    }
}
