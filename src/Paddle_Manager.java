public class Paddle_Manager{
    public void move_right(Paddle paddle){
        paddle.setX(paddle.getX()+paddle.getSpeed());
    }

    public void move_left(Paddle paddle){
        paddle.setX(paddle.getX()-paddle.getSpeed());
    }
}
