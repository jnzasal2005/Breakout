package breakout.controller;


import breakout.model.GameModel;
import breakout.model.Player;


public class PlayerStateManager {

    // attributes
    private GameModel gameModel;


    // constructor
    public PlayerStateManager(GameModel gameModel) {

        this.gameModel = gameModel;
    }


    // methods
    public void addScore(int points) {
        Player player = gameModel.getPlayer();

        player.setScore(player.getScore() + points);
    }


    public void loseLife() {
        Player player = gameModel.getPlayer();

        player.setLives(player.getLives() - 1);
    }
    public void resetPlayer() {
    Player player = gameModel.getPlayer();

    player.setScore(0);
    player.setLives(3);
}
 
}




