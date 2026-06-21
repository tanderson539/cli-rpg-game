package com.tanderson.command.commands;

import com.tanderson.GameContext;
import com.tanderson.command.RegisteredSlashCommand;
import com.tanderson.items.Item;
import com.tanderson.items.ItemComponent;
import com.tanderson.items.ItemFactory;

@RegisteredSlashCommand(aliases = {"stackable"})
public class IsStackableCommand implements Command {

    @Override
    public String execute(String[] args, GameContext context) {
        String item_id = args[1];

        Item item = ItemFactory.createItem(item_id);

        String out = "";
        out += "Name: " + item.getName() + "\n";
        out += "Item ID: " + item.getItemId() + "\n";
        out += "Description: " + item.getDescription() + "\n";

        out += "Stackable: " + item.isStackable() + "\n";
        out += "Craftable: " + item.isCraftable() + "\n";

        return "Is Stackable: " + item.isStackable();
    }
}
