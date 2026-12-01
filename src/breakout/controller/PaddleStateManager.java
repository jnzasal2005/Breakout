package breakout.controller;


import breakout.model.GameModel;
import breakout.model.Paddle;



public class PaddleStateManager {

    // attributes
    private GameModel gameModel;


    // constructor
    public PaddleStateManager(GameModel gameModel) {
        this.gameModel = gameModel;
    }


    // methods
    public void movePaddleLeft() {
        Paddle paddle = gameModel.getPaddle();

        paddle.setX(paddle.getX() - paddle.getSpeed());

        if (paddle.getX() < 0) {
            paddle.setX(0);
        }
    }


    public void movePaddleRight() {
        Paddle paddle = gameModel.getPaddle();

        paddle.setX(paddle.getX() + paddle.getSpeed());

        if (paddle.getX() + paddle.getWidth() > 800) {
            paddle.setX(800 - paddle.getWidth());
        }
    }


    public void resetPaddle() {
        Paddle paddle = gameModel.getPaddle();

        paddle.setX(350);
        paddle.setY(545);
    }
}