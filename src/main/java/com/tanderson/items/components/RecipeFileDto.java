package com.tanderson.items.components;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.tanderson.items.components.DTOs.RecipeComponentDto;

import java.util.List;

public class RecipeFileDto {
    @JsonProperty("recipes")
    private List<RecipeComponentDto> recipes;

    public List<RecipeComponentDto> getRecipes() {
        return recipes;
    }
}
