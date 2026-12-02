public class Paddle_Manager{
    public void move_right(Paddle paddle){
        double new_x = paddle.getX()+paddle.getSpeed();
        if (new_x+paddle.getWidth()>=800) paddle.setX(700);
        else paddle.setX(new_x);
    }

    public void move_left(Paddle paddle){
        double new_x = paddle.getX()-paddle.getSpeed();
        if (new_x<=0) paddle.setX(0);
        else paddle.setX(new_x);
    }
}
