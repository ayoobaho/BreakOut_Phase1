public class InMemoryScoreStorage implements HighScoreStorage{
    private int highScore = 0;

    @Override
    public int loadHighScore(){
        return highScore;
    }

    @Override
    public void saveHighScore(int high_score){
        if (high_score > highScore)
            highScore = high_score;
    }
}
