package com.tanderson.items.components.DTOs;

import com.fasterxml.jackson.annotation.JsonProperty;

public class WeightComponentDto extends ItemComponentDto {

    @JsonProperty("weight")
    private double weight;

    @JsonProperty("volume")
    private double volume;

    public WeightComponentDto(double weight, double volume) {
        this.weight = weight;
        this.volume = volume;
    }

    public double getWeight() {
        return weight;
    }

    public void setWeight(double weight) {
        this.weight = weight;
    }

    public double getVolume() {
        return volume;
    }

    public void setVolume(double volume) {
        this.volume = volume;
    }
}
