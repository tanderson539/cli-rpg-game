package com.tanderson.items;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.tanderson.items.components.ItemComponentDto;
import com.tanderson.util.EnumTypes;

import java.util.List;

/**
 * Serves as a bucket to hold JSON info about items for the Item Factory.
 */
public class ItemDto {

    @JsonProperty("item_id")
    private String item_id;

    @JsonProperty("item_type")
    private String item_type;

    @JsonProperty("item_name")
    private String item_name;

    @JsonProperty("item_description")
    private String item_desc;

    @JsonProperty("components")
    private List<ItemComponentDto> components;

    public ItemDto(String item_id, String item_type, String item_name, String item_desc, List<ItemComponentDto> components) {
        this.item_id = item_id;
        this.item_type = item_type;
        this.item_name = item_name;
        this.item_desc = item_desc;
        this.components = components;
    }

    public ItemDto() {
        //...Required by Jackson.
    }

    public String getItem_id() {
        return item_id;
    }

    public String getItem_type() {
        return item_type;
    }

    public String getItem_name() {
        return item_name;
    }


    public String getItem_desc() {
        return item_desc;
    }

    public List<ItemComponentDto> getComponents() {
        return components;
    }
}
