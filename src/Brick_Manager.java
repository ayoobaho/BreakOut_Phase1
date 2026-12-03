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


    RandomGenerator rgen = RandomGenerator.getInstance();
    public Brick[][] create_bricks(){
        Brick[][] bricks = new Brick[5][8];
        for (int r=0; r<5; r++){
            Color color = rgen.nextColor();
            for (int c=0; c<8; c++){
                double x = 39 + c*91;
                double y = 60 + r*31;
                bricks[r][c] = new Brick(x, y, color);
            }
        }

        return bricks;
    }
}
