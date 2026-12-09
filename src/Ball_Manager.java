import acm.util.RandomGenerator;

public class Ball_Manager {
    RandomGenerator rgen = RandomGenerator.getInstance();

    public void move(Ball ball){
        double new_x = ball.getX()+ball.getVelocity_x();
        ball.setX(new_x);

        double new_y = ball.getY()+ball.getVelocity_y();
        ball.setY(new_y);
    }

    public void reverse_velocity_x(Ball ball){
        double new_velocity = -ball.getVelocity_x();
        ball.setVelocity_x(new_velocity);
    }

    public void reverse_velocity_y(Ball ball){
        double new_velocity = -ball.getVelocity_y();
        ball.setVelocity_y(new_velocity);
    }

    public void wall_collision(Ball ball){
        if (ball.getX()<=0 || ball.getX()+2*ball.getRADIUS()>=800) reverse_velocity_x(ball);
        if (ball.getY()<=0) reverse_velocity_y(ball);
        //if (ball.getY()>=600) lose
    }

    public void bounce_off_paddle(Ball ball){
        ball.setVelocity_x(rgen.nextDouble(-3,3));
        if (ball.getVelocity_x() == 0) ball.setVelocity_x(3);
        ball.setVelocity_y(rgen.nextDouble(-6,-3));
    }

    public void reset_state(Ball ball, Paddle paddle){
        ball.setX(paddle.getX() + (paddle.getWidth()/2.0) - ball.getRADIUS());
        ball.setY(paddle.getY() - 2*ball.getRADIUS());
        ball.setVelocity_x(0);
        ball.setVelocity_y(0);
        ball.setAngle(0);
    }

    public void paddle_reflect(Ball ball, Paddle paddle){
        double half_width = paddle.getWidth()/2.0;
        double paddle_center = paddle.getX()+half_width;
        double ball_center = ball.getCenter_x();
        double deltaX = ball_center-paddle_center;
        double offset = deltaX/half_width;
        offset = Math.max(-1.0, Math.min(1.0, offset));

        double angle = offset*Math.toRadians(60.0);
        double speed = ball.getNet_velocity();

        ball.setVelocity_x(speed*Math.sin(angle));
        ball.setVelocity_y(-Math.abs(speed*Math.cos(angle)));
    }

    public void paddle_collision(Ball ball, Paddle paddle, double prevY){
        boolean moves_down = ball.getVelocity_y()>0;
        boolean horizontal_overlap = ball.getCenter_x()+ball.getRADIUS()>=paddle.getX() &&
                ball.getCenter_x()-ball.getRADIUS()<=paddle.getX()+ paddle.getWidth();
        boolean crosses_top = ball.getY()+2*ball.getRADIUS() >= paddle.getY() &&
                prevY+2*ball.getRADIUS() < paddle.getY();
        boolean current_overlap = ball.getY()+2*ball.getRADIUS() >= paddle.getY() &&
                ball.getY() <= paddle.getY()+ paddle.getHeight();

        if (moves_down && horizontal_overlap && (crosses_top || current_overlap) ){
            ball.setY(paddle.getY()-2*ball.getRADIUS());
            paddle_reflect(ball, paddle);
        }
    }

//    public void brick_reflect(Ball ball, double close_x, double close_y){
//        double diff_x = Math.abs(ball.getX()-close_x);
//        double diff_y = Math.abs(ball.getY()-close_y);
//        if (diff_x>diff_y){
//            double new_velocity = -ball.getVelocity_x();
//            ball.setVelocity_x(new_velocity);
//        }
//        else if (diff_x<diff_y){
//            double new_velocity = -ball.getVelocity_y();
//            ball.setVelocity_y(new_velocity);
//        }
//        else{
//            double new_velocity_x = -ball.getVelocity_x();
//            double new_velocity_y = -ball.getVelocity_y();
//            ball.setVelocity_x(new_velocity_x);
//            ball.setVelocity_y(new_velocity_y);
//        }
//    }

    public boolean brick_collision(Ball ball, Brick brick, double prev_x, double prev_y){
        double close_x;
        close_x = Math.max(brick.getX(), Math.min(ball.getCenter_x(), brick.getX()+ brick.getWidth()));
        double close_y;
        close_y = Math.max(brick.getY(), Math.min(ball.getCenter_y(), brick.getY()+ brick.getHeight()));
        double dist = Math.sqrt(Math.pow(ball.getCenter_x()-close_x, 2) +
                Math.pow(ball.getCenter_y()-close_y, 2) );
        if (dist <= ball.getRADIUS()){
            double prev_center_x = prev_x + ball.getRADIUS();
            double prev_center_y = prev_y + ball.getRADIUS();

            if (prev_center_y + ball.getRADIUS() <= brick.getY()) {
                ball.setY(brick.getY() - 2 * ball.getRADIUS());
                ball.setVelocity_y(-Math.abs(ball.getVelocity_y()));
            }
            else if (prev_center_y - ball.getRADIUS() >= brick.getY() + brick.getHeight()) {
                ball.setY(brick.getY() + brick.getHeight());
                ball.setVelocity_y(Math.abs(ball.getVelocity_y()));
            }
            else if (prev_center_x + ball.getRADIUS() <= brick.getX()) {
                ball.setX(brick.getX() - 2 * ball.getRADIUS());
                ball.setVelocity_x(-Math.abs(ball.getVelocity_x()));
            }
            else if (prev_center_x - ball.getRADIUS() >= brick.getX() + brick.getWidth()) {
                ball.setX(brick.getX() + brick.getWidth());
                ball.setVelocity_x(Math.abs(ball.getVelocity_x()));
            }

            int new_health = brick.getHealth()-1;
            brick.setHealth(new_health);
            return true;
            //brick_reflect(ball, close_x, close_y);
        }
        return false;
    }
}
