public class Status {
    private int life = 3;
    private int score = 0;
    private enum Game_Status {
        Ready,
        Running,
        Paused,
        Victory,
        Game_Over;

        private Game_Status cur_status;

        public Game_Status getStatus(){
            return cur_status;
        }

        public void setStatus(Game_Status new_status){
            cur_status = new_status;
        }
    }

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
}
