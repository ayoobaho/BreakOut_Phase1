import java.awt.*;

public class Paddle {
    private final double height = 15;
    private final double width = 100;
    double x;
    private final double y = 545;
    private double speed;
    private final Color color = Color.CYAN;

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
}
