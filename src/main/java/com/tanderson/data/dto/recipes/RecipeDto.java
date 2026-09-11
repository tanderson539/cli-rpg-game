package com.tanderson.data.dto.recipes;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.tanderson.data.dto.components.IngredientDto;
import com.tanderson.data.dto.components.ItemComponentDto;

import java.util.List;

public class RecipeDto extends ItemComponentDto {

    @JsonProperty("item_id")
    private String itemId;

    @JsonProperty("recipe_id")
    private String recipeId;

    @JsonProperty("produces")
    private int produces;

    @JsonProperty("crafting_station")
    private String craftingStation;

    @JsonProperty("ingredients")
    private List<IngredientDto> ingredients;

    @JsonProperty("crafting_time")
    private int craftTimeSeconds;

    @JsonProperty("required_skill_level")
    private int requiredSkillLevel;

    @JsonProperty("experience_gained")
    private int experienceGained;

    public String getCraftingStation() { return craftingStation; }
    public List<IngredientDto> getIngredients() { return ingredients; }
    public int getCraftTimeSeconds() { return craftTimeSeconds; }
    public String getItemId() {
        return itemId;
    }
    public int getProduces() {
        return produces;
    }
    public int getExperienceGained() {
        return experienceGained;
    }
    public int getRequiredSkillLevel() { return requiredSkillLevel; }
    public String getRecipeId() { return recipeId; }

}
