package core;


import tileengine.TETile;
import tileengine.Tileset;
import java.util.Random;

public class Room {
    int roomArea = 0;
    public int centerX = 0;
    public int centerY = 0;
    public int x, y;
    int finalWidth = 0;
    int finalHeight = 0;
    boolean valid = false;

    public Room(int x, int y, TETile[][] grid, Random randSeed) {
        //Generate room
        Random random = randSeed;
        int possWidths;
        int possHeights;

        possWidths = 0;
        possHeights = 0;
        for (int i = 1; i <200000; i++) {
            possWidths = random.nextInt(4, (World.WIDTH / 3));
            possHeights = random.nextInt(5, (World.HEIGHT / 3));
            if ((x + possWidths < World.WIDTH) && (y + possHeights < World.HEIGHT)) {
                if ((checkOverlapping(x, y, possHeights, possWidths, grid))) {
                    finalWidth = possWidths;
                    finalHeight = possHeights;
                    this.x = x;
                    this.y = y;
                    this.finalWidth = possWidths;
                    this.finalHeight = possHeights;
                    centerX = x + finalWidth  / 2;
                    centerY = y + finalHeight / 2;
                    createRoom(x, y, finalHeight, finalWidth, grid);
                    break;
                }
            }
        }
    }


    public boolean checkOverlapping(int x, int y, int possHeights, int possWidths, TETile[][] grid) {
        for (int i = x-1; i < x + possWidths+1; i++) {
            for (int j = y-1; j < y + possHeights+1; j++) {
                if ((grid[i][j] == Tileset.WALL) || (grid[i][j] == Tileset.FLOOR)) {
                    return false;
                }
            }
        }
        return true;
    }

    public void createRoom(int x, int y, int possHeights, int possWidths, TETile[][] grid) {
        for (int i = x; i < x + possWidths; i++) {
            for (int j = y; j < y + possHeights; j++) {
                if ((i == x + possWidths - 1) || (j == y + possHeights - 1) || (j == y) || (i == x)) {
                    grid[i][j] = Tileset.WALL;
                    roomArea += 1;
                }
                else {
                    grid[i][j] = Tileset.FLOOR;
                    roomArea += 1;
                }
            }
        }


    }


    public int getCenterX() {
        System.out.println(centerX);
        return centerX; }


    public int getCenterY() {
        System.out.println(centerY);
        return centerY; }






}



