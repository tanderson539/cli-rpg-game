package com.tanderson.systems.rds;

import com.tanderson.data.dto.tables.TableEntryDto;
import com.tanderson.data.dto.tables.Table_ItemDropDto;
import com.tanderson.data.dto.tables.Table_TableDropDto;

public class RDSEntry {

    private double probability;

    private boolean isUnique;

    private boolean isEnabled;

    private boolean dropsAlways;

    private RDSDrop drop;

    public RDSEntry(TableEntryDto entry) {
        this.probability = entry.getProbability();
        this.isUnique = entry.is_unique();
        this.isEnabled = entry.is_enabled();
        this.dropsAlways = entry.always_drops();

        if (entry.getDrop() instanceof Table_ItemDropDto) {
            this.drop = new RDSItemDrop((Table_ItemDropDto) entry.getDrop());
        } else if (entry.getDrop() instanceof Table_TableDropDto) {
            this.drop = new RDSTableDrop((Table_TableDropDto) entry.getDrop());
        }
    }

    public boolean isNull() {
        return this.drop == null;
    }

    public double getProbability() {
        return probability;
    }

    public boolean isUnique() {
        return isUnique;
    }

    public boolean isEnabled() {
        return isEnabled;
    }

    public boolean dropsAlways() {
        return dropsAlways;
    }

    public RDSDrop getDrop() {
        return drop;
    }
}
