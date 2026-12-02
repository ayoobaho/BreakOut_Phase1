import java.awt.event.KeyEvent;

public class Action_Listener {
    public Paddle paddle;
    public Paddle_Manager paddle_manager;

    //constructor
    public Action_Listener(Paddle paddle, Paddle_Manager paddleManager){
        this.paddle = paddle;
        this.paddle_manager = paddleManager;
    }

    public void keyPressed(KeyEvent e){
        if (e.getKeyCode() == KeyEvent.VK_RIGHT){
            paddle_manager.move_right(paddle);
        }
        if (e.getKeyCode() == KeyEvent.VK_LEFT){
            paddle_manager.move_left(paddle);
        }
    }
    public void keyReleased(KeyEvent e){
        return;
    }
}
