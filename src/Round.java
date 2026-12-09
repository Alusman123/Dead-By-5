import java.util.ArrayList;

public class Round {

    private String word;
    private char[] revealed;
    private ArrayList<Character> guessedLetters = new ArrayList<>();
    private boolean hintGiven = false;

    // Constructor: starts the round with all blanks
    public Round(String word) {
        this.word = word;
        this.revealed = new char[word.length()];
        for (int i = 0; i < revealed.length; i++) {
            revealed[i] = '_';
        }
    }

    public String getWord() {
        return word;
    }

    public boolean isHintGiven() {
        return hintGiven;
    }

    public void markHintGiven() {
        hintGiven = true;
    }

    public boolean hasGuessed(char letter) {
        return guessedLetters.contains(letter);
    }

    // Returns true if the letter is in the word
    public boolean guess(char letter) {
        guessedLetters.add(letter);
        boolean found = false;

        for (int i = 0; i < word.length(); i++) {
            if (word.charAt(i) == letter) {
                revealed[i] = letter;
                found = true;
            }
        }
        return found;
    }

    public boolean isComplete() {
        for (char c : revealed) {
            if (c == '_') {
                return false;
            }
        }
        return true;
    }

    // Example result: "_ a _ _ e _"
    public String getWordState() {
        StringBuilder state = new StringBuilder();
        for (char c : revealed) {
            state.append(c).append(' ');
        }
        return state.toString().trim();
    }

    // Example result: "a, e, t"
    public String getGuessedLetters() {
        if (guessedLetters.isEmpty()) {
            return "none yet";
        }
        StringBuilder text = new StringBuilder();
        for (int i = 0; i < guessedLetters.size(); i++) {
            if (i > 0) {
                text.append(", ");
            }
            text.append(guessedLetters.get(i));
        }
        return text.toString();
    }
}