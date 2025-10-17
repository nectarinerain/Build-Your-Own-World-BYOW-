package core;

import edu.princeton.cs.algs4.StdDraw;
import java.awt.Font;
import java.util.Random;

public class Menu {
    private static final int WIDTH  = 80;
    private static final int HEIGHT = 30;
    boolean audiotoggle = false;

    // I chose the regions wehre I would could have click for different buttons based on repeated trial and error
    private static final double MID_X = WIDTH / 2.0;
    private static final double NEW_Y = HEIGHT * 0.55;
    private static final double LOAD_Y= HEIGHT * 0.45;
    private static final double QUIT_Y= HEIGHT * 0.35;
    private static final double CLICK_WIDTH = 20;
    private static final double CLICK_HEIGHT= 6;

    public void startMenu() {
        StdDraw.clear(StdDraw.BLACK);
        StdDraw.setCanvasSize(WIDTH * 16, HEIGHT * 16);
        StdDraw.setXscale(0, WIDTH);
        StdDraw.setYscale(0, HEIGHT);
        drawMainScreen();
        StdDraw.show();

        while (true) {
            // Keyboard
            if (StdDraw.hasNextKeyTyped()) {
                char c = Character.toLowerCase(StdDraw.nextKeyTyped());
                if (c == 'n') {
                    seedMenu();
                    return;
                } else if (c == 'l') {
                    new Game().loadGame();
                    return;
                } else if (c == 'q') {
                    System.exit(0);
                }
            }

            // Mouse input
            if (StdDraw.isMousePressed()) {
                double mx = StdDraw.mouseX();
                double my = StdDraw.mouseY();
                // If clicks in game region
                if (mx > MID_X - CLICK_WIDTH/2 && mx < MID_X + CLICK_WIDTH/2 && my > LOAD_Y - CLICK_HEIGHT/2 && my < LOAD_Y + CLICK_HEIGHT/2) {
                    audiotoggle = true;
                    new Game().loadGame();
                    return;
                }
                // If click in MID_X region
                if (mx > MID_X - CLICK_WIDTH/2 && mx < MID_X + CLICK_WIDTH/2 && my > NEW_Y - CLICK_HEIGHT/2 && my < NEW_Y + CLICK_HEIGHT/2) {
                    audiotoggle = true;
                    seedMenu();
                    return;
                }
                // Quit region
                if (mx > MID_X - CLICK_WIDTH/2 && mx < MID_X + CLICK_WIDTH/2 && my > QUIT_Y - CLICK_HEIGHT/2 && my < QUIT_Y + CLICK_HEIGHT/2) {
                    audiotoggle = false;
                    System.exit(0);
                }
            }
        }
    }

    private void drawMainScreen() {
        StdDraw.clear(StdDraw.BLACK);
        StdDraw.setPenColor(StdDraw.WHITE);
        StdDraw.setFont(new Font("Arial", Font.BOLD, 32));
        StdDraw.text(WIDTH / 2.0, HEIGHT * 0.75, "CS 61B: The Game");

        StdDraw.setFont(new Font("Arial", Font.PLAIN, 24));
        StdDraw.text(MID_X, NEW_Y,  "(N) New Game");
        StdDraw.text(MID_X, LOAD_Y, "(L) Load Game");
        StdDraw.text(MID_X, QUIT_Y, "(Q) Quit Game");
    }

    private void seedMenu() {
        StdDraw.clear(StdDraw.BLACK);
        StdDraw.setPenColor(StdDraw.WHITE);
        StdDraw.setFont(new Font("Arial", Font.PLAIN, 24));
        StdDraw.text(WIDTH / 2.0, HEIGHT * 0.75, "Enter seed, then press S to start:");
        StringBuilder seedBuilder = new StringBuilder();
        StdDraw.show();

        while (true) {
            if (!StdDraw.hasNextKeyTyped()) {
                StdDraw.pause(20);
                continue;
            }
            char c = StdDraw.nextKeyTyped();
            if (Character.isDigit(c)) {
                seedBuilder.append(c);
            } else if (c == 's' || c == 'S') {
                if (seedBuilder.length() > 0) {
                    long seed = Long.parseLong(seedBuilder.toString());
                    new Game().newGame(new Random(seed), seed);
                    return;
                }
            }

            StdDraw.clear(StdDraw.BLACK);
            StdDraw.setPenColor(StdDraw.WHITE);
            StdDraw.setFont(new Font("Arial", Font.PLAIN, 24));
            StdDraw.text(WIDTH / 2.0, HEIGHT * 0.75,
                    "Enter seed, then press S to start:");
            StdDraw.text(WIDTH / 2.0, HEIGHT * 0.65,
                    seedBuilder.toString());
            StdDraw.show();
        }
    }








}