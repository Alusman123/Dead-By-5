public class Player {

    // static final = a constant shared by the whole class and cannot be changed (maxed at 5 to avoid OP abusers)
    public static final int MAX_LIVES = 5;

    // private = nobody outside this class can touch these directly
    private int lives;
    private int score;

    // Constructor - runs once when we do "new Player()" or start another round 
    public Player() {
        this.lives = MAX_LIVES;
        this.score = 0;
    }

    // Getters - only way to read the private fields 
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

    // Method overloading - same name, different parameters
    public void gainLife() {
        gainLife(1);
    }

    public void gainLife(int amount) {
        if (amount > 0) {
            lives = Math.min(lives + amount, MAX_LIVES); // to cap lives at 5 if lives = 6 > MAX_LIVES - caps it to 5 
        }
    }

    public void addPoint() {
        score++;
    }
}