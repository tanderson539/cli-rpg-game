package com.tanderson.data.dto.tables;

import com.fasterxml.jackson.annotation.JsonProperty;

public class TableEntryDto {

    @JsonProperty("probability")
    private double probability;

    @JsonProperty("is_unique")
    private boolean is_unique;

    @JsonProperty("is_enabled")
    private boolean is_enabled;

    @JsonProperty("always_drops")
    private boolean always_drops;

    @JsonProperty("drop")
    private TableDropDto drop;

    public double getProbability() {
        return probability;
    }

    public void setProbability(double probability) {
        this.probability = probability;
    }

    public boolean is_unique() {
        return is_unique;
    }

    public void setIs_unique(boolean is_unique) {
        this.is_unique = is_unique;
    }

    public boolean is_enabled() {
        return is_enabled;
    }

    public void set_enabled(boolean is_enabled) {
        this.is_enabled = is_enabled;
    }

    public boolean always_drops() {
        return always_drops;
    }

    public void setAlways_drops(boolean always_drops) {
        this.always_drops = always_drops;
    }

    public TableDropDto getDrop() {
        return drop;
    }

    public void setDrop(TableDropDto drop) {
        this.drop = drop;
    }
}
