package com.tanderson.systems.rds;

import com.tanderson.data.factories.DropTableRegistry;
import com.tanderson.data.factories.ItemFactory;
import com.tanderson.items.Item;
import com.tanderson.items.ItemRecord;

import java.util.List;
import java.util.ArrayList;

public class RDSManager {

    private final RDSRandom rand;

    public RDSManager(RDSRandom rand) {
        this.rand = rand;
    }

    public ArrayList<ItemRecord> runTable(String tableId) {
        RDSTable dropTable = DropTableRegistry.getDropTable(tableId);

        if (dropTable == null) {
            throw new RuntimeException("Drop table " + tableId + " not found.");
        }

        int totalDrops = dropTable.getTotalDrops();

        ArrayList<ItemRecord> dropArr = new ArrayList<>();

        ArrayList<RDSEntry> entriesMarkedAlways = dropTable.getEntriesMarkedAlways();

        ArrayList<RDSEntry> currTable = new ArrayList<>(dropTable.getTable());
        double totalProb = currTable.stream().mapToDouble(RDSEntry::getProbability).sum();

        for (RDSEntry currItem : entriesMarkedAlways) {
            if (currItem.getDrop() instanceof RDSItemDrop drop) {

                dropArr.addAll(this.rollItemDrop(drop));

            } else if (currItem.getDrop() instanceof RDSTableDrop drop) {
                ArrayList<ItemRecord> subTableArr = this.runTable(drop.getTableId());

                dropArr.addAll(subTableArr);
            }
        }

        currTable = dropTable.getRollableEntries();

        totalDrops -= dropArr.size();

        if(totalDrops > 0){
            for(int i = 0; i < totalDrops; i++){
                totalProb = currTable.stream().mapToDouble(RDSEntry::getProbability).sum();

                ArrayList<ItemRecord> normalDrops = getNormalDrop(currTable, totalProb);

                dropArr.addAll(normalDrops);
            }
        }

        return dropArr;
    }

    private ArrayList<ItemRecord> getNormalDrop(ArrayList<RDSEntry> currTable, double probability) {
        double randHit = this.rand.genDouble(probability);
        double currVal = 0.0;

        ArrayList<ItemRecord> dropArr = new ArrayList<>();

        for (RDSEntry entry : currTable) {
            currVal += entry.getProbability();
            if (currVal > randHit) {
                if(entry.isUnique()){
                    currTable.remove(entry);
                }
                if (entry.getDrop() instanceof RDSItemDrop drop) {
                    dropArr.addAll(this.rollItemDrop(drop));
                    break;
                } else if (entry.getDrop() instanceof RDSTableDrop drop) {
                    ArrayList<ItemRecord> subTableArr = this.runTable(drop.getTableId());

                    dropArr.addAll(subTableArr);
                    break;
                } else if (entry.isNull()) {
                    break;
                } else {
                    throw new RuntimeException("Drop Table selected a type of entry that does not have a branch.");
                }
            }
        }

        return dropArr;
    }

    private List<ItemRecord> rollItemDrop(RDSItemDrop drop) {
        int amount = rand.genInt(drop.getDropAmountMin(), drop.getDropAmountMax());
        Item item = ItemFactory.createItem(drop.getItemId());

        if (item.isStackable()) {
            return List.of(new ItemRecord(item, amount));
        }

        List<ItemRecord> records = new ArrayList<>();
        for (int i = 0; i < amount; i++) {
            records.add(new ItemRecord(ItemFactory.createItem(drop.getItemId()), 1));
        }
        return records;
    }

    public RDSRandom getRDSRandom() {
        return this.rand;
    }
}
