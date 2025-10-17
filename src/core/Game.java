
//    private void gameLoop() {
//        while (true) {
//            if (StdDraw.hasNextKeyTyped()) {
//                char c = StdDraw.nextKeyTyped();

//                else if ((c == 'q' || c == 'Q') && colonPressedBefore) {
//                    new Save(seedLong, new int[]{avatarX, avatarY}, lightsOn);
//                    System.exit(0);
//                }
//                else {
//                    colonPressedBefore = false;
//
//                    int newX = avatarX, newY = avatarY;
//                    switch (Character.toLowerCase(c)) {
//                        case 'w' -> newY++;
//                        case 'a' -> newX--;
//                        case 's' -> newY--;
//                        case 'd' -> newX++;
//                        // note: we no longer quit on 'q' here
//                        default  -> { /* ignore everything else */ }
//                    }
//
//                    // Bounds check + wall check
//                    if (newX >= 0 && newX < WIDTH && newY >= 0 && newY < HEIGHT) {
//                        int[] target = movement.move(
//                                new int[]{avatarX, avatarY},
//                                new int[]{newX, newY}
//                        );
//                        if (target[0] != avatarX || target[1] != avatarY) {
//                            // Restore the old tile we stepped off
//                            avatarY = newY;
//                            // Draw the avatar
//                            world[avatarX][avatarY] = avatarTile;
//                        }
//                    }
//                }
//            }

package core;

import edu.princeton.cs.algs4.StdDraw;
import edu.princeton.cs.algs4.In;
import tileengine.TERenderer;
import tileengine.TETile;
import tileengine.Tileset;

import java.awt.Color;
import java.awt.Font;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.ArrayDeque;
import java.util.Queue;


public class Game {
    private boolean colonPressedBefore = false;
    private long seedLong;
    private boolean lightsOn = false;
    private static final int SIGHT_RADIUS = 5;
    private boolean losEnabled = false;
    public static final int WIDTH  = 80;
    public static final int HEIGHT = 30;
    private TERenderer ter;
    private TETile[][] world;
    private Movement movement;
    private int avatarX, avatarY;
    private TETile lastTile;
    private final TETile avatarTile = new TETile('@', Color.BLUE, Color.BLACK, "avatar", 0);
    String light;

    public void newGame(Random rand, long seed) {
        this.seedLong = seed;
        this.ter = new TERenderer();
        ter.initialize(WIDTH, HEIGHT);
        World w = new World(rand);
        world = w.grid;
        boolean audiotoggle = false;
        int numTiles = 0;

        outer: //
        for (int y = 0; y < HEIGHT; y++) {
            for (int x = 0; x < WIDTH; x++) {
                if (world[x][y].description().equals("floor")) {
                    avatarX = x;
                    avatarY = y;
                    break outer;
                }
            }
        }


        lastTile = world[avatarX][avatarY];
        world[avatarX][avatarY] = avatarTile;
        movement = new Movement(w);
        ter.renderFrame(world);
        gameLoop();
    }

    private void saveGame() {
        try (FileWriter writer = new FileWriter("save.txt")) {
            writer.write(Long.toString(seedLong));
            writer.write("\n");
            writer.write(avatarX + "," + avatarY);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void loadGame() {
        In in = new In("save.txt");
        long savedSeed = Long.parseLong(in.readLine());
        String[] parts   = in.readLine().split(",");
        int savedX       = Integer.parseInt(parts[0]);
        int savedY       = Integer.parseInt(parts[1]);
//        lightsOn = lights(true);
        light = null;
        this.seedLong = savedSeed;


        Random rand = new Random(savedSeed);
        ter = new TERenderer();
        ter.initialize(WIDTH, HEIGHT);
        World w = new World(rand);        // go back make deterministic
        world = w.grid;
        movement = new Movement(w);

        //place avatar
        avatarX = savedX;
        avatarY = savedY;
        lastTile = world[avatarX][avatarY];
        world[avatarX][avatarY] = avatarTile;

        ter.renderFrame(world);
        gameLoop();
    }

    private void gameLoop() {
        StdDraw.enableDoubleBuffering();
        while (true) {
            if (StdDraw.hasNextKeyTyped()) {
                char c = StdDraw.nextKeyTyped();
                if (c == 'o' || c == 'O') {
                    losEnabled = !losEnabled;
                    colonPressedBefore = false;
                    continue;
                }

                if (c == ':') {
                    colonPressedBefore = true;
                }
                else if ((c == 'q' || c == 'Q') && colonPressedBefore) {
                    saveGame();
                    System.exit(0);
                }
                //otherwise
                else {
                    colonPressedBefore = false;
                    int newX = avatarX, newY = avatarY;
                    switch (Character.toLowerCase(c)) {
                        case 'w' -> newY++;
                        case 'a' -> newX--;
                        case 's' -> newY--;
                        case 'd' -> newX++;
                        default  -> {}
                    }



                    if (newX >= 0 && newX < WIDTH
                            && newY >= 0 && newY < HEIGHT) {
                        int[] t = movement.move(
                                new int[]{avatarX, avatarY},
                                new int[]{newX, newY}
                        );
                        if (t[0] != avatarX || t[1] != avatarY) {
                            world[avatarX][avatarY] = lastTile;
                            lastTile = world[newX][newY];
                            avatarX = newX;
                            avatarY = newY;
                            world[avatarX][avatarY] = avatarTile;
                        }
                    }
                }
            }

            TETile[][] view = new TETile[WIDTH][HEIGHT];
            for (int x = 0; x < WIDTH; x++) {
                for (int y = 0; y < HEIGHT; y++) {
                    if (!losEnabled || inLineOfSight(x, y)) {
                        view[x][y] = world[x][y];
                    } else {
                        view[x][y] = Tileset.NOTHING;
                    }
                }
            }
            ter.renderFrame(view);
            int mx = (int) StdDraw.mouseX();
            int my = (int) StdDraw.mouseY();
            String desc = "";
            if (mx >= 0 && mx < WIDTH && my >= 0 && my < HEIGHT) {
                desc = view[mx][my].description();
            }
            StdDraw.setFont(new Font("Arial", Font.PLAIN, 16));
            StdDraw.setPenColor(StdDraw.RED);
            StdDraw.textLeft(1, HEIGHT - 1, "Tile: " + desc);
            // to prevent buff
            StdDraw.show();
            StdDraw.pause(20);
        }
    }


//


    private List<int[]> bresenhamLine(int x0, int y0, int x1, int y1) {
        List<int[]> points = new ArrayList<>();
        int dx = Math.abs(x1 - x0);
        int sx = x0 < x1 ? 1 : -1;
        int dy = -Math.abs(y1 - y0);
        int sy = y0 < y1 ? 1 : -1;
        int err = dx + dy;
        while (true) {
            points.add(new int[]{x0, y0});
            if (x0 == x1 && y0 == y1) break;
            int e2 = 2 * err;
            if (e2 >= dy) {
                err += dy; x0 += sx;
            }
            if (e2 <= dx) {
                err += dx; y0 += sy;
            }
        }
        return points;
    }

    private boolean inLineOfSight(int x, int y) {
        int dx = x - avatarX, dy = y - avatarY;
        if (dx*dx + dy*dy > SIGHT_RADIUS*SIGHT_RADIUS) {
            return false;
        }
        for (int[] p : bresenhamLine(avatarX, avatarY, x, y)) {
            // skip the first point since it's the avatar tille
            if ((p[0] != x || p[1] != y)
                    && world[p[0]][p[1]].description().equals("wall")) {
                return false;
            }
        }
        return true;
    }











}
