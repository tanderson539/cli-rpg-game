package com.tanderson.data.dto.recipes;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

public class RecipeFileDto {
    @JsonProperty("recipes")
    private List<RecipeDto> recipes;

    public List<RecipeDto> getRecipes() {
        return recipes;
    }
}
