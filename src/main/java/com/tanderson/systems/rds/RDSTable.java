package com.tanderson.systems.rds;

import com.tanderson.data.dto.tables.TableDto;
import com.tanderson.data.dto.tables.TableEntryDto;

import java.util.ArrayList;
import java.util.List;

public class RDSTable {
    private ArrayList<RDSEntry> table;

    private double totalProbability;

    private final String tableId;

    private final int totalDrops;

    private final RDSRandom rand;

    public RDSTable(TableDto table) {
        this.totalDrops = table.getUnique_drops();
        this.tableId = table.getTable_id();
        this.rand = new RDSRandom();
        this.setTableEntries(table.getTable_entries());
    }

    private void setTableEntries (List<TableEntryDto> table_entries) {
        ArrayList<RDSEntry> entries = new ArrayList<>();
        double totalProbability = 0;
        for (TableEntryDto entry : table_entries) {
            entries.add(new RDSEntry(entry));
            totalProbability += entry.getProbability();
        }

        this.table = entries;
        this.totalProbability = totalProbability;
    }

    public boolean add(RDSEntry entry) {
        this.totalProbability += entry.getProbability();
        return table.add(entry);
    }

    protected ArrayList<RDSEntry> getRollableEntries() {
        ArrayList<RDSEntry> rollableEntries = new ArrayList<>();

        for (RDSEntry entry : this.getTable()) {
            if(!entry.dropsAlways() && entry.isEnabled()){
                rollableEntries.add(entry);
            }
        }

        return rollableEntries;
    }

    protected ArrayList<RDSEntry> getEntriesMarkedAlways() {
        ArrayList<RDSEntry> rollableEntries = new ArrayList<>();

        for (RDSEntry entry : this.getTable()) {
            if(entry.dropsAlways() && entry.isEnabled()){
                rollableEntries.add(entry);
            }
        }

        return rollableEntries;
    }

    public ArrayList<RDSEntry> getTable() {
        return table;
    }

    public double getTotalProbability() {
        return totalProbability;
    }

    public void setTotalProbability(double totalProbability) {
        this.totalProbability = totalProbability;
    }

    public String getTableId() {
        return tableId;
    }

    public int getTotalDrops() {
        return totalDrops;
    }

    public RDSRandom getRand() {
        return rand;
    }
}
