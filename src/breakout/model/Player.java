package breakout.model;

public class Player {

    // attributes
    private int score;
    private int lives;


    // constructor
    public Player() {
        this.score = 0;
        this.lives = 3;
    }

    // getters and setters
    public int getScore() {
        return score;
    }

    public void setScore(int score) {
        this.score = score;
    }

    public int getLives() {
        return lives;
    }

    public void setLives(int lives) {
        this.lives = lives;
    }
}