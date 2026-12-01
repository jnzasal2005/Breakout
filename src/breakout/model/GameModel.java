package breakout.model;

import java.util.ArrayList;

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
        this.paddle = new Paddle(350, 545, 8);

        //create the ball
        this.ball = new Ball(392, 529, 0, 0);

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

        for (int r = 0; r < 5; r++) {
            for (int c = 0; c < 8; c++) {

                double x = 39 + c * 91;
                double y = 60 + r * 31;

                Brick brick = new Brick(x, y, 85, 25);
                bricks.add(brick);
            }
        }
    }

    // getters and setters
    public Ball getBall() {
        return ball;
    }

    public void setBall(Ball ball) {
        this.ball = ball;
    }

    public Paddle getPaddle() {
        return paddle;
    }

    public void setPaddle(Paddle paddle) {
        this.paddle = paddle;
    }

    public ArrayList<Brick> getBricks() {
        return bricks;
    }

    public void setBricks(ArrayList<Brick> bricks) {
        this.bricks = bricks;
    }

    public Player getPlayer() {
        return player;
    }

    public void setPlayer(Player player) {
        this.player = player;
    }

    public GameState getGameState() {
        return gameState;
    }

    public void setGameState(GameState gameState) {
        this.gameState = gameState;
    }
}
