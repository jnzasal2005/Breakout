package breakout.model;

public class Brick {

    // attributes
    private double x;
    private double y;

    private int width;
    private int height;

    private boolean destroyed;


    // constructor
    public Brick(double x, double y, int width, int height) {
        this.x = x;
        this.y = y;

        this.width = width;
        this.height = height;

        this.destroyed = false;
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

    public boolean isDestroyed() {
        return destroyed;
    }


    // methods
    public void hit() {
        destroyed = true;
    }

    public void reset() {
        destroyed = false;
    }
}