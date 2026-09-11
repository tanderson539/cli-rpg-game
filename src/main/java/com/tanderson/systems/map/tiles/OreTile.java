package com.tanderson.systems.map.tiles;

import com.tanderson.systems.map.MapTile;
import com.tanderson.systems.map.Point;

public class OreTile extends MapTile {

    public OreTile(Point point) {
        super(point, 'o', true);
    }

    public OreTile() {
        super('o', true);
    }
}
