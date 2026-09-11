package com.tanderson;

import com.tanderson.data.factories.DropTableRegistry;
import com.tanderson.data.factories.ItemFactory;
import com.tanderson.items.ItemRecord;
import com.tanderson.systems.rds.RDSManager;
import com.tanderson.systems.rds.RDSRandom;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("RDS Tests")
public class RDSTests {

    private static RDSManager rds;

    @BeforeAll
    static void initAll(){
        rds = new RDSManager(new RDSRandom(1));
        ItemFactory.initFactory();
        DropTableRegistry.initRegistry();
    }

    @Test
    @DisplayName("can run an ore table and receive a predictable result")
    void testRDSOreTable() {

        ArrayList<ItemRecord> items = rds.runTable("ore_table");

        assertEquals("Coal Ore", items.getFirst().getItemName());
        assertEquals(1, items.getFirst().getQuantity());
    }

    @Test
    @DisplayName("verifies RDSRandom")
    void testRDSRandom() {
        assertEquals(3, rds.getRDSRandom().genInt(10));
        assertEquals(100, rds.getRDSRandom().genInt(10, 100));
        assertTrue(rds.getRDSRandom().genDouble() > 0 && rds.getRDSRandom().genDouble() < 1);
        assertTrue(rds.getRDSRandom().genDouble(20.0) > 0 && rds.getRDSRandom().genDouble(20.0) < 20.0);
    }
}
