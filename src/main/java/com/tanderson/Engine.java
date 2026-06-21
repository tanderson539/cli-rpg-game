package com.tanderson;

import com.tanderson.command.CommandDispatcher;
import com.tanderson.command.RegisteredCommand;
import com.tanderson.command.RegisteredSlashCommand;
import com.tanderson.command.commands.Command;
import com.tanderson.items.ItemDataLoader;
import com.tanderson.items.ItemDto;
import com.tanderson.items.ItemFactory;
import com.tanderson.log.Logger;
//import com.tanderson.systems.crafting.CraftingManager;
import com.tanderson.display.Screen;
import com.tanderson.player.Player;
import com.tanderson.systems.rds.RDSRandom;
import org.reflections.Reflections;

import java.io.IOException;
import java.util.List;
import java.util.Set;

/**
 * Main game Engine, handles initialization of the game and display elements. Creates the GameContext object
 * for use elsewhere with other components.
 * TODO: Think about a main game loop, split into update and render methods?
 */
public class Engine {

    private GameContext context;
    private CommandDispatcher dispatcher;
    private Player player;
    //private CraftingManager craftingManager;
    private RDSRandom rand;
    private Screen screen;

    /**
     * Initializes the game by creating a new Player, crafting manager, RDSRandom, context,
     * command dispatcher, and screen objects.
     */
    public void gameInit() {
        ItemFactory.initFactory();
        this.player = new Player("Player 1");
        //this.craftingManager = new CraftingManager(this.player.getInventory());
        this.rand = new RDSRandom();
        this.context = new GameContext(this.player, this.rand,false);
        this.dispatcher = new CommandDispatcher(this.context);

        this.screen = new Screen(this.dispatcher);

        this.commandsInit();

        Logger.info("Game Initialized");
    }

    private void commandsInit() {
        Reflections reflections = new Reflections("com.tanderson.command.commands");

        Set<Class<?>> commandClasses = reflections.getTypesAnnotatedWith(RegisteredCommand.class);
        Set<Class<?>> slashCommandClasses = reflections.getTypesAnnotatedWith(RegisteredSlashCommand.class);

        Logger.info("Found " + commandClasses.size() + " command classes");
        Logger.info("Found " + slashCommandClasses.size() + " slash command classes");

        for (Class<?> commandClass : commandClasses) {
            Logger.trace("Found command class: " + commandClass.getName());
            try {
                Command instance = (Command) commandClass.getDeclaredConstructor().newInstance();

                RegisteredCommand annotation = commandClass.getAnnotation(RegisteredCommand.class);

                if (annotation != null) {
                    String[] aliases = annotation.aliases();

                    for (String alias : aliases) {
                        dispatcher.registerCommand(alias.toLowerCase(), instance);
                        Logger.debug("Registered command: " + alias);
                    }
                }
            } catch (NoSuchMethodException e) {
                Logger.error("Class " + commandClass.getSimpleName() + " is missing a no-args constructor!");
            } catch (Exception e) {
                Logger.error("Failed to instantiate " + commandClass.getSimpleName() + ": " + e.getMessage());
            }
        }

        for (Class<?> slashCommandClass : slashCommandClasses) {
            Logger.trace("Found slash command class: " + slashCommandClass.getSimpleName());
            try {
                Command instance = (Command) slashCommandClass.getDeclaredConstructor().newInstance();

                RegisteredSlashCommand annotation = slashCommandClass.getAnnotation(RegisteredSlashCommand.class);

                if (annotation != null) {
                    String[] aliases = annotation.aliases();

                    for (String alias : aliases) {
                        dispatcher.registerSlashCommand(alias.toLowerCase(), instance);
                        Logger.debug("Registered command: " + alias);
                    }
                } else {
                    Logger.warn("Command " + slashCommandClass.getSimpleName() + " has no aliases. Skipping.");
                }
            } catch (NoSuchMethodException e) {
                Logger.error("Class " + slashCommandClass.getSimpleName() + " is missing a no-args constructor!");
            } catch (Exception e) {
                Logger.error("Failed to instantiate " + slashCommandClass.getSimpleName() + ": " + e.getMessage());
            }
        }
    }
}
