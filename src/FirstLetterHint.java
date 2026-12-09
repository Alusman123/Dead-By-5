public class FirstLetterHint extends Hint {

    public FirstLetterHint() {
        super("First letter");
    }

    @Override
    public String generate(String word) {
        return String.valueOf(word.charAt(0));
    }
}