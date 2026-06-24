package com.tanderson.items.components.DTOs;

import com.fasterxml.jackson.annotation.JsonProperty;

public class StackableComponentDto extends ItemComponentDto {
    @JsonProperty("max_stack")
    private int maxStack;

    public int getMaxStack() { return maxStack; }
}
