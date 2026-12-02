import acm.graphics.*;
import acm.program.*;
import java.awt.Color;
import java.awt.event.KeyEvent;

public class BreakOut extends GraphicsProgram{
    Paddle paddle;
    Ball ball;

    public void run(){
        setSize(800+14,600+60);

        paddle = new Paddle();
        ball = new Ball();

        drawPaddle();
        drawBall();
    }


    public void drawPaddle(){
        GRect shapePaddle = new GRect(paddle.getX(), paddle.getY(), paddle.getWidth(), paddle.getHeight());
        shapePaddle.setFilled(true);
        shapePaddle.setFillColor(paddle.getColor());
        shapePaddle.setColor(paddle.getColor());
        add(shapePaddle);
    }

    public void drawBall(){
        GOval shapeBall = new GOval(ball.getX(), ball.getY(), 2*ball.getRADIUS(), 2*ball.getRADIUS());
        shapeBall.setFilled(true);
        shapeBall.setFillColor(ball.getColor());
        shapeBall.setColor(ball.getColor());
        add(shapeBall);
    }
}