package breakout.model;

public class Paddle {

    // attributes
    private double x;
    private double y;

    private int width = GameConstants.PADDLE_WIDTH;
    private int height = GameConstants.PADDLE_HEIGHT;

    private double speed;



    // constructor
    public Paddle(double x, double y, double speed) {
        this.x = x;
        this.y = y;
        this.speed = speed;
    }


    // getters
    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }

    public int getWidth() {
        return width;
    }

    public int getHeight() {
        return height;
    }

    public double getSpeed() {
        return speed;
    }


    // methods
    public void moveLeft() {
        x = Math.max(0, x - speed);
    }

    public void moveRight() {
        x = Math.min(GameConstants.WINDOW_WIDTH - width, x + speed);
    }

    public void reset() {
        x = GameConstants.PADDLE_X;
        y = GameConstants.PADDLE_Y;
    }
}