package com.tanderson.data.dto.tables;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

public class TableDto {

    @JsonProperty("table_id")
    private String table_id;

    @JsonProperty("unique_drops")
    private int unique_drops;

    @JsonProperty("entries")
    private List<TableEntryDto> table_entries;

    public String getTable_id() {
        return table_id;
    }

    public int getUnique_drops() {
        return unique_drops;
    }

    public List<TableEntryDto> getTable_entries() {
        return table_entries;
    }
}
