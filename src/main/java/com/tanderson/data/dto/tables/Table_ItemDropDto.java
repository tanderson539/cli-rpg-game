package com.tanderson.data.dto.tables;

import com.fasterxml.jackson.annotation.JsonProperty;

public class Table_ItemDropDto extends TableDropDto {

    @JsonProperty("item_id")
    private String item_id;

    @JsonProperty("max_drop")
    private int max_drop;

    @JsonProperty("min_drop")
    private int min_drop;

    public String getItem_id() {
        return item_id;
    }

    public int getMax_drop() {
        return max_drop;
    }

    public int getMin_drop() {
        return min_drop;
    }
}
