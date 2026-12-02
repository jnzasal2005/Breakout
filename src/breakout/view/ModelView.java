package breakout.view;

import acm.graphics.*;
import breakout.model.Brick;
import breakout.model.GameModel;
import breakout.model.GameState;
import breakout.model.GameConstants;

public class ModelView extends GCanvas {

    // attributes
    private GameModel gameModel;
    private int highScore;

    // constructor
    public ModelView(GameModel gameModel) {

        this.gameModel = gameModel;
    }


    // methods
    public void drawBall() {

        GOval ballGraphic = new GOval(
            gameModel.getBall().getX(),
            gameModel.getBall().getY(),
            gameModel.getBall().getWidth(),
            gameModel.getBall().getHeight()
        );

        ballGraphic.setFilled(true);
        ballGraphic.setColor(GameConstants.BALL_COLOR);
        ballGraphic.setFillColor(GameConstants.BALL_COLOR);
        add(ballGraphic);
    }


    public void drawPaddle() {

        GRect paddleGraphic = new GRect(gameModel.getPaddle().getX(),
            gameModel.getPaddle().getY(),
            gameModel.getPaddle().getWidth(),
            gameModel.getPaddle().getHeight()
        );

        paddleGraphic.setFilled(true);
        paddleGraphic.setColor(GameConstants.PADDLE_COLOR);
        paddleGraphic.setFillColor(GameConstants.PADDLE_COLOR);
        add(paddleGraphic);
    }

    private void drawBricks() {
        for (int i = 0; i < gameModel.getBricks().size(); i++) {

            Brick brick = gameModel.getBricks().get(i);

            if (!brick.isDestroyed()) {
                int row = i / GameConstants.BRICK_COLUMNS;
                GRect brickShape = new GRect(brick.getX(),
                    brick.getY(),
                    brick.getWidth(),
                    brick.getHeight()
                );

                brickShape.setFilled(true);
                brickShape.setColor(GameConstants.getBrickRowColor(row));
                brickShape.setFillColor(GameConstants.getBrickRowColor(row));

                add(brickShape);
            }
        }
    }

    public void drawStatusBar() {

        GRect headGraphic = new GRect(0, 0,GameConstants.WINDOW_WIDTH,GameConstants.STATUS_BAR_HEIGHT);
        headGraphic.setColor(GameConstants.STATUS_BAR_BORDER_COLOR);
        headGraphic.setFilled(true);
        headGraphic.setFillColor(GameConstants.STATUS_BAR_COLOR);
        add(headGraphic);

        GLabel scoreLabel = new GLabel(
            "Score: " + gameModel.getPlayer().getScore(),
            GameConstants.SCORE_LABEL_X,
            GameConstants.STATUS_LABEL_Y
        );
        
        scoreLabel.setFont("SansSerif-Bold-16");
        scoreLabel.setColor(GameConstants.TEXT_COLOR);
        add(scoreLabel);

        GLabel highScoreLabel = new GLabel("High Score: " + highScore,
            GameConstants.HIGH_SCORE_LABEL_X,
            GameConstants.STATUS_LABEL_Y
        );

        highScoreLabel.setFont("SansSerif-Bold-16");
        highScoreLabel.setColor(GameConstants.TEXT_COLOR);
        add(highScoreLabel);

        GLabel livesLabel = new GLabel("Lives: " + gameModel.getPlayer().getLives(),
            GameConstants.LIVES_LABEL_X,
            GameConstants.STATUS_LABEL_Y
        );

        livesLabel.setColor(GameConstants.TEXT_COLOR);
        livesLabel.setFont("SansSerif-Bold-16");
        add(livesLabel);
    }


 
public void drawGameState() {

    String message = "";

    if (gameModel.getGameState() == GameState.READY) {
        message = "READY TO PLAY!";
    }

    else if (gameModel.getGameState() == GameState.PAUSED) {
        message = "PAUSED";
    }

    else if (gameModel.getGameState() == GameState.GAME_OVER) {

        GLabel gameOverMessage = new GLabel("GAME OVER!");
        gameOverMessage.setFont("SansSerif-bold-30");
        gameOverMessage.setColor(GameConstants.TEXT_COLOR);
        add(gameOverMessage,(GameConstants.WINDOW_WIDTH - gameOverMessage.getWidth()) / 2.0,270);

        GLabel score = new GLabel("Final Score: " + gameModel.getPlayer().getScore());
        score.setFont("SansSerif-plain-20");
        score.setColor(GameConstants.TEXT_COLOR);
        add(score,(GameConstants.WINDOW_WIDTH - score.getWidth()) / 2.0, 310);

        return;
    }

    else if (gameModel.getGameState() == GameState.VICTORY) {

        GLabel victoryMessage = new GLabel("YOU WON!");
        victoryMessage.setFont("SansSerif-bold-30");
        victoryMessage.setColor(GameConstants.TEXT_COLOR);

        add(victoryMessage, (GameConstants.WINDOW_WIDTH - victoryMessage.getWidth()) / 2.0, 270);
        GLabel score = new GLabel("Final Score: " + gameModel.getPlayer().getScore());
        score.setFont("SansSerif-plain-20");
        score.setColor(GameConstants.TEXT_COLOR);
        add(score,(GameConstants.WINDOW_WIDTH - score.getWidth()) / 2.0,310);
        return;
    }

    else {
        return;
    }

    GLabel gameStateGraphic = new GLabel(message);

    gameStateGraphic.setFont("SansSerif-bold-24");
    gameStateGraphic.setColor(GameConstants.TEXT_COLOR);

    double x = (GameConstants.WINDOW_WIDTH - gameStateGraphic.getWidth()) / 2.0;
    double y = (GameConstants.WINDOW_HEIGHT + gameStateGraphic.getAscent()) / 2.0;

    gameStateGraphic.setLocation(x, y);
    add(gameStateGraphic);
}


    public void drawGame() {
        drawBricks();
        drawPaddle();
        drawBall();
        drawStatusBar();
        drawGameState();
    }

    public void setHighScore(int highScore) {

        this.highScore = highScore;
    }
}