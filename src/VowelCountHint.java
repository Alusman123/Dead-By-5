public class VowelCountHint extends Hint {

    public VowelCountHint() {
        super("Vowels");
    }

    @Override
    public String generate(String word) {
        int count = 0;
        for (char c : word.toCharArray()) {
            if ("aeiou".indexOf(c) >= 0) {
                count++;
            }
        }
        return String.valueOf(count);
    }
}