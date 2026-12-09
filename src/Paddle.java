import java.awt.*;

public class Paddle {
    private final double height = 15;
    private final double width = 100;
    double x;
    private final double y = 545;
    private double speed;
    private final Color color = Color.CYAN;

    //constructor
    public Paddle(){
        x = 400-width/2;
        speed = 16;
    }

    //getter and setter
    public double getSpeed() {
        return speed;
    }

    public void setSpeed(double speed) {
        this.speed = speed;
    }

    public double getX() {
        return x;
    }

    public void setX(double x) {
        this.x = x;
    }

    public double getHeight() {
        return height;
    }

    public double getWidth() {
        return width;
    }

    public double getY() {
        return y;
    }

    public Color getColor() {
        return color;
    }
}
