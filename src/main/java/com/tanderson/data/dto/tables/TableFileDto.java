package com.tanderson.data.dto.tables;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

public class TableFileDto {
    @JsonProperty("drop_tables")
    private List<TableDto> tables;

    public List<TableDto> getTables() {
        return tables;
    }
}
