package com.tanderson.items.components;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import com.tanderson.items.components.DTOs.EquippableComponentDto;
import com.tanderson.items.components.DTOs.RecipeComponentDto;
import com.tanderson.items.components.DTOs.StackableComponentDto;

@JsonTypeInfo(
        use = JsonTypeInfo.Id.NAME,
        include = JsonTypeInfo.As.EXISTING_PROPERTY,
        property = "component_id",
        visible = true
)
@JsonSubTypes({
        @JsonSubTypes.Type(value = StackableComponentDto.class, name = "stackable"),
        @JsonSubTypes.Type(value = RecipeComponentDto.class, name = "recipe"),
        //@JsonSubTypes.Type(value = DurabilityComponentDTO.class, name = "durability"),
        @JsonSubTypes.Type(value = EquippableComponentDto.class, name = "equippable")
})
public class ItemComponentDto {
    @JsonProperty("component_id")
    private String componentType;

    public ItemComponentDto() {}

    public String getComponentType() {
        return componentType;
    }
}
