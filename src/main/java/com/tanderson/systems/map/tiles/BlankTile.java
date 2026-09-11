package com.tanderson.systems.map.tiles;

import com.tanderson.systems.map.MapTile;
import com.tanderson.systems.map.Point;

public class BlankTile extends MapTile {

    public BlankTile(Point point) {
        super(point, ' ', true);
    }

    public BlankTile() {
        super(' ', true);
    }
}
