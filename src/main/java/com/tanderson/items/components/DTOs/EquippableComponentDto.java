package com.tanderson.items.components.DTOs;

import com.fasterxml.jackson.annotation.JsonProperty;

public class EquippableComponentDto extends ItemComponentDto {

    @JsonProperty("slot")
    private String slot;

    public String getSlot() {
        return slot;
    }
}
