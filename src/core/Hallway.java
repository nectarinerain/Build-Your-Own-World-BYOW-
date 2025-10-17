package core;

import tileengine.TETile;
import tileengine.Tileset;
import java.util.Comparator;
import java.util.List;

public class Hallway {


public static void drawHorizontal(int x0, int x1, int y, TETile[][] grid) {
    int start = Math.min(x0, x1), end = Math.max(x0, x1);
    for (int x = start; x <= end; x++) {
        grid[x][y] = Tileset.FLOOR;
        if (y + 1 < grid[0].length && grid[x][y + 1] != Tileset.FLOOR) {
            grid[x][y + 1] = Tileset.WALL;
        }
        if (y - 1 >= 0 && grid[x][y - 1] != Tileset.FLOOR) {
            grid[x][y - 1] = Tileset.WALL;
        }
    }
}

    public static void drawVertical(int x, int y0, int y1, TETile[][] grid) {
        int start = Math.min(y0, y1), end = Math.max(y0, y1);
        for (int y = start; y <= end; y++) {
            grid[x][y] = Tileset.FLOOR;
            if (x - 1 >= 0 && grid[x - 1][y] != Tileset.FLOOR) {
                grid[x - 1][y] = Tileset.WALL;
            }
            if (x + 1 < grid.length && grid[x + 1][y] != Tileset.FLOOR) {
                grid[x + 1][y] = Tileset.WALL;
            }
        }
    }


    public static void connect(int xA, int yA, int xB, int yB, TETile[][] grid) {
        // Draw horizontal hallway from (xA, yA) to (xB, yA)
        drawHorizontal(xA, xB, yA, grid);
        // Draw vertical hallway from (xB, yA) to (xB, yB)
        drawVertical(xB, yA, yB, grid);
    }
    public static void generateHallway(Room roomA, Room closest, TETile[][] grid){
        Hallway.connect(
                roomA.centerX,
                roomA.centerY,
                closest.centerX,
                closest.centerY,
                grid
        );
    }


    public static void generateHallwaysEuclidean(List<Room> roomsList, TETile[][] grid) {
        for (int i = 0; i < roomsList.size(); i++) {
            Room closest = null;
            double closestDist = Double.MAX_VALUE;
            for (int j = 0; j <roomsList.size(); j++) {
                if (i != j) {
                        if (closestDist > roomDistance(roomsList.get(i), roomsList.get(j))) {
                            closestDist = roomDistance(roomsList.get(i), roomsList.get(j));
                            closest = roomsList.get(j);
                    }
                }
            }
            generateHallway(roomsList.get(i), closest, grid);
        }
    }

    public static void sortRoomsByCenterX(List<Room> roomsList) {
        // Sorts the list in-place so that rooms are ordered by their centerX ascending
        roomsList.sort(Comparator.comparingInt(r -> r.centerX));
    }

    public static void sortRoomsByCenterY(List<Room> roomsList) {
        roomsList.sort(Comparator.comparingInt((Room r) -> r.centerY));//.thenComparingInt(r -> r.centerX));
    }

    public static void generateHallwaysOrderX(List<Room> roomsList, TETile[][] grid) {
        sortRoomsByCenterX(roomsList);
        for (int i = 0; i < roomsList.size() - 1; i++) {
            Room a = roomsList.get(i);
            Room b = roomsList.get(i + 1);
            generateHallwayMoreL(a, b, grid);
        }
    }

    public static void generateHallwaysOrderY(List<Room> roomsList, TETile[][] grid) {
        sortRoomsByCenterY(roomsList);
        for (int i = 0; i < roomsList.size() - 1; i++) {
            Room a = roomsList.get(i);
            Room b = roomsList.get(i + 1);
            generateHallway(a, b, grid);
        }
    }


    public static void generateHallwayMoreL(Room roomA, Room closest, TETile[][] grid){
        // Check if the rooms are significantly different in both X and Y directions
        if (Math.abs(roomA.centerX - closest.centerX) > 4 && Math.abs(roomA.centerY - closest.centerY) > 4) {
            Hallway.connect(roomA.centerX, roomA.centerY, closest.centerX, roomA.centerY, grid); // Horizontal first
            Hallway.connect(closest.centerX, roomA.centerY, closest.centerX, closest.centerY, grid); // Vertical second
        } else {
            // If rooms are close, connect directly in a straight line (existing behavior)
            Hallway.connect(roomA.centerX, roomA.centerY, closest.centerX, closest.centerY, grid);
        }
    }



    public static double roomDistance(Room a, Room b) {
        double distX = a.centerX - b.centerX;
        double distY = a.centerY - b.centerY;
        return Math.sqrt(distX * distX + distY * distY);
    }






}
