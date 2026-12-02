import acm.util.RandomGenerator;
import java.awt.*;

public class Brick_Manager {
    public void health_decrease(Brick brick){
        if (brick.getHealth() == 2) brick.setHealth(1);
        if (brick.getHealth() == 1) brick.setHealth(0);
    }

    public void reset_state(Brick brick){
        brick.setHealth(2);
    }
}
