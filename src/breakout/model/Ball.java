package breakout.model;

public class Ball {

    // attributes
    private double x;
    private double y;

    private int width;
    private int height;

    private double vx;
    private double vy;


    // constructor
    public Ball(double x, double y, double vx, double vy) {
        this.x = x;
        this.y = y;

        this.vx = vx;
        this.vy = vy;

        this.width = GameConstants.BALL_WIDTH;
        this.height = GameConstants.BALL_HEIGHT;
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

    public double getVx() {
        return vx;
    }

    public void setVx(double vx) {
        this.vx = vx;
    }

    public double getVy() {
        return vy;
    }

    public void setVy(double vy) {
        this.vy = vy;
    }


    // methods
    public void move() {
        x += vx;
        y += vy;
    }

    public void reverseX() {
        vx = -vx;
    }

    public void reverseY() {
        vy = -vy;
    }

    public void bounceOffPaddle(Paddle paddle) {

        double paddleCenter = paddle.getX() + paddle.getWidth() / 2.0;
        double ballCenter = x + width / 2.0;

        double deltaX = ballCenter - paddleCenter;
        double halfWidth = paddle.getWidth() / 2.0;

        double offset = deltaX / halfWidth;
        offset = Math.max(-1.0, Math.min(1.0, offset));

        double angle = offset * Math.toRadians(GameConstants.MAX_BOUNCE_ANGLE);
        double speed = Math.hypot(vx, vy);

        vx = speed * Math.sin(angle);
        vy = -Math.abs(speed * Math.cos(angle));

        // reposition ball above the paddle
        y = paddle.getY() - height;
    }
}