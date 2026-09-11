package com.tanderson.items;

import com.tanderson.data.dto.items.ItemDto;
import com.tanderson.data.factories.ItemComponentFactory;
import com.tanderson.items.components.*;
import com.tanderson.data.dto.components.EquippableComponentDto;
import com.tanderson.data.dto.components.ItemComponentDto;
import com.tanderson.data.dto.recipes.RecipeDto;
import com.tanderson.data.dto.components.StackableComponentDto;
import com.tanderson.log.ConsoleLogger;
import com.tanderson.systems.crafting.CraftingRecipe;
import com.tanderson.util.EnumTypes;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public class Item {
    private final String itemId;
    private String name;
    private String description;
    private final EnumTypes.ItemTypes type;
    private Map<Class<? extends ItemComponent>, ItemComponent> components = new HashMap<>();

    public Item(ItemDto dto) {
        this.itemId = dto.getItem_id();
        this.name = dto.getItem_name();
        this.description = dto.getItem_desc();
        this.type = parseItemType(dto.getItem_type());
        this.components = this.parseComponentsFromDTO(dto.getComponents());
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getItemId() {
        return itemId;
    }

    public EnumTypes.ItemTypes getType() {
        return type;
    }

    public <T extends ItemComponent> Optional<T> getComponent(Class<T> type) {
        return Optional.ofNullable(type.cast(components.get(type)));
    }

    public void addComponent(ItemComponent component) {
        components.put(component.getClass(), component);
    }

    public void removeComponent(ItemComponent component) {
        components.remove(component.getClass());
    }

    private Map<Class<? extends ItemComponent>, ItemComponent> parseComponentsFromDTO (List<ItemComponentDto> dtos) {
        Map<Class<? extends ItemComponent>, ItemComponent> components = new HashMap<>();

        for (ItemComponentDto dto : dtos) {
            if (dto instanceof StackableComponentDto) {
                components.put(StackableComponent.class, ItemComponentFactory.createFromDTO(dto));
                ConsoleLogger.debug("Adding stackable component for item " + this.itemId + ": " + this.name);
            }

            if (dto instanceof EquippableComponentDto) {
                components.put(EquippableComponent.class, ItemComponentFactory.createFromDTO(dto));
                ConsoleLogger.debug("Adding equippable component for item " + this.itemId + ": " + this.name);
            }

            if (dto instanceof RecipeDto) {
                components.put(RecipeComponent.class, ItemComponentFactory.createFromDTO(dto));
                ConsoleLogger.debug("Adding recipe component for item " + this.itemId + ": " + this.name);
            }
        }

        return components;
    }

    public boolean hasComponent(Class<? extends ItemComponent> type) {
        return components.containsKey(type);
    }

    public boolean isCraftable() {
        return components.containsKey(RecipeComponent.class);
    }

    public boolean isStackable() {
        return components.containsKey(StackableComponent.class);
    }

    public boolean isEquippable() {
        return components.containsKey(EquippableComponent.class);
    }

    public EnumTypes.ItemTypes parseItemType(String item_type) {
        return switch (item_type) {
            case "CURRENCY" -> EnumTypes.ItemTypes.CURRENCY;
            case "RAW_MATERIAL" -> EnumTypes.ItemTypes.RAW_MATERIAL;
            case "PROCESSED_MATERIAL" -> EnumTypes.ItemTypes.PROCESSED_MATERIAL;
            case "EQUIPPABLE" -> EnumTypes.ItemTypes.EQUIPPABLE;
            case "QUEST_ITEM" -> EnumTypes.ItemTypes.QUEST_ITEM;
            case "GENERIC" -> EnumTypes.ItemTypes.GENERIC;
            default -> EnumTypes.ItemTypes.UNASSIGNED;
        };
    }

    public CraftingRecipe getRecipe() {
        return this.getComponent(RecipeComponent.class)
                .map(RecipeComponent::getRecipe)
                .orElseThrow(() -> new IllegalStateException(
                        "Item " + itemId + " does not have a recipe component"
                ));
    }

    public int getMaxStackSize() {
        return this.getComponent(StackableComponent.class)
                .map(StackableComponent::getMaxStack)
                .orElse(1);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Item item = (Item) obj;
        return itemId.equals(item.itemId);
    }

    @Override
    public int hashCode() {
        return itemId.hashCode();
    }
}
