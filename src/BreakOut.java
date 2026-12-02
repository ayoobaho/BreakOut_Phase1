import acm.graphics.*;
import acm.program.*;
import java.awt.Color;
import java.awt.event.KeyEvent;

public class BreakOut extends GraphicsProgram{
    Paddle paddle;
    GRect shapePaddle;
    Ball ball;
    GOval shapeBall;
    Paddle_Manager paddle_manager;
    Ball_Manager ball_manager;

    public void run(){
        setSize(800+14,600+60);

        paddle = new Paddle();
        ball = new Ball();
        paddle_manager = new Paddle_Manager();
        ball_manager = new Ball_Manager();

        drawPaddle();
        drawBall();

        addKeyListeners();
    }

    public void keyPressed(KeyEvent e){
        if (e.getKeyCode() == KeyEvent.VK_RIGHT){
            paddle_manager.move_right(paddle);
            shapePaddle.setLocation(paddle.getX(), paddle.getY());
        }
        if (e.getKeyCode() == KeyEvent.VK_LEFT){
            paddle_manager.move_left(paddle);
            shapePaddle.setLocation(paddle.getX(), paddle.getY());
        }
        if (e.getKeyCode() == KeyEvent.VK_SPACE){
            ball_manager.bounce_off_paddle(ball);
            shapeBall.setLocation(ball.getX(), ball.getY());
        }

    }
    public void keyReleased(KeyEvent e){
        return;
    }

//    public void keyTyped(KeyEvent e){
//        if (e.getKeyCode() == KeyEvent.VK_P) return;
//        if (e.getKeyCode() == KeyEvent.VK_R) return;
//    }


    public void drawPaddle(){
        shapePaddle = new GRect(paddle.getX(), paddle.getY(), paddle.getWidth(), paddle.getHeight());
        shapePaddle.setFilled(true);
        shapePaddle.setFillColor(paddle.getColor());
        shapePaddle.setColor(paddle.getColor());
        add(shapePaddle);
    }

    public void drawBall(){
        shapeBall = new GOval(ball.getX(), ball.getY(), 2*ball.getRADIUS(), 2*ball.getRADIUS());
        shapeBall.setFilled(true);
        shapeBall.setFillColor(ball.getColor());
        shapeBall.setColor(ball.getColor());
        add(shapeBall);
    }
}