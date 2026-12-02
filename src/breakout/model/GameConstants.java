package breakout.model;

import java.awt.Color;


public final class GameConstants {

    // window dimensions
    public static final int WINDOW_WIDTH = 800;
    public static final int WINDOW_HEIGHT = 600;

    // status bar
    public static final int STATUS_BAR_HEIGHT = 35;

    // paddle
    public static final int PADDLE_WIDTH = 100;
    public static final int PADDLE_HEIGHT = 15;
    public static final int PADDLE_X = 350;
    public static final int PADDLE_Y = 545;
    public static final int PADDLE_SPEED = 8;

    // ball
    public static final int BALL_WIDTH = 16;
    public static final int BALL_HEIGHT = 16;
    public static final int BALL_X = 392;
    public static final int BALL_Y = 529;
    public static final int BALL_SPEED = 6;
    public static final double MAX_BOUNCE_ANGLE = 60.0;

    // bricks
    public static final int BRICK_ROWS = 5;
    public static final int BRICK_COLUMNS = 8;
    public static final int BRICK_WIDTH = 85;
    public static final int BRICK_HEIGHT = 25;
    public static final int BRICK_START_X = 39;
    public static final int BRICK_START_Y = 60;
    public static final int BRICK_GAP_X = 6;
    public static final int BRICK_GAP_Y = 6;
    public static final int BRICK_STEP_X = 91;
    public static final int BRICK_STEP_Y = 31;
    public static final int BRICK_SCORE = 100;

    // player
    public static final int INITIAL_LIVES = 3;

    // game loop
    public static final int TIMER_DELAY = 16;

    // status bar text positions
    public static final int SCORE_LABEL_X = 20;
    public static final int HIGH_SCORE_LABEL_X = 320;
    public static final int LIVES_LABEL_X = 650;
    public static final int STATUS_LABEL_Y = 25;


    // game colors
    public static final Color BALL_COLOR = new Color(48, 25, 85);
    public static final Color PADDLE_COLOR = new Color(139, 69, 19);

    public static final Color STATUS_BAR_COLOR = Color.LIGHT_GRAY;
    public static final Color STATUS_BAR_BORDER_COLOR = Color.BLACK;

    private static final Color[] BRICK_ROW_COLORS = {
        Color.RED,
        Color.ORANGE,
        Color.YELLOW,
        Color.GREEN,
        Color.CYAN
    };

    public static Color getBrickRowColor(int row) {
        return BRICK_ROW_COLORS[row];
    }

    public static final Color TEXT_COLOR = Color.BLACK;

    private GameConstants() {
    }
}