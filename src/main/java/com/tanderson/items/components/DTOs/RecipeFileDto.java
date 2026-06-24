package com.tanderson.items.components.DTOs;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

public class RecipeFileDto {
    @JsonProperty("recipes")
    private List<RecipeComponentDto> recipes;

    public List<RecipeComponentDto> getRecipes() {
        return recipes;
    }
}
