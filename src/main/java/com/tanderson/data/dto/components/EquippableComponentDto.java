package com.tanderson.data.dto.components;

import com.fasterxml.jackson.annotation.JsonProperty;

public class EquippableComponentDto extends ItemComponentDto {

    @JsonProperty("slot")
    private String slot;

    public String getSlot() {
        return slot;
    }
}
