import java.util.Scanner;
import java.util.ArrayList;
public class App {
    public static void main(String[] args) throws Exception {


        String word = "pizza";

        Scanner scanner = new Scanner(System.in);
        ArrayList<Character> wordState = new ArrayList<>();
        int wrongGuesses = 0;

        for(int i = 0; i < word.length(); i++) {
            wordState.add('_');
        }
        System.out.println(" \n" +
                "───▄▀▀▀▄▄▄▄▄▄▄▀▀▀▄───\n" +
                "───█▒▒░░░░░░░░░▒▒█───\n" +
                "────█░░█░░░░░█░░█────\n" +
                "─▄▄──█░░░▀█▀░░░█──▄▄─\n" +
                "█░░█─▀▄░░░░░░░▄▀─█░░█\n" +
                "█▀▀▀▀▀▀▀▀▀▀▀▀▀▀▀▀▀▀▀▀█\n" +
                "█░░╦─╦╔╗╦─╔╗╔╗╔╦╗╔╗░░█\n" +
                "█░░║║║╠─║─║─║║║║║╠─░░█\n" +
                "█░░╚╩╝╚╝╚╝╚╝╚╝╩─╩╚╝░░█\n" +
                "█▄▄▄▄▄▄▄▄▄▄▄▄▄▄▄▄▄▄▄▄█");


        while(wrongGuesses < 6) {
            System.out.print("Word: ");

            for (char c : wordState) {
                System.out.print(c + " ");
            }

            System.out.println();

            System.out.println("Guess a letter: ");
            char guess = scanner.next().toLowerCase().charAt(0);

            if (word.indexOf(guess) >= 0) {
                System.out.print("Correct Guess!\n");
            }

            for (int i = 0; i < word.length(); i++) {
                if (word.charAt(i) == guess) {
                    wordState.set(i, guess);
                } else {
                    wrongGuesses++;
                    System.out.println("WRONG GUESS!\n");
                }
            }



        }
        System.out.println(getHangManArt(0));



        scanner.close();


    }
    static String getHangManArt(int wrongGuesses) {

        return switch (wrongGuesses) {
            case 0 -> """
                    
                    
                    
                    """;
            case 1 -> """
                       o
                    
                    
                    """;
            case 2 -> """
                       o
                       |
                    
                    """;
            case 3 -> """
                       o
                      /|
                   
                    """;
            case 4 -> """
                       o
                      /|\\
                    
                    """;
            case 5 -> """
                       o
                      /|\\
                      /
                     """;
            case 6 -> """
                      ⠀o
                      /|\\
                      / \\⠀⠀⠀
                     """;

            default -> "";

        };

    }
}
