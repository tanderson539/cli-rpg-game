package com.tanderson.systems.map.tiles;

import com.tanderson.systems.map.MapTile;
import com.tanderson.systems.map.Point;

public class WaterTile extends MapTile {

    public WaterTile(Point point) {
        super(point, '~', false);
    }

    public WaterTile() {
        super('~', true);
    }

}
