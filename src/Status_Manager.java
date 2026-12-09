public class Status_Manager {
    public void lose_life(Status status){
        int new_life = status.getLife()-1;
        status.setLife(new_life);
    }

    public void add_score(Status status){
        int new_score = status.getScore()+100;
        status.setScore(new_score);
    }

    public void pause_resume_game(Status status){
        if (status.getState() == Status.Game_State.RUNNING){
            status.setStatus(Status.Game_State.PAUSED);
        }
        else if (status.getState() == Status.Game_State.PAUSED){
            status.setStatus(Status.Game_State.RUNNING);
        }
    }

    public void reset_game(Status status, Ball ball, Paddle paddle, Ball_Manager ball_manager){
        ball_manager.reset_state(ball, paddle);
        status.setStatus(Status.Game_State.READY);
    }

    public void game_over(Status status, Ball ball, Paddle paddle, Ball_Manager ball_manager){
        reset_game(status, ball, paddle, ball_manager);
    }
}
