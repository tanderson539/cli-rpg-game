package com.tanderson.items.components;

import com.tanderson.items.ItemComponent;
import com.tanderson.items.components.DTOs.EquippableComponentDto;
import com.tanderson.items.components.DTOs.ItemComponentDto;
import com.tanderson.items.components.DTOs.RecipeComponentDto;
import com.tanderson.items.components.DTOs.StackableComponentDto;

public class ItemComponentFactory {

    public static ItemComponent createFromDTO(ItemComponentDto dto) {
        if (dto instanceof StackableComponentDto stackableDTO) {
            return new StackableComponent(stackableDTO.getMaxStack());
        }

        if (dto instanceof RecipeComponentDto recipeDto) {
            return new RecipeComponent(
                    recipeDto.getIngredients(),
                    Integer.parseInt(recipeDto.getProduces()),
                    recipeDto.getCraftTimeSeconds(),
                    recipeDto.getExperienceGained(),
                    recipeDto.getRequiredSkillLevel()
            );
        }

        if (dto instanceof EquippableComponentDto equippableDTO) {
            return new EquippableComponent(equippableDTO.getSlot());
        }

        throw new IllegalArgumentException("No factory mapping for DTO type: " + dto.getClass().getSimpleName());
    }
}
