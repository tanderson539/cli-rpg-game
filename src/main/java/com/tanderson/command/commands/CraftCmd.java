//package com.tanderson.command.commands;
//
//import com.tanderson.GameContext;
//import com.tanderson.command.RegisteredCommand;
//import com.tanderson.items.Item;
//import com.tanderson.log.Logger;
//import com.tanderson.systems.crafting.CraftingRepo;
//
//@RegisteredCommand(aliases = {"craft", "c"})
//public class CraftCmd implements Command {
//    @Override
//    public String execute(String[] args, GameContext context) {
//        CraftingRepo repo = new CraftingRepo();
//
//        Item itemToCraft = repo.getCraftableItem(Integer.parseInt(args[1]));
//
//        if(itemToCraft == null){
//            Logger.warn("Attempted to craft an item, but it was not found.");
//            return "Recipe not found";
//        }
//
//        Logger.info("Attempting to craft item: " + itemToCraft.getName());
//        return context.getCraftingManager().craftItem(itemToCraft);
//    }
//}
