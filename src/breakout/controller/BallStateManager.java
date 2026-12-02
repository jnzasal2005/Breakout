package breakout.controller;


import breakout.model.GameModel;
import breakout.model.Ball;
import breakout.model.Brick;
import breakout.model.Paddle;
import breakout.model.GameConstants;


public class BallStateManager {

    // attributes
    private GameModel gameModel;
    private BrickStateManager brickStateManager;


    // constructor
    public BallStateManager(GameModel gameModel, BrickStateManager brickStateManager) {
        this.gameModel = gameModel;
        this.brickStateManager = brickStateManager;
    }


    // methods
    public void moveBall() {
        Ball ball = gameModel.getBall();

        ball.move();
    }


    public void resetBall() {
        Ball ball = gameModel.getBall();

        ball.setX(GameConstants.BALL_X);
        ball.setY(GameConstants.BALL_Y);
        ball.setVx(0);
        ball.setVy(0);
    }


    public void checkWallCollision() {

        Ball ball = gameModel.getBall();

        if (ball.getX() + ball.getWidth() >= GameConstants.WINDOW_WIDTH) {
            ball.reverseX();
            ball.setX(GameConstants.WINDOW_WIDTH - ball.getWidth());
        }

        if (ball.getX() <= 0) {
            ball.reverseX();
            ball.setX(0);
        }

        // Top wall collision
        if (ball.getY() <= GameConstants.STATUS_BAR_HEIGHT) {
            ball.reverseY();
            ball.setY(GameConstants.STATUS_BAR_HEIGHT);
        }
    }


    // Keep the ball centered above the paddle
    public void updateBallPositionOnPaddle() {

        Ball ball = gameModel.getBall();
        Paddle paddle = gameModel.getPaddle();

        ball.setX(paddle.getX() + (paddle.getWidth() - ball.getWidth()) / 2.0);
        ball.setY(paddle.getY() - ball.getHeight());
    }


    public void checkPaddleCollision() {

        Ball ball = gameModel.getBall();
        Paddle paddle = gameModel.getPaddle();

        // check for collision
        if (ball.getX() + ball.getWidth() > paddle.getX() &&
            ball.getX() < paddle.getX() + paddle.getWidth() &&
            ball.getY() + ball.getHeight() > paddle.getY() &&
            ball.getY() < paddle.getY() + paddle.getHeight() &&
            ball.getVy() > 0) {

            ball.bounceOffPaddle(paddle);
        }
    }


    // collision with a brick occurs when ..
    // ballRight > brickLeft &
    // ballLeft < brickRight &
    // ballBottom > brickTop &
    // ballTop < brickBottom

    public boolean checkBrickCollision() {

        Ball ball = gameModel.getBall();

        for (int i = 0; i < gameModel.getBricks().size(); i++) {

            Brick brick = gameModel.getBricks().get(i);

            // check if we have collision with an existing brick...
            if (!brick.isDestroyed() &&
                ball.getX() + ball.getWidth() > brick.getX() &&
                ball.getX() < brick.getX() + brick.getWidth() &&
                ball.getY() < brick.getY() + brick.getHeight() &&
                ball.getY() + ball.getHeight() > brick.getY()) {

                double overlapX = Math.min(ball.getX() + ball.getWidth(), brick.getX() + brick.getWidth())
                - Math.max(ball.getX(), brick.getX());

                double overlapY = Math.min(ball.getY() + ball.getHeight(), brick.getY() + brick.getHeight())
                - Math.max(ball.getY(), brick.getY());

                if (overlapX > overlapY) {

                    // vertical collision
                    if (ball.getVy() > 0) {
                        ball.setY(brick.getY() - ball.getHeight());
                    }
                    else {
                        ball.setY(brick.getY() + brick.getHeight());
                    }

                    ball.reverseY();
                }

                else {

                    // horizontal collision
                    if (ball.getVx() > 0) {
                        ball.setX(brick.getX() - ball.getWidth());
                    }
                    else {
                        ball.setX(brick.getX() + brick.getWidth());
                    }

                    ball.reverseX();
                }

                // destroy the brick
                brickStateManager.destroyBrick(brick);

                return true;
            }
        }

        return false;
    }


    public boolean checkBottomCollision() {
        Ball ball = gameModel.getBall();

        return ball.getY() + ball.getHeight() >= GameConstants.WINDOW_HEIGHT;
    }
}