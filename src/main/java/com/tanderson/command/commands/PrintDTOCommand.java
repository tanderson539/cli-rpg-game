package com.tanderson.command.commands;

import com.tanderson.GameContext;
import com.tanderson.command.RegisteredSlashCommand;
import com.tanderson.items.Item;
import com.tanderson.items.ItemComponent;
import com.tanderson.items.ItemDto;
import com.tanderson.items.ItemFactory;
import com.tanderson.items.components.ItemComponentDto;

@RegisteredSlashCommand(aliases = {"printdto"})
public class PrintDTOCommand implements Command {

    @Override
    public String execute(String[] args, GameContext context) {
        String itemName = args[0];

        Item copperDto = ItemFactory.createItem("ingot_copper");

        String out = "";
        out += "Name: " + copperDto.getName() + "\n";
        out += "Item ID: " + copperDto.getItemId() + "\n";
        out += "Description: " + copperDto.getDescription() + "\n";

        out += "Stackable: " + copperDto.isStackable() + "\n";
        out += "Craftable: " + copperDto.isCraftable() + "\n";

        out += "Type: " + copperDto.getType() + "\n";

        return out;
    }
}
