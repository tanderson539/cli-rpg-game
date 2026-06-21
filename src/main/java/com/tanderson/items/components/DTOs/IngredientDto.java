package com.tanderson.items.components.DTOs;

import com.fasterxml.jackson.annotation.JsonProperty;

public class IngredientDto {

    @JsonProperty("item_id")
    private String item_id;

    @JsonProperty("amount")
    private int amount;

    @JsonProperty("consumed")
    private boolean isConsumed;

    public String getItem_id() {
        return item_id;
    }

    public int getAmount() {
        return amount;
    }

    public boolean isConsumed() {
        return isConsumed;
    }
}
