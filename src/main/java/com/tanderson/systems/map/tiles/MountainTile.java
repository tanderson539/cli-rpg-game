package com.tanderson.systems.map.tiles;

import com.tanderson.systems.map.MapTile;
import com.tanderson.systems.map.Point;

public class MountainTile extends MapTile {

    public MountainTile(Point point) {
        super(point, '^', false);
    }

    public MountainTile() {
        super('^', false);
    }
}
