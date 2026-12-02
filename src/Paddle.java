import java.awt.*;

public class Paddle {
    final double height = 15;
    final double width = 100;
    double x;
    final double y = 545;
    double speed;
    final Color color = Color.CYAN;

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
