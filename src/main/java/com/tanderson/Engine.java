package com.tanderson;

import com.tanderson.command.CommandDispatcher;
import com.tanderson.command.RegisteredCommand;
import com.tanderson.command.RegisteredSlashCommand;
import com.tanderson.command.commands.Command;
import com.tanderson.items.ItemFactory;
import com.tanderson.display.Screen;
import com.tanderson.log.ConsoleLogger;
import com.tanderson.player.Player;
import com.tanderson.systems.crafting.CraftingManager;
import com.tanderson.systems.crafting.RecipeRegistry;
import com.tanderson.systems.rds.RDSRandom;
import com.tanderson.util.settings.SettingsDataLoader;
import com.tanderson.util.settings.SettingsFileDto;
import org.reflections.Reflections;

import java.io.IOException;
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
    private CraftingManager craftingManager;
    private RDSRandom rand;
    private Screen screen;
    private SettingsFileDto settings;

    /**
     * Initializes the game by creating a new Player, crafting manager, RDSRandom, context,
     * command dispatcher, and screen objects.
     */
    public void gameInit() {
        try {
            SettingsDataLoader settingsDataLoader = new SettingsDataLoader();
            this.settings = settingsDataLoader.loadSettings("src/main/resources/settings.json");
            ConsoleLogger.changeLogLevel(this.settings.getLog_level());
        } catch (IOException e) {
            ConsoleLogger.error("Failed to load settings.json");
            ConsoleLogger.error(e.getMessage());
        }

        ItemFactory.initFactory();
        RecipeRegistry.initRegistry();
        this.player = new Player("Player 1");
        this.craftingManager = new CraftingManager();
        this.rand = new RDSRandom();
        this.context = new GameContext(this.player, this.rand, this.craftingManager, this.settings.isDebug_mode());
        this.dispatcher = new CommandDispatcher(this.context);

        this.screen = new Screen(this.dispatcher);

        this.commandsInit();

        ConsoleLogger.info("Game Initialized");
    }

    private void commandsInit() {
        Reflections reflections = new Reflections("com.tanderson.command.commands");

        Set<Class<?>> commandClasses = reflections.getTypesAnnotatedWith(RegisteredCommand.class);
        Set<Class<?>> slashCommandClasses = reflections.getTypesAnnotatedWith(RegisteredSlashCommand.class);

        ConsoleLogger.info("Found " + commandClasses.size() + " command classes");
        ConsoleLogger.info("Found " + slashCommandClasses.size() + " slash command classes");

        for (Class<?> commandClass : commandClasses) {
            ConsoleLogger.trace("Found command class: " + commandClass.getName());
            try {
                Command instance = (Command) commandClass.getDeclaredConstructor().newInstance();

                RegisteredCommand annotation = commandClass.getAnnotation(RegisteredCommand.class);

                if (annotation != null) {
                    String[] aliases = annotation.aliases();

                    for (String alias : aliases) {
                        dispatcher.registerCommand(alias.toLowerCase(), instance);
                        ConsoleLogger.trace("Registered command: " + alias);
                    }
                }
            } catch (NoSuchMethodException e) {
                ConsoleLogger.error("Class " + commandClass.getSimpleName() + " is missing a no-args constructor!");
            } catch (Exception e) {
                ConsoleLogger.error("Failed to instantiate " + commandClass.getSimpleName() + ": " + e.getMessage());
            }
        }

        for (Class<?> slashCommandClass : slashCommandClasses) {
            ConsoleLogger.trace("Found slash command class: " + slashCommandClass.getSimpleName());
            try {
                Command instance = (Command) slashCommandClass.getDeclaredConstructor().newInstance();

                RegisteredSlashCommand annotation = slashCommandClass.getAnnotation(RegisteredSlashCommand.class);

                if (annotation != null) {
                    String[] aliases = annotation.aliases();

                    for (String alias : aliases) {
                        dispatcher.registerSlashCommand(alias.toLowerCase(), instance);
                        ConsoleLogger.trace("Registered command: " + alias);
                    }
                } else {
                    ConsoleLogger.warn("Command " + slashCommandClass.getSimpleName() + " has no aliases. Skipping.");
                }
            } catch (NoSuchMethodException e) {
                ConsoleLogger.error("Class " + slashCommandClass.getSimpleName() + " is missing a no-args constructor!");
            } catch (Exception e) {
                ConsoleLogger.error("Failed to instantiate " + slashCommandClass.getSimpleName() + ": " + e.getMessage());
            }
        }
    }
}
