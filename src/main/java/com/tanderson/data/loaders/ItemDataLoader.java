package com.tanderson.data.loaders;

import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.tanderson.data.dto.items.ItemDto;
import com.tanderson.data.dto.items.ItemFileDto;

import java.io.File;
import java.io.IOException;
import java.util.List;

public class ItemDataLoader {

    private final ObjectMapper objectMapper;

    public ItemDataLoader() {
        this.objectMapper = new ObjectMapper();

        this.objectMapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, true);
    }

    public List<ItemDto> loadItems(String filePath) throws IOException {
        ItemFileDto fileDto = objectMapper.readValue(new File(filePath),  ItemFileDto.class);

        return fileDto.getItems();
    }
}
