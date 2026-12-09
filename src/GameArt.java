public class GameArt implements Displayable {

    // How many spaces sit between the bunny and the cat on each row.
    // if  console shows the cat misaligned, change these three numbers.
    private static final int EARS_GAP = 47;
    private static final int FACE_GAP = 46;
    private static final int GUN_GAP = 32;

    // Pieces that never change
    private static final String BUNNY_EARS = "(\\__/)";
    private static final String CAT_EARS = "∧,,,∧";
    private static final String BUNNY_GUN = "/ 　 づ╤═══╦═";
    private static final String CAT_GUN = "═╦═══╤\\\\ᓚ.   \\";

    // Bunny faces
    private static final String BUNNY_NORMAL = "(•ㅅ•)";
    private static final String BUNNY_SCARED = "(>ㅅ<)";
    private static final String BUNNY_DEAD = "(xㅅx)";
    private static final String BUNNY_HAPPY = "(^ㅅ^)";

    // Cat faces
    private static final String CAT_NORMAL = "( ̳• · • ̳)";
    private static final String CAT_SMIRK = "( ̳= · - ̳)";
    private static final String CAT_DEAD = "( ̳x · x ̳)";

    private int lives;

    public GameArt(int lives) {
        this.lives = lives;
    }

    @Override
    public void display() {
        System.out.println(getScene(lives));
    }

    // Static: call it as GameArt.getScene(3), no object needed
    public static String getScene(int lives) {
        return switch (lives) {
            case 5 -> build(BUNNY_NORMAL, CAT_NORMAL, "", 0,
                    "The duel begins. Guess the word!");
            case 4 -> build(BUNNY_NORMAL, CAT_SMIRK, "", 0,
                    "*click* The cat cocks his gun...");
            case 3 -> build(BUNNY_NORMAL, CAT_SMIRK, "*<=", GUN_GAP / 2 - 1,
                    "BANG! The cat fires!");
            case 2 -> build(BUNNY_NORMAL, CAT_SMIRK, "<=", 12,
                    "The bullet is halfway to you!");
            case 1 -> build(BUNNY_SCARED, CAT_SMIRK, "<=", 1,
                    "It's almost here... one more miss and you're done!");
            case 0 -> build(BUNNY_DEAD, CAT_SMIRK, "*", 0,
                    "DEAD BY 5. The cat wins.");
            default -> "";
        };
    }

    public static String getWinScene() {
        return build(BUNNY_HAPPY, CAT_DEAD, "*", GUN_GAP - 2,
                "BANG! You shot the cat. You win!");
    }

    // Glues the pieces together, row by row
    private static String build(String bunnyFace, String catFace,
                                String bullet, int bulletPos, String caption) {

        // The gap on the gun row is plain spaces, so it's safe to edit by position
        StringBuilder gunGap = new StringBuilder(" ".repeat(GUN_GAP));
        if (!bullet.isEmpty()) {
            gunGap.replace(bulletPos, bulletPos + bullet.length(), bullet);
        }

        return BUNNY_EARS + " ".repeat(EARS_GAP) + CAT_EARS + "\n"
                + bunnyFace + " ".repeat(FACE_GAP) + catFace + "\n"
                + BUNNY_GUN + gunGap + CAT_GUN + "\n"
                + caption;
    }
}