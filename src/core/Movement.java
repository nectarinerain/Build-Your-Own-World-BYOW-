package core;

import tileengine.TETile;
import tileengine.Tileset;

public class Movement {
    private final TETile[][] world;

    public Movement(World w) {
        this.world = w.grid;
    }


    public int[] move(int[] BeginCords, int[] AfterCords) {
        TETile t = world[AfterCords[0]][AfterCords[1]];
        if (t == Tileset.WALL) {
            return BeginCords;
        } else {
            return AfterCords;
        }
    }




}
