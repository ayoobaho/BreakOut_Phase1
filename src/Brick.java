import java.awt.*;

public class Brick {
    private final double height = 25;
    private final double width = 85;
    private double x;
    private double y;
    private int health = 2;
    private Color color;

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

    public void setColor(Color color){
        this.color = color;
    }
}
