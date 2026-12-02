package breakout.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class GameModel {

    // attributes
    private Ball ball;
    private Paddle paddle;
    private ArrayList<Brick> bricks;
    private Player player;
    private GameState gameState;

    // constructor
    public GameModel() {
    
        //create the paddle
        this.paddle = new Paddle(
            GameConstants.PADDLE_X,
            GameConstants.PADDLE_Y,
            GameConstants.PADDLE_SPEED
        );

        //create the ball
        this.ball = new Ball(GameConstants.BALL_X,GameConstants.BALL_Y, 0, 0);

        //create the player
        this.player = new Player();

        // Create 40 bricks
        initializeBricks();

        //set the initial game state
        this.gameState = GameState.READY;
    }



    //initialize the bricks
    private void initializeBricks() {

        bricks = new ArrayList<>();

        for (int r = 0; r < GameConstants.BRICK_ROWS; r++) {
            for (int c = 0; c < GameConstants.BRICK_COLUMNS; c++) {

                double x = GameConstants.BRICK_START_X + c * GameConstants.BRICK_STEP_X;

                double y = GameConstants.BRICK_START_Y + r * GameConstants.BRICK_STEP_Y;

                Brick brick = new Brick(x, y,GameConstants.BRICK_WIDTH,GameConstants.BRICK_HEIGHT);
                bricks.add(brick);
            }
        }
    }

    // getters and setters
    public Ball getBall() {
        return ball;
    }

    public Paddle getPaddle() {
        return paddle;
    }


    public List<Brick> getBricks() {
        return Collections.unmodifiableList(bricks);
    }


    public Player getPlayer() {
        return player;
    }



    public GameState getGameState() {
        return gameState;
    }


    public void setGameState(GameState gameState) {
        this.gameState = gameState;
}

}