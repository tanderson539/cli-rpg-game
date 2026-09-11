package com.tanderson.systems.map.tiles;

import com.tanderson.systems.map.MapTile;
import com.tanderson.systems.map.Point;

public class GrassTile extends MapTile {

    public GrassTile(Point point) {
        super(point, '"', false);
    }

    public GrassTile() {
        super('"', true);
    }
}
