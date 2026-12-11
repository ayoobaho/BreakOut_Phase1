import acm.graphics.*;
import acm.program.*;
import java.awt.Color;
import java.awt.Font;
import java.awt.event.KeyEvent;

public class BreakOut extends GraphicsProgram{
    Paddle paddle;
    GRect shapePaddle;
    Ball ball;
    GOval shapeBall;
    Brick[][] bricks;
    GRect[][] shapeBricks;

    Status status;
    GLabel score;
    String score_saver = "Score : 0000";
    GLabel life;
    String life_saver = " | Life : 3";
    GLabel key_function;

    GLabel paused_message;
    GLabel game_over_message;
    String game_overMessage;
    GLabel ready_message;
    GLabel victory_message;
    String victoryMessage;

    Paddle_Manager paddle_manager;
    Ball_Manager ball_manager;
    Status_Manager status_manager;
    Brick_Manager brick_manager;

    HighScoreStorage highScoreStorage;
    boolean change_storage;

    public void run(){
        setSize(800+14,600+60);

        paddle = new Paddle();
        ball = new Ball();
        status = new Status();

        paddle_manager = new Paddle_Manager();
        ball_manager = new Ball_Manager();
        status_manager = new Status_Manager();
        brick_manager = new Brick_Manager();
        bricks = brick_manager.create_bricks();
        shapeBricks = new GRect[5][8];

        score = new GLabel(score_saver,0 , 30);
        score.setColor(Color.WHITE);
        score.setFont(new Font("Arial", Font.PLAIN, 20));

        life = new GLabel(life_saver, score.getWidth() , 30);
        life.setColor(Color.WHITE);
        life.setFont(new Font("Arial", Font.PLAIN, 20));

        key_function = new GLabel(" | Press p for Pause/Press r for Reset", score.getWidth()+life.getWidth(), 30);
        key_function.setColor(Color.WHITE);
        key_function.setFont(new Font("Arial", Font.PLAIN, 20));
        add(key_function);

        paused_message = new GLabel("Game Paused : press p to resume");
        paused_message.setLocation((getWidth()/2.0)-150, (getHeight()/2.0));
        paused_message.setColor(Color.WHITE);
        paused_message.setFont(new Font("Arial", Font.PLAIN, 20));

        game_overMessage = String.format("GAME OVER! \n Highest Score : %d \n press r to reset", highScoreStorage.loadHighScore());
        game_over_message = new GLabel(game_overMessage);
        game_over_message.setLocation((getWidth()/2.0)-150, (getHeight()/2.0));
        game_over_message.setColor(Color.RED);
        game_over_message.setFont(new Font("Arial", Font.PLAIN, 20));

        ready_message = new GLabel("Press space to start");
        ready_message.setLocation((getWidth()/2.0)-100, (getHeight()/2.0));
        ready_message.setColor(Color.YELLOW);
        ready_message.setFont(new Font("Arial", Font.PLAIN, 20));


        victoryMessage = String.format("VICTORY! \n Highest Score : %d \n press r to reset", highScoreStorage.loadHighScore());
        victory_message = new GLabel(victoryMessage);
        victory_message.setLocation((getWidth()/2.0)-100, (getHeight()/2.0));
        victory_message.setColor(Color.ORANGE);
        victory_message.setFont(new Font("Arial", Font.PLAIN, 20));

        setBackground(Color.BLACK);

        drawPaddle();
        drawBall();
        drawBricks();
        editScore();
        editLife();

        addKeyListeners();

        while (true){
            update_frame();
            pause(1000.0/60);
        }
    }

    public void update_frame(){
        if (status.getState() == Status.Game_State.RUNNING){
            remove(ready_message);
            remove(paused_message);

            double prevX = ball.getX();
            double prevY = ball.getY();

            ball_manager.move(ball);
            if (ball.getCenter_y()+ ball.getRADIUS() >= 600){
                status_manager.lose_life(status);
                editLife();
                if (status.getLife() > 0){
                    pause(1000);
                    status_manager.reset_game(status, ball, paddle, ball_manager);
                }
                if (status.getLife() ==0){
                    status.setStatus(Status.Game_State.GAME_OVER);
                }
            }
            if (brick_manager.getDestroyed_bricks() == 40){
                status.setStatus(Status.Game_State.VICTORY);
            }

            ball_manager.wall_collision(ball);
            ball_manager.paddle_collision(ball, paddle, prevY);
            if (brick_manager.check_collision(ball, bricks, prevX, prevY, ball_manager)){
                status_manager.add_score(status);
                int new_destroyed_bricks = brick_manager.getDestroyed_bricks()+1;
                brick_manager.setDestroyed_bricks(new_destroyed_bricks);
                editScore();
            }
            update_brick();
            shapeBall.setLocation(ball.getX(), ball.getY());
            changeStorage(change_storage);
        }

        if (status.getState() == Status.Game_State.PAUSED){
            add(paused_message);
        }

        if (status.getState() == Status.Game_State.GAME_OVER){
            highScoreStorage.saveHighScore(status.getScore());
            game_overMessage = String.format("GAME OVER! \n press r to reset");
            game_over_message.setLabel(game_overMessage);
            add(game_over_message);
        }

        if (status.getState() == Status.Game_State.READY){
            remove(game_over_message);
            remove(victory_message);
            add(ready_message);
        }
        if (status.getState() == Status.Game_State.VICTORY){
            highScoreStorage.saveHighScore(status.getScore());
            victoryMessage = String.format("VICTORY! \n Score : %d \n press r to reset", status.getScore());
            victory_message.setLabel(victoryMessage);
            add(victory_message);
        }
    }

