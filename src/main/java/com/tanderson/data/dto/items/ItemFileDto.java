package com.tanderson.data.dto.items;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

public class ItemFileDto {

    @JsonProperty("items")
    private List<ItemDto> items;

    public List<ItemDto> getItems() { return items; }
}
