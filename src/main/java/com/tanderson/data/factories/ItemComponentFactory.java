package com.tanderson.data.factories;

import com.tanderson.data.dto.components.EquippableComponentDto;
import com.tanderson.data.dto.components.ItemComponentDto;
import com.tanderson.data.dto.recipes.RecipeDto;
import com.tanderson.data.dto.components.StackableComponentDto;
import com.tanderson.items.components.EquippableComponent;
import com.tanderson.items.components.ItemComponent;
import com.tanderson.items.components.RecipeComponent;
import com.tanderson.items.components.StackableComponent;

public class ItemComponentFactory {

    public static ItemComponent createFromDTO(ItemComponentDto dto) {
        if (dto instanceof StackableComponentDto stackableDTO) {
            return new StackableComponent(stackableDTO.getMaxStack());
        }

        if (dto instanceof RecipeDto recipeDto) {
            return new RecipeComponent(recipeDto);
        }

        if (dto instanceof EquippableComponentDto equippableDTO) {
            return new EquippableComponent(equippableDTO.getSlot());
        }

        throw new IllegalArgumentException("No factory mapping for DTO type: " + dto.getClass().getSimpleName());
    }
}
