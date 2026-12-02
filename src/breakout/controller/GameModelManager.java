
package breakout.controller;

import javax.swing.Timer;

import breakout.model.GameModel;
import breakout.model.GameState;


public class GameModelManager {

    // attributes
    private Timer timer;
    private GameModel gameModel;
    private ModelViewManager modelViewManager;

    private BallStateManager ballStateManager;
    private BrickStateManager brickStateManager;
    private PaddleStateManager paddleStateManager;
    private PlayerStateManager playerStateManager;


    // constructor
    public GameModelManager(GameModel gameModel, ModelViewManager modelViewManager) {

        this.gameModel = gameModel;
        this.modelViewManager = modelViewManager;

        this.brickStateManager = new BrickStateManager(gameModel);
        this.ballStateManager = new BallStateManager(gameModel, brickStateManager);
        this.paddleStateManager = new PaddleStateManager(gameModel);
        this.playerStateManager = new PlayerStateManager(gameModel);

        this.timer = new Timer(16, e -> gameLoop());
    }


    // start the game
    public void startGame() {

        if (gameModel.getGameState() == GameState.READY) {

            gameModel.getBall().setVx(0);
            gameModel.getBall().setVy(-6);

            gameModel.setGameState(GameState.RUNNING);
            timer.start();
        }
    }


    // game loop
    private void gameLoop() {

        if (gameModel.getGameState() != GameState.RUNNING) {
            return;
        }

        ballStateManager.moveBall();
        ballStateManager.checkWallCollision();
        ballStateManager.checkPaddleCollision();

        if (ballStateManager.checkBrickCollision()) {

            playerStateManager.addScore(100);

            if (brickStateManager.checkAllBricksDestroyed()) {
                gameModel.setGameState(GameState.VICTORY);
            }
        }

        if (gameModel.getGameState() != GameState.RUNNING) {
            checkGameStatus();
            redraw();
            return;
        }

        checkBottomCollision();
        checkGameStatus();
        redraw();
    }


    // check bottom collision
    public void checkBottomCollision() {

        if (ballStateManager.checkBottomCollision()) {

            playerStateManager.loseLife();

            if (gameModel.getPlayer().getLives() > 0) {

                ballStateManager.resetBall();
                paddleStateManager.resetPaddle();

                gameModel.setGameState(GameState.READY);
                timer.stop();
            }

            else {
                gameModel.setGameState(GameState.GAME_OVER);
            }
        }
    }


    // check game status
    private void checkGameStatus() {

        GameState state = gameModel.getGameState();

        if (state == GameState.GAME_OVER || state == GameState.VICTORY) {
            timer.stop();
        }
    }


    // redraw the game
    private void redraw() {
        modelViewManager.redraw();
    }


    // pause the game
    public void pauseGame() {

        if (gameModel.getGameState() == GameState.RUNNING) {

            gameModel.setGameState(GameState.PAUSED);
            timer.stop();
            redraw();
        }
    }


    // resume the game
    public void resumeGame() {

        if (gameModel.getGameState() == GameState.PAUSED) {

            gameModel.setGameState(GameState.RUNNING);
            timer.start();
        }
    }


    // reset the game
    public void resetGame() {

        timer.stop();

        ballStateManager.resetBall();
        paddleStateManager.resetPaddle();
        brickStateManager.resetBricks();
        playerStateManager.resetPlayer();

        gameModel.setGameState(GameState.READY);
        redraw();
    }


    // move paddle left
    public void movePaddleLeft() {

        if (gameModel.getGameState() == GameState.RUNNING ||
            gameModel.getGameState() == GameState.READY) {

            paddleStateManager.movePaddleLeft();
            redraw();
        }
    }


    // move paddle right
    public void movePaddleRight() {

        if (gameModel.getGameState() == GameState.RUNNING ||
            gameModel.getGameState() == GameState.READY) {

            paddleStateManager.movePaddleRight();
            redraw();
        }
    }


    // get current game state
    public GameState getGameState() {
        return gameModel.getGameState();
    }
}