    public void keyPressed(KeyEvent e){
        if (status.getState() == Status.Game_State.READY){
            if (e.getKeyCode() == KeyEvent.VK_RIGHT){
                paddle_manager.move_right(paddle);
                double new_x = paddle.getX()-ball.getRADIUS()+paddle.getWidth()/2.0;
                ball.setX(new_x);
                shapePaddle.setLocation(paddle.getX(), paddle.getY());
                shapeBall.setLocation(ball.getX(), ball.getY());
            }
            if (e.getKeyCode() == KeyEvent.VK_LEFT){
                paddle_manager.move_left(paddle);
                double new_x = paddle.getX()-ball.getRADIUS()+paddle.getWidth()/2.0;
                ball.setX(new_x);
                shapePaddle.setLocation(paddle.getX(), paddle.getY());
                shapeBall.setLocation(ball.getX(), ball.getY());
            }
        }
        if (status.getState() == Status.Game_State.RUNNING){
            if (e.getKeyCode() == KeyEvent.VK_RIGHT){
                paddle_manager.move_right(paddle);
                shapePaddle.setLocation(paddle.getX(), paddle.getY());
            }
            if (e.getKeyCode() == KeyEvent.VK_LEFT){
                paddle_manager.move_left(paddle);
                shapePaddle.setLocation(paddle.getX(), paddle.getY());
            }
        }

        if (e.getKeyCode() == KeyEvent.VK_SPACE && (status.getState() == Status.Game_State.READY)){
            status.setStatus(Status.Game_State.RUNNING);
            ball_manager.bounce_off_paddle(ball);
            shapeBall.setLocation(ball.getX(), ball.getY());
        }

        if (e.getKeyCode() == KeyEvent.VK_P){
            status_manager.pause_resume_game(status);
        }
        if (e.getKeyCode() == KeyEvent.VK_R){
            paddle.setX(400- paddle.getWidth()/2);
            remove(shapePaddle);
            drawPaddle();
            status_manager.reset_game(status, ball, paddle, ball_manager);
            remove(shapeBall);
            drawBall();
            status.setScore(0);
            editScore();
            status.setLife(3);
            editLife();
            remove_brick();
            //bricks = brick_manager.create_bricks();
            drawBricks();
        }

        if (e.getKeyCode() == KeyEvent.VK_F)
            change_storage = true;
        if (e.getKeyCode() == KeyEvent.VK_M)
            change_storage = false;
    }
    public void keyReleased(KeyEvent e){
        return;
    }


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

    public void drawBricks(){
        for (int r=0; r<5; r++){
            for (int c=0; c<8; c++){
                Brick brick = bricks[r][c];
                brick_manager.reset_state(bricks[r][c]);

                shapeBricks[r][c] = new GRect (brick.getX(), brick.getY(), brick.getWidth(), brick.getHeight());
                shapeBricks[r][c].setFilled(true);
                shapeBricks[r][c].setFillColor(brick.getColor());
                shapeBricks[r][c].setColor(brick.getColor());
                add(shapeBricks[r][c]);
            }
        }
    }

    public void editScore(){
        score_saver = String.format("Score : %4d", status.getScore());
        score.setLabel(score_saver);
        add(score);
    }

    public void editLife(){
        life_saver = String.format(" | Life : %d", status.getLife());
        life.setLabel(life_saver);
        add(life);
    }

    public void update_brick() {
        for (int r = 0; r < 5; r++) {
            for (int c = 0; c < 8; c++) {
                Brick brick = bricks[r][c];
                if (brick.getHealth() == 0){
                    remove(shapeBricks[r][c]);
                }
            }
        }
    }

    public void remove_brick() {
        for (int r = 0; r < 5; r++) {
            for (int c = 0; c < 8; c++) {
                Brick brick = bricks[r][c];
                remove(shapeBricks[r][c]);
            }
        }
    }

    public void changeStorage(boolean use_file_storage){
        if (use_file_storage)
            highScoreStorage = new FileScoreStorage();
        else
            highScoreStorage = new InMemoryScoreStorage();
    }
}