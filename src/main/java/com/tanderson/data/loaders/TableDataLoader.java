package com.tanderson.data.loaders;

import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.tanderson.data.dto.tables.TableDto;
import com.tanderson.data.dto.tables.TableFileDto;

import java.io.File;
import java.io.IOException;
import java.util.List;

public class TableDataLoader {
    private final ObjectMapper objectMapper;

    public TableDataLoader() {
        this.objectMapper = new ObjectMapper();

        this.objectMapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, true);
    }

    public List<TableDto> loadTables(String filePath) throws IOException {
        TableFileDto fileDto = objectMapper.readValue(new File(filePath), TableFileDto.class);

        return fileDto.getTables();
    }
}
