package com.tanderson.command.commands;

import com.tanderson.GameContext;
import com.tanderson.command.RegisteredCommand;
import com.tanderson.log.ConsoleLogger;
import com.tanderson.systems.crafting.BasicRecipe;
import com.tanderson.systems.crafting.CraftingResult;
import com.tanderson.systems.crafting.CraftingState;
import com.tanderson.systems.crafting.RecipeRegistry;
import org.apache.commons.lang3.StringUtils;

@RegisteredCommand(aliases = {"craft", "c"})
public class CraftCmd implements Command {
    @Override
    public String execute(String[] args, GameContext context) {
        String recipeId = args[0];

        boolean recipeExists = RecipeRegistry.itemRecipeExists("hand", recipeId);

        if(!recipeExists){
            ConsoleLogger.warn("Attempted to craft an item, but it was not found.");
            return "Recipe not found";
        }

        BasicRecipe recipeToCraft = RecipeRegistry.getRecipeByItem("hand", recipeId);

        if (args.length == 1) {
            CraftingResult result = this.attemptToCraftItem(recipeToCraft, context);

            return switch (result) {
                case SUCCESS -> "Successfully crafted " + recipeToCraft.getItemId();
                case CONTAINER_FULL -> "Could not craft due to your inventory being full.";
                case MISSING_INGREDIENTS -> "You do not have the required ingredients!";
                case NOT_UNLOCKED -> "Recipe not unlocked!";
                case MISSING_LEVEL_REQUIREMENT -> "You do not have the required level!";
                default ->
                        throw new RuntimeException("Crafting result returned something that should not be an option.");
            };
        } else if (args.length == 2) {
            if(!StringUtils.isNumeric(args[1])) return "Invalid amount to craft. Must be an integer.";

            int amountToCraft = Integer.parseInt(args[1]);

            int amountCrafted = 0;

            for (int i = 0; i < amountToCraft; i++) {
                CraftingResult result = this.attemptToCraftItem(recipeToCraft, context);

                if (result == CraftingResult.SUCCESS) {
                    amountCrafted++;
                } else {
                    break;
                }
            }

            if (amountCrafted == amountToCraft) {
                return "Successfully crafted " + amountToCraft + "x "+ recipeToCraft.getItemId();
            } else {
                return "Could only craft " + amountCrafted + " of " + recipeToCraft.getItemId();
            }
        } else {
            return "Invalid arguments. Too few or too many.";
        }
    }

    private CraftingResult attemptToCraftItem(BasicRecipe recipeToCraft, GameContext context) {
        ConsoleLogger.info("Attempting to craft item: " + recipeToCraft.getItemId());

        CraftingState craftingState = context.getCraftingManager().craftItem(recipeToCraft, context.getPlayer().getInventory());

        return craftingState.getResult();
    }
}
