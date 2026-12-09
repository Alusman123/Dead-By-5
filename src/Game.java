import java.util.ArrayList;
import java.util.Scanner;

public class Game {

    // A small custom type: a round can only end in one of these 3 ways
    private enum RoundResult { WON, LOST, QUIT }

    private static final int ROUNDS_PER_CHECKPOINT = 5;

    private WordBank wordBank;
    private ScoreBoard scoreBoard;
    private Scanner scanner;
    private ArrayList<Hint> hints;
    private Player player;
    private int roundsWon;

    public Game() {
        scoreBoard = new ScoreBoard();
        scanner = new Scanner(System.in);

        // Polymorphism: the list type is Hint, the objects are the children
        hints = new ArrayList<>();
        hints.add(new FirstLetterHint());
        hints.add(new VowelCountHint());
    }

    // ---------- MENU ----------

    public void start() {
        showTitle();

        boolean running = true;
        while (running) {
            System.out.println("High score: " + scoreBoard.getHighScore());
            System.out.println("1) Play   2) Instructions   3) Quit");
            System.out.print("Choose: ");
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1" -> playGame();
                case "2" -> {
                    Displayable screen = new Instructions();
                    screen.display();
                }
                case "3" -> running = false;
                default -> System.out.println("Please type 1, 2 or 3.\n");
            }
        }

        System.out.println();
        System.out.println(
                "⠀⠀⠻⠈⠻⣿⣿⣿⣿⠋⢰⠏⢀⣔⡟⢀⡠⢊⡠⠔⠊⠉⠔⠒⠒⠂⠀⠀⠀⠀⠉⠛⠲⢤⡀⠀⠙⠻⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿\n" +
                "⠀⠀⠀⠀⠈⢿⣿⢿⣼⠀⡟⢀⡤⣤⢤⣈⠱⣁⠀⠠⠤⢲⡶⠒⡒⠒⠒⠠⠅⣀⠀⠈⠳⣄⠫⠑⠄⠀⡈⢿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿\n" +
                "⠀⠀⠀⠀⠀⢀⣿⣿⣿⣼⣧⠃⡀⠀⠀⠀⢑⢮⢳⡀⠀⠀⠈⢥⡈⠙⠻⢶⣤⣀⠑⠦⡀⠈⢣⣇⠰⣤⣈⠢⣿⣿⣿⣿⢿⢿⡿⣿⣿⣿\n" +
                "⠀⠀⠀⠀⣠⣾⡟⠋⠁⠀⠀⠀⠹⣄⠀⠀⠀⣆⠱⣷⡀⠀⠀⠀⠘⢲⣤⣀⣉⠙⠒⠀⣈⡳⣄⢹⣆⠈⢿⣯⣹⣏⠉⡅⢠⡊⠵⡟⢿⡿\n" +
                "⠀⠀⠀⠈⠋⢸⠁⠀⠀⠀⠀⠀⠀⣿⠀⠀⠀⢸⠁⢹⡇⠀⠀⠀⠀⢠⣉⡙⠻⠯⣭⣉⣀⣢⣈⣦⠛⢆⠸⣇⢿⣇⠠⠀⠀⣸⠈⠿⢽⣻\n" +
                "⠀⠀⠀⠀⠀⢸⠄⠀⠀⠀⠀⠀⠀⣿⠁⠀⠀⣸⣇⣸⠃⠀⠀⠀⢀⣠⡤⠭⠭⠭⣥⣉⡛⠯⣥⣍⣓⡾⠦⢽⡜⠛⠀⠀⠀⠀⠀⠀⠘⠘\n" +
                "⠀⠀⠀⠀⠀⢸⠀⠀⠀⠀⠀⠀⣤⣿⡶⠶⣾⡟⢛⣋⡁⠀⠀⠈⠓⠦⢭⣉⣙⣻⠷⣔⣚⣓⣊⠙⠈⠢⢢⠀⢻⡀⠀⠀⠈⠤⠶⠒⢢⣄\n" +
                "⠀⠀⠀⠀⠀⢸⡶⢶⣲⣄⠀⢀⠾⠃⣴⡿⣛⣿⡟⢻⡿⠃⠀⠀⠀⠠⣤⠻⠻⣥⠞⣀⡈⢯⠱⣝⢦⠀⢀⠱⡈⡇⠀⠀⠀⠀⠀⢸⣿⣿\n" +
                "⠀⠀⠀⠀⠀⠈⢷⣟⣿⢻⡆⠊⠀⠀⠿⡓⠿⠉⠉⠁⠀⠀⠀⠀⠀⠀⠀⢳⡄⠻⣾⣋⡇⢸⢿⣇⢧⠳⣌⢦⣳⣷⠀⠀⠀⠠⠀⠀⠙⢿\n" +
                "⠀⠀⠀⠀⠀⠀⢸⠛⠉⢋⠇⠀⠀⠀⠀⠈⠲⣄⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⡇⠠⠟⠉⡠⠋⡼⣿⡜⡆⢻⣷⣿⣿⡦⠄⠀⠀⠀⠀⠀⠈\n" +
                "⠀⠀⠀⠀⠀⠀⢸⠀⠀⡜⠀⠀⠀⠀⠀⠀⠀⠙⠃⠀⠀⠀⠀⠀⠀⠀⠀⠀⠁⠀⠀⢀⣤⣾⠇⣼⣿⣧⠈⢿⡇⠋⠀⠀⠀⠀⠀⠀⠀⠀\n" +
                "⠀⠀⠀⠀⠀⠀⠘⡆⠠⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣷⣾⠟⣻⠟⣰⣿⠉⠯⣳⡌⠻⣄⣤⣤⣤⣤⣤⣄⠀⠈\n" +
                "⣤⡀⠀⠀⠀⠀⠀⠸⡀⠉⠓⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⡟⠀⢰⣋⠴⢿⣿⣏⣓⡾⠟⠛⠉⠀⠀⠈⠙⠻⣿⣿⣾\n" +
                "⠀⠀⠀⠀⠀⠀⠀⠀⠹⡄⠀⠀⣀⣀⣀⣀⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢠⠇⠀⣿⠁⠀⡸⠟⠋⠁⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠹⣿\n" +
                "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠱⡀⠈⠓⠚⠋⠉⠁⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣰⡋⠀⢀⣿⠔⠋⠀⠀⠀⠀⠀⠀⠀⣀⣤⠆⠀⠀⠀⠀⠀⣿\n" +
                "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢱⠀⠐⠒⠚⠋⠀⠀⠀⠀⠀⠀⠀⠀⣠⠔⢻⡟⢀⡤⠚⠁⠀⠀⠀⠀⠀⠀⢀⣤⠾⠛⡁⠀⣀⣄⣀⣠⠼⠋\n" +
                "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢧⠀⠀⠀⠀⠀⠀⠀⢀⠴⣪⠶⠋⠀⠀⣾⠗⠁⠀⠀⠀⠀⠀⠀⠀⢀⠖⠉⠁⠀⠼⣰⣾⠿⠛⠉⠀⠀⣀\n" +
                "⠀⠀⠀⠀⠀⠠⠤⣷⣦⡀⠀⠈⠣⣀⠀⠀⠀⢀⣰⡿⠿⠁⠀⠀⡠⠊⠀⠀⠀⠀⠀⠀⠀⢀⡤⠚⠁⢀⣤⡤⠽⠚⠉⣠⡤⠞⠒⠋⠁⠀\n");

