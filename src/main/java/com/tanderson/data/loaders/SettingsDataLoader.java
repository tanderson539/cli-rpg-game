package com.tanderson.data.loaders;

import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.tanderson.log.ConsoleLogger;
import com.tanderson.data.dto.settings.SettingsFileDto;

import java.io.File;
import java.io.IOException;

public class SettingsDataLoader {
    private final ObjectMapper objectMapper;
    private SettingsFileDto settings;

    public SettingsDataLoader() {
        this.objectMapper = new ObjectMapper();

        this.objectMapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, true);
    }

    public SettingsFileDto loadSettings (String filePath) throws IOException {
        try {
            this.settings = this.objectMapper.readValue(
                    new File(filePath),
                    SettingsFileDto.class
            );
        } catch (IOException e) {
            this.settings.defaults();
            ConsoleLogger.warn("Settings file not found, using defaults");
        }

        return this.settings;
    }

    public SettingsFileDto getSettings() {
        return this.settings;
    }
}
