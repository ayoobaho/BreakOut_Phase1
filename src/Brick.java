import acm.util.RandomGenerator;

import java.awt.*;

public class Brick {
    private final double height = 25;
    private final double width = 85;
    private double x;
    private double y;
    private int health = 2;
    private Color color;

    //constructor
    public Brick(double x, double y, Color color){
        this.x = x;
        this.y = y;
        this.color = color;
    }

    private Brick[][] bricks = new Brick[5][8];

    //getter and setter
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

    public double getHeight() {
        return height;
    }

    public Color getColor() {
        return color;
    }

    public double getWidth() {
        return width;
    }


    RandomGenerator rgen = RandomGenerator.getInstance();
    public void setBricks(){
        for (int r=0; r<5; r++){
            Color color = rgen.nextColor();
            for (int c=0; c<8; c++){
                double x = 39 + c*91;
                double y = 60 + r*31;
                bricks[r][c] = new Brick(x, y, color);
            }
        }
    }

    public Brick[][] getBricks(){
        return bricks;
    }
}
