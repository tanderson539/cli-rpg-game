package com.tanderson.systems.rds;

import com.tanderson.data.dto.tables.Table_TableDropDto;

public class RDSTableDrop extends RDSDrop {
    private final String tableId;

    public RDSTableDrop(String tableId) {
        this.tableId = tableId;
    }

    public RDSTableDrop(Table_TableDropDto table) {
        this.tableId = table.getTable_id();
    }

    public String getTableId() {
        return tableId;
    }
}
