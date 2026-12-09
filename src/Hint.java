public abstract class Hint {

    private String label;

    // protected = only this class and its children can call it
    protected Hint(String label) {
        this.label = label;
    }

    // No body here. Every child MUST write its own version.
    public abstract String generate(String word);

    // A normal method that all children share
    public String getHintText(String word) {
        return label + ": " + generate(word);
    }
}