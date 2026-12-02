public class Status {
    private int life = 3;
    private int score = 0;
    public enum Game_State {
        READY,
        RUNNING,
        PAUSED,
        VICTORY,
        GAME_OVER
    }
    private Game_State cur_state = Game_State.READY;

    //getter and setter
    public int getScore() {
        return score;
    }

    public void setScore(int score) {
        this.score = score;
    }

    public int getLife() {
        return life;
    }

    public void setLife(int life) {
        this.life = life;
    }

    public Game_State getState(){
        return cur_state;
    }

    public void setStatus(Game_State new_status){
        cur_state = new_status;
    }
}
