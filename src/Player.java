public class Player {

    // static final = a constant shared by the whole class
    public static final int MAX_LIVES = 5;

    // private = nobody outside this class can touch these directly
    private int lives;
    private int score;

    // Constructor: runs once when we do "new Player()"
    public Player() {
        this.lives = MAX_LIVES;
        this.score = 0;
    }

    // Getters: the only way to READ the private fields
    public int getLives() {
        return lives;
    }

    public int getScore() {
        return score;
    }

    public boolean isAlive() {
        return lives > 0;
    }

    public void loseLife() {
        if (lives > 0) {
            lives--;
        }
    }

    // Method overloading: same name, different parameters
    public void gainLife() {
        gainLife(1);
    }

    public void gainLife(int amount) {
        if (amount > 0) {
            lives = Math.min(lives + amount, MAX_LIVES); // caps live to 5
        }
    }

    public void addPoint() {
        score++;
    }
}