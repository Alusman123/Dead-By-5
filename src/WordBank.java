import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;

public class WordBank {

    private ArrayList<String> words = new ArrayList<>();
    private int nextIndex = 0;

    /* Constructor 1 - relative path because the file
    is in the same location as the System
     */
    public WordBank() {
        this("Dead-By-5/word.txt");
    }

    // Constructor 2: custom path
    public WordBank(String filepath) {
        loadWords(filepath);
        Collections.shuffle(words);
    }

    private void loadWords(String filepath) {
        try (BufferedReader reader = new BufferedReader(new FileReader(filepath))) {
            String line;
            while ((line = reader.readLine()) != null) {
                line = line.trim().toLowerCase();
                if (!line.isEmpty()) {
                    words.add(line);
                }
            }
        } catch (FileNotFoundException e) {
            System.out.println("COULD NOT FIND FILE: " + filepath);
        } catch (IOException e) {
            System.out.println("Something went wrong while reading the words.");
        }
    }

    /* methods for each round
    to start with a fresh word
     */

    public boolean hasMoreWords() {
        return nextIndex < words.size(); // counts the word youve used (nextIndex) words.size is the 100 words selection
    }

    public String nextWord() {
        String word = words.get(nextIndex);
        nextIndex++;
        return word;
    }

    public int getWordCount() { /* safe way to check
                                    how many words were loaded */
        return words.size();
    }
}