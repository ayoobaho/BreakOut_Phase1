import java.io.*;
import java.text.CharacterIterator;

public class FileScoreStorage implements HighScoreStorage{
    private int highScore = 0;

    @Override
    public int loadHighScore(){
        highScore = 0;

        try(BufferedReader br = new BufferedReader(new FileReader("highScore.txt"))){
            String score = br.readLine();
            if (score != null){
                for (int i=0; i<score.length(); i++){
                    highScore *= 10;
                    highScore += score.charAt(i)-'0';
                }
            }
        } catch (IOException ex){
            System.out.println("error reading from file");
        }
        return highScore;
    }

    @Override
    public void saveHighScore(int high_score){
        if (high_score > loadHighScore())
            try(BufferedWriter bw = new BufferedWriter(new FileWriter("highScore.txt"))){
                bw.write(Integer.toString(high_score));
            } catch (IOException ex){
                System.out.println("error writing to file");
            }
    }
}
