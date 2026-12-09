import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

public class ScoreBoard {

    private static final String FILE_NAME = "highscore.txt";

    private int highScore;

    public ScoreBoard() {
        this.highScore = readHighScore();
    }

    public int getHighScore() {
        return highScore;
    }

    // Returns true if the player beat the old record
    public boolean submit(int score) {
        if (score > highScore) {
            highScore = score;
            saveHighScore();
            return true;
        }
        return false;
    }

    private int readHighScore() {
        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_NAME))) {
            String line = reader.readLine();
            if (line == null) {
                return 0;
            }
            return Integer.parseInt(line.trim());
        } catch (IOException | NumberFormatException e) {
            return 0; // no file yet, or the file is messed up
        }
    }

    private void saveHighScore() {
        try (PrintWriter writer = new PrintWriter(new FileWriter(FILE_NAME))) {
            writer.println(highScore);
        } catch (IOException e) {
            System.out.println("Could not save the high score.");
        }
    }
}