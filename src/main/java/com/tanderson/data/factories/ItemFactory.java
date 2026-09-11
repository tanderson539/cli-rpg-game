package com.tanderson.data.factories;

import com.tanderson.data.dto.items.ItemDto;
import com.tanderson.data.dto.recipes.RecipeDto;
import com.tanderson.data.dto.components.StackableComponentDto;
import com.tanderson.data.dto.components.ItemComponentDto;
import com.tanderson.data.loaders.ItemDataLoader;
import com.tanderson.data.loaders.RecipeDataLoader;
import com.tanderson.items.Item;
import com.tanderson.log.ConsoleLogger;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;

public class ItemFactory {
    private static final HashMap<String, ItemDto> itemRegistry = new HashMap<>();

    public static void initFactory() {
        try {
            ItemDataLoader loader = new ItemDataLoader();
            List<ItemDto> itemDtos = loader.loadItems("src/main/resources/data/items.json");

            ConsoleLogger.info("Found " + itemDtos.size() + " items to register.");

            for (ItemDto dto : itemDtos) {
                ConsoleLogger.trace("Registering item: " + dto.getItem_id() + " with " + dto.getComponents().size() + " components.");

                ItemFactory.addItem(dto.getItem_id(), dto);
            }
        } catch (IOException e) {
            ConsoleLogger.error(e.getMessage());
        }

        registerItemRecipes();
    }

    public static void addItem(String id, ItemDto dto) {
        itemRegistry.put(id, dto);
    }

    public static Item createItem(String id) {
        ItemDto dto = getItemDto(id);

        if (dto != null) {
            try {
                return new Item(dto);
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        }

        throw new IllegalArgumentException("No item registered with ID: " + id);
    }

    public static boolean isStackable(String itemId) {
        return hasComponent(itemId, StackableComponentDto.class);
    }

    public static boolean isCraftable(String itemId) {
        return hasComponent(itemId, RecipeDto.class);
    }

    private static boolean hasComponent(String itemId, Class<? extends ItemComponentDto> componentType) {
        ItemDto dto = itemRegistry.get(itemId);
        if (dto == null) {
            throw new IllegalArgumentException("Unknown item_id: " + itemId);
        }
        return dto.getComponents().stream().anyMatch(componentType::isInstance);
    }

    private static void registerComponentToItem(String itemId, ItemComponentDto dto) {
        itemRegistry.get(itemId).getComponents().add(dto);
    }

    private static void registerItemRecipes() {
        try {
            RecipeDataLoader loader = new RecipeDataLoader();
            List<RecipeDto> recipes = loader.loadRecipes("src/main/resources/data/recipes.json");

            ConsoleLogger.info("Found " + recipes.size() + " recipes to register.");

            for (RecipeDto dto : recipes) {
                ConsoleLogger.trace("Registering recipe for item ID: " + dto.getItemId());

                itemRegistry.get(dto.getItemId()).getComponents().add(dto);
            }
        } catch (IOException e) {
            ConsoleLogger.error(e.getMessage());
        }
    }

    public static ItemDto getItemDto(String id) {
        return itemRegistry.get(id);
    }

    public static HashMap<String, ItemDto> getItemRegistry() {
        return itemRegistry;
    }
}
