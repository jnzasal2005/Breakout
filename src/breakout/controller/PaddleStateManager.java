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
        paddle.moveLeft();
    }

    public void movePaddleRight() {
        Paddle paddle = gameModel.getPaddle();
        paddle.moveRight();
    }

    public void resetPaddle() {
        Paddle paddle = gameModel.getPaddle();
        paddle.reset();
    }
}