        System.out.println();
        System.out.println(
                "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣀⣤⣴⣶⣾⠿⠟⠛⠉⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠈⣿⣿⠀⠀⠀⣞⠀⣠⣴⣦⣄⡀⠀⠩⣾⣿⠀⠀\n" +
                "⠀⠀⠀⠀⠀⠀⠀⠀⠀⣀⣠⣤⣶⣿⡿⠟⠛⠉⠁⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⡇⠀⣠⣿⡇⢸⣿⡏⠹⠻⡅⠀⠀⠹⣿⡄⠀\n" +
                "⠀⠀⠀⠀⣀⣠⣴⣾⡿⠿⢻⣿⡏⠁⠀⠀⣾⣿⡆⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣸⣿⣡⣾⠟⠁⠀⠈⠻⣷⣦⡈⠀⠀⠀⠀⠙⠆⠀\n" +
                "⣠⣤⣶⣿⠿⠛⠋⠁⠀⠀⢸⣿⡇⠀⠀⠀⣿⣿⠃⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣄⣠⣿⣦⠀⣿⣿⣿⣯⣶⣄⠘⣶⣀⣠⣽⣿⠶⠀⠀⢀⣄⡀⠀\n" +
                "⠈⠋⠉⠀⠀⠀⠀⠀⠀⠀⣾⣿⠀⠀⠀⠀⣿⣿⣴⣦⡀⠀⢀⣴⣿⢿⣿⡗⠀⣰⣿⣿⣿⣿⠀⢻⣿⠃⠉⠉⢯⠀⠈⠛⠛⠉⠀⠀⠀⠀⠘⠻⠃⠀\n" +
                "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⣿⠀⠀⠀⢸⣿⣿⡿⣿⡇⠀⣸⣿⢁⣾⡿⣷⠆⣿⡿⠋⠘⠻⢿⡀⣿⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀\n" +
                "⠀⠀⠀⠀⠀⠀⠀⠀⠀⢠⣿⡟⠀⠀⠀⢸⣿⡿⠁⢿⣿⣀⠘⠿⠿⠋⠀⠀⠀⠟⠁⠀⠀⠀⠀⠀⠀⠈⠀⠀⠀⣀⣀⣀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀\n" +
                "⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⡇⠀⠀⠀⠀⠉⠁⠀⠀⠉⠛⠃⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣀⣀⠠⠶⠿⠟⠛⠛⠻⠿⢷⣶⣤⣀⠀⠀⠀⠀\n" +
                "⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣀⣴⣿⠿⠛⠋⠀⠀⠀⠀⠀⠀⠀⠀⠈⠙⢿⣷⡄⠀⠀\n" +
                "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠈⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣴⣿⢟⠁⠀⣀⣀⠀⠀⠀⠀⣠⣤⣄⠀⠀⠀⠀⠙⣿⣆⠀\n" +
                "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣼⣿⠋⠀⠀⢰⣿⣿⣷⠀⠀⡿⠿⠿⢿⠀⠀⠀⠀⠀⢸⣿⡆\n" +
                "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢰⣿⡏⠀⠀⠀⠈⠀⠀⠀⠁⠀⠀⠀⠀⢀⣄⠀⠀⠀⠀⢀⣿⡏\n" +
                "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣼⣿⠃⠀⠀⠀⠀⣶⣆⠀⠀⠀⠀⠀⠀⣼⣿⠀⠀⠀⠀⣼⣿⠃\n" +
                "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢹⣿⡀⠀⠀⠀⠀⠹⣿⣦⡀⠀⠀⣀⣴⣿⠇⠀⠀⠀⣼⣿⠏⠀\n" +
                "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠸⣿⣇⠀⠀⠀⠀⠀⠘⠿⣿⣿⣿⣿⠿⠃⠀⠀⣠⣾⣿⠟⠀⠀\n" +
                "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠻⣿⣇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣠⣼⣿⠟⠃⠀⠀⠀\n" +
                "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠈⠻⣿⣶⣤⣀⣀⣀⣀⣀⣤⣴⣾⣿⠟⠋⠁⠀⠀⠀⠀⠀\n");
        scanner.close();
    }

    private void showTitle() {
        System.out.println(
                "@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@\n" +
                "@@@@%   =-   :@@@    +    #@@@@:#   @@@@=   *    =@@@@@@@    #    -@+   =@@@:   %@@@@%        :@@@@@\n" +
                "@@@@@   =*=    #@    #====%@@@= #   *@@@*   *==   .@@@@@@=   %=-   .@+   %@*   %@@@@@%.  ====++@@@@@\n" +
                "@@@@@   =@@@   +@    @@@@@@@@@   =   @@@* . #@@*   @@@@@@=   @@@.   @@-   #   +@@@@@@=  .@@@@@@@@@@@\n" +
                "@@@@@:. =@@@   +@    +   =@@@#   @   *@@*   #@@*   @@@@@@=   #     @@@@:  .# +@@@@@@@-        -@@@@@\n" +
                "@@@@@   =@@@   +@    *...+@@@   +@-  .@@*   #@@*  .@@@@@@+   #::   -@@@@.  :#@@@@@@@@=-:=@@*  +@@@@@\n" +
                "@@@@@   =@@@   +@    @@@@@@@+   @    .*@*   #@@*   @@@@@@=   @@@=   %@@@*   @@@@@@@@@@%#%@@%   %@@@@\n" +
                "@@@@@   =*=.   #@    #====#@   =#++.  .@*   *==   .@@@@@@*:  %==    @@@@*  :@@@@@@@@@.   #%:   @@@@@\n" +
                "@@@@%   =-   :@@@    +    =+   %@@@%   #=   *    =@@@@@@@    #    :@@@@@* :.@@@@@@@@@@-   +  .@@@@@@\n" +
                "@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@\n"
                );

    }

    // ---------- ONE FULL GAME (many rounds) ----------

    private void playGame() {
        wordBank = new WordBank();
        if (wordBank.getWordCount() == 0) {
            System.out.println("No words loaded. Check that word.txt is in the project folder.\n");
            return;
        }

        player = new Player();
        roundsWon = 0;

        while (true) {
            if (!wordBank.hasMoreWords()) {
                System.out.println("You used up every word. You are a legend!");
                break;
            }

            Round round = new Round(wordBank.nextWord());
            RoundResult result = playRound(round);

            if (result != RoundResult.WON) {
                break; // lost or quit: the game is over
            }

            player.addPoint();
            player.gainLife();   // +1 life, never above 5
            roundsWon++;
            showScore();

            if (roundsWon % ROUNDS_PER_CHECKPOINT == 0 && wordBank.hasMoreWords()) {
                if (!askContinue()) {
                    break;
                }
            }
        }

        endGame();
    }

    // ---------- ONE ROUND ----------

    private RoundResult playRound(Round round) {
        System.out.println("\n--- Round " + (roundsWon + 1) + " ---");

        while (player.isAlive()) {
            showRoundState(round);
            giveHintIfNeeded(round);

            System.out.print("Guess a letter (or type 'quit'): ");
            String input = scanner.nextLine().trim().toLowerCase();

            if (input.equals("quit")) {
                if (confirmQuit()) {
                    System.out.println("You walked away from the duel.");
                    return RoundResult.QUIT;
                }
                continue;
            }

            if (input.length() != 1 || !Character.isLetter(input.charAt(0))) {
                System.out.println("Type ONE letter, or 'quit' to leave.\n");
                continue;
            }

            char letter = input.charAt(0);

            if (round.hasGuessed(letter)) {
                System.out.println("You already guessed '" + letter + "'. No life lost.\n");
                continue;
            }

            if (round.guess(letter)) {
                System.out.println("Correct Guess!\n");

                if (round.isComplete()) {
                    System.out.println(GameArt.getWinScene());
                    System.out.println("THE WORD WAS: " + round.getWord());
                    return RoundResult.WON;
                }
            } else {
                player.loseLife();
                System.out.println("Wrong Guess!\n");
            }
        }

        // The loop ended, so lives hit 0
        Displayable deathScene = new GameArt(player.getLives());
        deathScene.display();
        System.out.println("The word was: " + round.getWord());
        return RoundResult.LOST;
    }

    private void showRoundState(Round round) {
        Displayable scene = new GameArt(player.getLives());
        scene.display();

        System.out.println("Lives: " + player.getLives() + "/" + Player.MAX_LIVES
                + "   Score: " + player.getScore());
        System.out.println("Word: " + round.getWordState());
        System.out.println("Guessed: " + round.getGuessedLetters());
    }

    private void giveHintIfNeeded(Round round) {
        if (player.getLives() <= 2 && !round.isHintGiven()) {
            System.out.println("*** HINT: you're running low! ***");
            for (Hint hint : hints) {
                System.out.println(hint.getHintText(round.getWord()));
            }
            round.markHintGiven();
        }
    }

    // ---------- PROMPTS ----------

    private boolean confirmQuit() {
        while (true) {
            System.out.print("Are you sure you want to quit? (y/n): ");
            String answer = scanner.nextLine().trim().toLowerCase();

            if (answer.equals("y")) {
                return true;
            }
            if (answer.equals("n")) {
                System.out.println();
                return false;
            }
            System.out.println("Please type y or n.");
        }
    }

    private boolean askContinue() {
        System.out.println("\nYou have survived " + roundsWon + " rounds!");

        while (true) {
            System.out.println("1) Continue   2) Quit");
            System.out.print("Choose: ");
            String choice = scanner.nextLine().trim();

            if (choice.equals("1")) {
                return true;
            }
            if (choice.equals("2")) {
                return false;
            }
            System.out.println("Please type 1 or 2.");
        }
    }

    // ---------- SCORES ----------

    private void showScore() {
        System.out.println("\nScore: " + player.getScore()
                + "   |   High score: " + scoreBoard.getHighScore());
    }

    private void endGame() {
        System.out.println("\n" +
                 "@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@\n" +
                "@@@%        .@#        .@+   *@@@@+   *@:        #@@@@#        :@=   **   +@.        #@.        %@@@\n" +
                "@@@%    @@@@@@#   =%   .@+    -@@.    *@:   @@@@@@@@@@#   +#   :@=   **   +@.   %@@@@@@.   @    %@@@\n" +
                "@@@%    @-::=@#   .:   .@+     ::     *@:   :::=@@@@@@#   +#   :@=   ..   +@.   ::::@@@.   :  .*@@@@\n" +
                "@@@%    @   .@#   .:   .@+   ..  :.   *@:   :::=@@@@@@#   +#   :@*:      :#@.   ::::@@@.   :    %@@@\n" +
                "@@@%    @   .@#   =%   .@+   **  %+   *@:   @@@@@@@@@@#   +#   :@@%      @@@.   %@@@@@@.   @    %@@@\n" +
                "@@@%        .@#   =%   .@+   *@@@@+   *@:        #@@@@#        :@@@@.   @@@@.        #@.   @    %@@@\n" +
                "@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@\n"
                 );
        System.out.println("Words guessed: " + player.getScore());

        if (scoreBoard.submit(player.getScore())) {
            System.out.println("NEW HIGH SCORE!");
        } else {
            System.out.println("High score: " + scoreBoard.getHighScore());
        }
        System.out.println("=================================\n");
    }
}