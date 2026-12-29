package com.tanderson;

import com.tanderson.command.CommandDispatcher;
import com.tanderson.command.RegisteredCommand;
import com.tanderson.command.RegisteredSlashCommand;
import com.tanderson.command.commands.Command;
import com.tanderson.data.dto.settings.SettingsFileDto;
import com.tanderson.data.factories.DropTableRegistry;
import com.tanderson.data.factories.ItemFactory;
import com.tanderson.data.factories.RecipeRegistry;
import com.tanderson.data.loaders.SettingsDataLoader;
import com.tanderson.display.Screen;
import com.tanderson.log.ConsoleLogger;
import com.tanderson.player.Player;
import com.tanderson.systems.crafting.CraftingManager;
import com.tanderson.systems.rds.RDSManager;
import com.tanderson.systems.rds.RDSRandom;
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
    private RDSManager rdsManager;
    private RDSRandom rand;
    private Screen screen;
    private SettingsFileDto settings;


    /**
     * Initializes the game by creating a new Player, crafting manager, RDSRandom, context,
     * command dispatcher, and screen objects.
     */
    public void gameInit() {

        ItemFactory.initFactory();
        RecipeRegistry.initRegistry();
        DropTableRegistry.initRegistry();
        this.settingsInit();
        this.craftingManager = new CraftingManager();
        this.rand = new RDSRandom();
        this.rdsManager = new RDSManager(rand);
        this.player = new Player("Player 1", this.rdsManager);
        this.context = new GameContext(this.player, this.craftingManager, this.rdsManager, this.settings.isDebug_mode());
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
                ConsoleLogger.trace("Creating new instance of command class: " + commandClass.getName());
                Command instance = (Command) commandClass.getDeclaredConstructor().newInstance();

                ConsoleLogger.trace("Creating RegisteredCommand annotation instance for" + commandClass.getName());
                RegisteredCommand annotation = commandClass.getAnnotation(RegisteredCommand.class);

                ConsoleLogger.trace("Checking if annotation is null for " + commandClass.getName());
                if (annotation != null) {
                    ConsoleLogger.trace("Annotation was not null, getting aliases " + commandClass.getName());
                    String[] aliases = annotation.aliases();

                    for (String alias : aliases) {
                        ConsoleLogger.trace("Attempting to add alias " + alias + " to command class " + commandClass.getName());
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

    private void settingsInit() {
        try {
            SettingsDataLoader settingsDataLoader = new SettingsDataLoader();
            this.settings = settingsDataLoader.loadSettings("src/main/resources/settings.json");
            ConsoleLogger.changeLogLevel(this.settings.getLog_level());
        } catch (IOException e) {
            ConsoleLogger.error("Failed to load settings.json");
            ConsoleLogger.error(e.getMessage());
        }
    }
}
