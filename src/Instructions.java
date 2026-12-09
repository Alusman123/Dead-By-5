public class Instructions implements Displayable {

    @Override
    public void display() {
        System.out.println();
        System.out.println("========== HOW TO PLAY ==========");
        System.out.println("You are the bunny. The cat challenged you to a duel.");
        System.out.println();
        System.out.println("- You have " + Player.MAX_LIVES + " lives.");
        System.out.println("- Guess the hidden word one letter at a time.");
        System.out.println("- Every wrong letter brings the cat's bullet closer.");
        System.out.println("- At 0 lives the bullet hits you and the game is over.");
        System.out.println("- Guess the whole word to win the round:");
        System.out.println("    +1 point and +1 life (but never more than " + Player.MAX_LIVES + ").");
        System.out.println("- At 2 lives you get a hint. It shows up once per round.");
        System.out.println("- After every 5 rounds won, you choose: continue or quit.");
        System.out.println("- Type 'quit' at any time to leave (it asks you to confirm).");
        System.out.println("- Your high score is saved, so try to beat it!");
        System.out.println("=================================");
        System.out.println();
    }
}