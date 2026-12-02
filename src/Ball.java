import java.awt.*;

public class Ball {
     private final double  RADIUS = 8;
     private double x;
     private double y;
     private double velocity_x;
     private double velocity_y;
     private double angle;
     private final Color color = Color.YELLOW;

     //constructor
     public Ball(){
         x = 400-RADIUS;
         y = 545-2*RADIUS;
         angle = 0;
         velocity_x = 0;
         velocity_y = 0;
     }

    //getter and setter
    public double getX() {
        return x;
    }

    public void setX(double x) {
        this.x = x;
    }

    public double getAngle() {
        return angle;
    }

    public void setAngle(double angle) {
        this.angle = angle;
    }

    public double getVelocity_x() {
        return velocity_x;
    }

    public void setVelocity_x(double velocity_x) {
        this.velocity_x = velocity_x;
    }

    public double getY() {
        return y;
    }

    public void setY(double y) {
        this.y = y;
    }

    public double getVelocity_y() {
        return velocity_y;
    }

    public void setVelocity_y(double velocity_y) {
        this.velocity_y = velocity_y;
    }

    public double getCenter_x() {
        return x+RADIUS;
    }

    public double getCenter_y() {
        return y+RADIUS;
    }

    public double getNet_velocity() {
        return Math.sqrt(Math.pow(velocity_x,2) + Math.pow(velocity_y,2));
    }

    public double getRADIUS() {
        return RADIUS;
    }

    public Color getColor() {
        return color;
    }
}
