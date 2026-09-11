package com.tanderson.data.dto.components;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import com.tanderson.data.dto.recipes.RecipeDto;

@JsonTypeInfo(
        use = JsonTypeInfo.Id.NAME,
        include = JsonTypeInfo.As.EXISTING_PROPERTY,
        property = "component_id",
        visible = true
)
@JsonSubTypes({
        @JsonSubTypes.Type(value = StackableComponentDto.class, name = "stackable"),
        @JsonSubTypes.Type(value = RecipeDto.class, name = "recipe"),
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
