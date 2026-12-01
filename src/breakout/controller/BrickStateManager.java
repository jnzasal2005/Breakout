package breakout.controller;

import breakout.model.GameModel;
import breakout.model.Brick;


public class BrickStateManager {

    // attributes
    private GameModel gameModel;



    // constructor
    public BrickStateManager(GameModel gameModel) {
        this.gameModel = gameModel;
    }



    // methods
    public void destroyBrick(Brick brick) {

        if (brick.isDestroyed() == false) {
            brick.setDestroyed(true);
        }
    }



    public boolean checkAllBricksDestroyed() {

        for (Brick brick : gameModel.getBricks()) {
            if (brick.isDestroyed() == false) {
                return false;
            }
        }

        return true;
    }

    public void resetBricks() {
    for (Brick brick : gameModel.getBricks()) {
        brick.setDestroyed(false);
    }
}
}