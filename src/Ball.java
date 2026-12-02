import java.awt.*;

public class Ball {
     private final double  radious = 8;
     private double x;
     private double y;
     private double center_x;
     private double center_y;
     private double velocity_x;
     private double velocity_y;
     private double net_velocity = Math.sqrt(Math.pow(velocity_x,2) + Math.pow(velocity_y,2));
     private double angle;
     private final Color color = Color.YELLOW;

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
        return x+radious;
    }

    public double getCenter_y() {
        return y+radious;
    }
}
