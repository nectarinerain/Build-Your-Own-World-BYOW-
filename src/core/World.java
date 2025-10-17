package core;


import tileengine.TERenderer;
import tileengine.TETile;
import tileengine.Tileset;
import java.util.List;
import java.util.ArrayList;

import java.util.Random;

import static core.Hallway.*;

public class World {
    public static int WIDTH = 80;
    public static int HEIGHT = 30;
    TETile[][] grid;
    Random random = new Random();
    TERenderer ter = new TERenderer();
    int totalArea = WIDTH * HEIGHT;
    int roomArea = 0;
    private int lastRoomCenterX;
    private int lastRoomCenterY;
    private Room lastRoom = null;
    public List<Room> roomsList = new ArrayList<>();
    Random randSeed;


    public World(Random randSeed) {
        this.random = randSeed;
        grid = new TETile[WIDTH][HEIGHT];
        // Fill grid with NOTHING tiles.
        for (int i = 0; i < WIDTH; i++) {
            for (int j = 0; j < HEIGHT; j++) {
                grid[i][j] = Tileset.NOTHING;
            }
        }


        for (int i = 0; i < 400; i++) {
            int x = random.nextInt(2, (WIDTH - 2));
            int y = random.nextInt(2, (HEIGHT - 2));
            Room room = new Room(x, y, grid, randSeed);
            totalArea = room.roomArea;
            int cx = room.getCenterX();
            int cy = room.getCenterY();
            if (room.centerX != 0) {
                roomsList.add(room);
            }

        }
        generateHallwaysOrderX(roomsList, grid);
//        generateHallwaysEuclidean(roomsList, grid);
//        generateHallwaysOrderY(roomsList, grid);
    }


}
