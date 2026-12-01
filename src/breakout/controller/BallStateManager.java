package breakout.controller;


import breakout.model.GameModel;
import breakout.model.Ball;
import breakout.model.Brick;
import breakout.model.Paddle;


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

        ball.setX(ball.getX() + ball.getVx());
        ball.setY(ball.getY() + ball.getVy());
    }


    public void resetBall() {
        Ball ball = gameModel.getBall();

        ball.setX(392);
        ball.setY(529);
        ball.setVx(0);
        ball.setVy(0);
    }

    public void checkWallCollision() {
        Ball ball = gameModel.getBall();

        // right wall
        if (ball.getX() + ball.getWidth() >= 800) {
            ball.setVx(-ball.getVx());
            ball.setX(800 - ball.getWidth());
        }

        // left wall
        if (ball.getX() <= 0) {
            ball.setVx(-ball.getVx());
            ball.setX(0);
        }

        // top wall
        if (ball.getY() <= 0) {
            ball.setVy(-ball.getVy());
            ball.setY(0);
        }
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

            // calculate horizontal offset and half-width
            double paddleCenter = paddle.getX() + paddle.getWidth() / 2.0;
            double ballCenter = ball.getX() + ball.getWidth() / 2.0;
            double deltaX = ballCenter - paddleCenter;
            double halfWidth = paddle.getWidth() / 2.0;

            double offset = deltaX / halfWidth;
            offset = Math.max(-1.0, Math.min(1.0, offset));

            // calculate bounce angle and preserve total velocity
            double angle = offset * Math.toRadians(60.0);
            double speed = Math.hypot(ball.getVx(), ball.getVy());

            // apply new velocity components (always deflect upwards)
            ball.setVx(speed * Math.sin(angle));
            ball.setVy(-Math.abs(speed * Math.cos(angle)));

            // reposition ball above the paddle
            ball.setY(paddle.getY() - ball.getHeight());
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
        if ((ball.getX() + ball.getWidth() > brick.getX()) &&
            (ball.getX() < brick.getX() + brick.getWidth()) &&
            (ball.getY() < brick.getY() + brick.getHeight()) &&
            (ball.getY() + ball.getHeight() > brick.getY()) &&
            (brick.isDestroyed() == false)) {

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

                ball.setVy(-ball.getVy());
            }

            else {

                // horizontal collision
                if (ball.getVx() > 0) {
                    ball.setX(brick.getX() - ball.getWidth());
                }
                else {
                    ball.setX(brick.getX() + brick.getWidth());
                }

                ball.setVx(-ball.getVx());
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

        return ball.getY() + ball.getHeight() >= 600;
    }
}