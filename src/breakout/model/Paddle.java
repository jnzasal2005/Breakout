package breakout.model;

public class Paddle {

    // attributes
    private double x;
    private double y;

    private int width = 100;
    private int height = 15;

    private double speed;



    // constructor
    public Paddle(double x, double y, double speed) {
        this.x = x;
        this.y = y;
        this.speed = speed;
    }


    // getters and setters
    public double getX() {
        return x;
    }

    public void setX(double x) {
        this.x = x;
    }

    public double getY() {
        return y;
    }

    public void setY(double y) {
        this.y = y;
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

    public void setSpeed(double speed) {
        this.speed = speed;
    }
}