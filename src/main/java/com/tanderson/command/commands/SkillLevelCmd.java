package com.tanderson.command.commands;

import com.tanderson.GameContext;
import com.tanderson.command.RegisteredCommand;
import com.tanderson.log.LogLevel;
import com.tanderson.log.Logger;

/**
 * Handles logic for performing the 'level' command.
 * Prints out the player's levels for each skill in a human-readable format.
 */
@RegisteredCommand(aliases = {"level", "lvl"})
public class SkillLevelCmd implements Command {
    @Override
    public String execute(String[] args, GameContext context) {
        Logger.info("Player ran level command.");
        String out = "";
        out += context.getPlayer().getPlayerSkills().getMiningSkill().printSkillInfo() + "\n\n";
        out += context.getPlayer().getPlayerSkills().getWoodcuttingSkill().printSkillInfo() + "\n\n";
        out += context.getPlayer().getPlayerSkills().getForgingSkill().printSkillInfo() + "\n";
        return out;
    }
}
