import acm.util.RandomGenerator;
import java.awt.*;

public class Brick_Manager {
    private int destroyed_bricks =0;

    public void health_decrease(Brick brick){
        if (brick.getHealth() == 2) brick.setHealth(1);
        if (brick.getHealth() == 1) brick.setHealth(0);
    }

    public int getDestroyed_bricks() {
        return destroyed_bricks;
    }

    public void setDestroyed_bricks(int destroyed_bricks) {
        this.destroyed_bricks = destroyed_bricks;
    }

    public void reset_destroyed_bricks(){
        this.destroyed_bricks = 0;
    }

    public void reset_state(Brick brick){
        brick.setHealth(2);
        reset_destroyed_bricks();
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

    public boolean check_collision(Ball ball, Brick[][] bricks, double prev_x, double prev_y, Ball_Manager ball_manager){
        for (int r=0; r<5; r++){
            for (int c=0; c<8; c++){
                Brick brick = bricks[r][c];
                int old_health = brick.getHealth();
                if (brick.getHealth()>0) ball_manager.brick_collision(ball, brick, prev_x, prev_y);
                if (old_health > 0 && brick.getHealth() ==0)
                    return true;
            }
        }
        return false;
    }
}
