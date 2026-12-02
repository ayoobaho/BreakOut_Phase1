import java.awt.*;

public class Brick {
    final double height = 85;
    final double width = 25;
    double x;
    double y;
    int health = 2;
    Color color;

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

    public int getHealth() {
        return health;
    }

    public void setHealth(int health) {
        this.health = health;
    }
}
