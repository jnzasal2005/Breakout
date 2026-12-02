package breakout.controller;

import javax.swing.Timer;
import breakout.model.GameModel;
import breakout.model.GameState;
import breakout.model.GameConstants;
import breakout.storage.HighScoreStorage;

public class GameModelManager {

    // attributes
    private Timer timer;
    private GameModel gameModel;
    private ModelViewManager modelViewManager;
    private HighScoreStorage highScoreStorage;
    private BallStateManager ballStateManager;
    private BrickStateManager brickStateManager;
    private PaddleStateManager paddleStateManager;
    private boolean leftPressed;
    private boolean rightPressed;


    // constructor
    public GameModelManager(GameModel gameModel, ModelViewManager modelViewManager, HighScoreStorage highScoreStorage) 
    {
        this.gameModel = gameModel;
        this.modelViewManager = modelViewManager;
        this.highScoreStorage = highScoreStorage;
        this.brickStateManager = new BrickStateManager(gameModel);
        this.ballStateManager = new BallStateManager(gameModel, brickStateManager);
        this.paddleStateManager = new PaddleStateManager(gameModel);
        this.timer = new Timer(GameConstants.TIMER_DELAY, e -> gameLoop());
        this.timer.start();
    }


    // start the game
    public void startGame() {

        if (gameModel.getGameState() == GameState.READY) {

            gameModel.getBall().setVx(0);
            gameModel.getBall().setVy(-GameConstants.BALL_SPEED);
            gameModel.setGameState(GameState.RUNNING);
        }
    }


    // game loop
    private void gameLoop() {

        GameState state = gameModel.getGameState();

        if (state == GameState.READY) {
            movePaddle();
            ballStateManager.updateBallPositionOnPaddle();
        }

        else if (state == GameState.RUNNING) {
            movePaddle();
            ballStateManager.moveBall();
            ballStateManager.checkWallCollision();
            ballStateManager.checkPaddleCollision();

            if (ballStateManager.checkBrickCollision()) {

                gameModel.getPlayer().addScore(GameConstants.BRICK_SCORE);
                if (brickStateManager.checkAllBricksDestroyed()) {
                    gameModel.setGameState(GameState.VICTORY);
                }
            }

            if (gameModel.getGameState() == GameState.RUNNING) {
                checkBottomCollision();
            }
        }

        if (gameModel.getGameState() == GameState.VICTORY ||
            gameModel.getGameState() == GameState.GAME_OVER) {
            saveHighScore();
        }

        redraw();
    }

    // save high score
    private void saveHighScore() {

        int currentScore = gameModel.getPlayer().getScore();
        highScoreStorage.saveHighScore(currentScore);
    }


    // check bottom collision
    private void checkBottomCollision() {

        if (ballStateManager.checkBottomCollision()) {
            gameModel.getPlayer().loseLife();

            if (gameModel.getPlayer().getLives() > 0) {
                ballStateManager.resetBall();
                paddleStateManager.resetPaddle();
                gameModel.setGameState(GameState.READY);
            }

            else {
                gameModel.setGameState(GameState.GAME_OVER);
            }
        }
    }

    // redraw the game
    private void redraw() {

        modelViewManager.setHighScore(highScoreStorage.loadHighScore());
        modelViewManager.redraw();
    }

    // pause the game
    public void pauseGame() {

        if (gameModel.getGameState() == GameState.RUNNING) {
            gameModel.setGameState(GameState.PAUSED);
            redraw();
        }
    }

    // resume the game
    public void resumeGame() {

        if (gameModel.getGameState() == GameState.PAUSED) {
            gameModel.setGameState(GameState.RUNNING);
        }
    }


    // reset the game
    public void resetGame() {

        leftPressed = false;
        rightPressed = false;
        paddleStateManager.resetPaddle();
        ballStateManager.resetBall();
        brickStateManager.resetBricks();
        gameModel.getPlayer().reset();
        gameModel.setGameState(GameState.READY);
        redraw();
    }

    // toggle between pause and resume
    public void togglePause() {

        if (gameModel.getGameState() == GameState.RUNNING) {
            pauseGame();
        }

        else if (gameModel.getGameState() == GameState.PAUSED) {
            resumeGame();
        }
    }

    // input flags (set by GameInputManager)
    public void setLeftPressed(boolean pressed) {
        this.leftPressed = pressed;
    }

    public void setRightPressed(boolean pressed) {
        this.rightPressed = pressed;
    }


    // move paddle based on pressed keys
    private void movePaddle() {

        if (leftPressed) {paddleStateManager.movePaddleLeft();}
        if (rightPressed) {paddleStateManager.movePaddleRight();}
    }
}