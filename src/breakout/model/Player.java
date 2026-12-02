package breakout.model;

public class Player {

    // attributes
    private int score;
    private int lives;


    // constructor
    public Player() {
        this.score = 0;
        this.lives = GameConstants.INITIAL_LIVES;
    }


    // getters
    public int getScore() {
        return score;
    }

    public int getLives() {
        return lives;
    }


    // methods
    public void addScore(int points) {
        score += points;
    }

    public void loseLife() {
        lives--;
    }

    public void reset() {
        score = 0;
        lives = GameConstants.INITIAL_LIVES;
    }
}