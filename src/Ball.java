import java.awt.*;

public class Ball {
     final double  radious = 8;
     double center_x;
     double center_y;
     double velocity_x;
     double velocity_y;
     double net_velocity = Math.sqrt(Math.pow(velocity_x,2) + Math.pow(velocity_y,2));
     double angle;
     final Color color = Color.YELLOW;

}
