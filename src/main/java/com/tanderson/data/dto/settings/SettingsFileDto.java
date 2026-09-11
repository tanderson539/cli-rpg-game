package com.tanderson.data.dto.settings;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.tanderson.log.LogLevel;

public class SettingsFileDto {
    @JsonProperty("log_level")
    private LogLevel log_level;

    @JsonProperty("debug_mode")
    private boolean debug_mode;

    @JsonProperty("game_version")
    private String game_version;

    public void defaults() {
        this.log_level = LogLevel.INFO;
        this.debug_mode = false;
        this.game_version = "0.0.1";
    }

    public LogLevel getLog_level() {
        return log_level;
    }

    public boolean isDebug_mode() {
        return debug_mode;
    }

    public String getGame_version() {
        return game_version;
    }
}
