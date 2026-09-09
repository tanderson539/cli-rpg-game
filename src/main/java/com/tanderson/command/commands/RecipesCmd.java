package com.tanderson.command.commands;

import com.tanderson.GameContext;
import com.tanderson.command.RegisteredCommand;
import com.tanderson.log.ConsoleLogger;
import com.tanderson.systems.crafting.RecipeRegistry;

@RegisteredCommand(aliases = {"rs", "recipes"})
public class RecipesCmd implements Command {
    @Override
    public String execute(String[] args, GameContext context) {
        String craftingStation = "";

        if (args.length == 0) {
            craftingStation = "hand";
        } else {
            craftingStation = args[0];
        }

        ConsoleLogger.info("Player ran recipes command.");
        String out = "";
        try {
            out = RecipeRegistry.printRecipes(craftingStation);
        } catch (Exception e) {
            out = "No recipes found for crafting station: " + craftingStation;
        }

        return out;
    }
}
