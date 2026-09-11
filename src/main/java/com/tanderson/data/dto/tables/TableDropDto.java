package com.tanderson.data.dto.tables;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import com.tanderson.data.dto.components.StackableComponentDto;

@JsonTypeInfo(
        use = JsonTypeInfo.Id.NAME,
        include = JsonTypeInfo.As.EXISTING_PROPERTY,
        property = "drop_type",
        visible = true
)
@JsonSubTypes({
        @JsonSubTypes.Type(value = Table_ItemDropDto.class, name = "ITEM"),
        @JsonSubTypes.Type(value = Table_TableDropDto.class, name = "TABLE")
})
public class TableDropDto {

    @JsonProperty("drop_type")
    private String drop_type;

    public String getDrop_type() {
        return drop_type;
    }
}
