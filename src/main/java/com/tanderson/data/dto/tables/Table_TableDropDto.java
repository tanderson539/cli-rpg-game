package com.tanderson.data.dto.tables;

import com.fasterxml.jackson.annotation.JsonProperty;

public class Table_TableDropDto extends TableDropDto {
    @JsonProperty("table_id")
    private String table_id;

    public String getTable_id() {
        return table_id;
    }
}
