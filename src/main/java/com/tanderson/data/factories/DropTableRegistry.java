package com.tanderson.data.factories;

import com.tanderson.data.dto.tables.TableDto;
import com.tanderson.data.loaders.TableDataLoader;
import com.tanderson.log.ConsoleLogger;
import com.tanderson.systems.rds.RDSTable;

import java.io.IOException;
import java.util.List;
import java.util.HashMap;

public class DropTableRegistry {
    private static final HashMap<String, RDSTable> dropTableRegistry = new HashMap<>();

    public static void initRegistry() {
        dropTableRegistry.clear();

        try {
            TableDataLoader loader = new TableDataLoader();
            List<TableDto> tables = loader.loadTables("src/main/resources/data/ore_table.json");

            ConsoleLogger.info("Found " + tables.size() + " drop tables to register.");

            for (TableDto dto : tables) {
                ConsoleLogger.trace("Registering table with ID: " + dto.getTable_id());

                RDSTable table = new RDSTable(dto);

                dropTableRegistry.put(dto.getTable_id(), table);
            }

        } catch (IOException e) {
            ConsoleLogger.error(e.getMessage());
        }
    }

    public static RDSTable getDropTable(String table_id) {
        return dropTableRegistry.get(table_id);
    }

}
