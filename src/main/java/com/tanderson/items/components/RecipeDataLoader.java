package com.tanderson.items.components;

import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.tanderson.items.ItemDto;
import com.tanderson.items.ItemFileDto;
import com.tanderson.items.components.DTOs.RecipeComponentDto;

import java.io.File;
import java.io.IOException;
import java.util.List;

public class RecipeDataLoader {
    private final ObjectMapper objectMapper;

    public RecipeDataLoader() {
        this.objectMapper = new ObjectMapper();

        this.objectMapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, true);
    }

    public List<RecipeComponentDto> loadRecipes(String filePath) throws IOException {
        RecipeFileDto fileDto = objectMapper.readValue(new File(filePath), RecipeFileDto.class);

        return fileDto.getRecipes();
    }
}
