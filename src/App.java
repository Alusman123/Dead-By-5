import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.Random;
import java.util.ArrayList;
import java.util.Scanner;
public class App {
    public static void main(String[] args) {

        String filepath = "word.txt";
        ArrayList<String> words = new ArrayList<>();

        try(BufferedReader reader = new BufferedReader(new FileReader(filepath))){
                String line;
                while ((line = reader.readLine()) != null){
                    words.add(line.trim());
                }
        } catch(FileNotFoundException e) {
            System.out.println("COULD NOT FIND FILE");
        } catch (IOException e ){
            System.out.println("something went wrong");
        }

        Random random = new Random();

        String word = words.get(random.nextInt(words.size()));

        System.out.println(word);


        Scanner scanner = new Scanner(System.in);
        ArrayList<Character> wordState = new ArrayList<>();
        int wrongGuesses = 0;

        for (int i = 0; i < word.length(); i++) {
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


        while (wrongGuesses < 6) {
            System.out.println(getHangManArt(wrongGuesses));
            System.out.print("Word: ");

            for (char c : wordState) {
                System.out.print(c + " ");
            }
            System.out.println();

            System.out.print("Guess a letter: ");
            char guess = scanner.next().toLowerCase().charAt(0);

            if (word.indexOf(guess) >= 0) {
                System.out.println("Correct Guess!\n");

                for(int i = 0; i < word.length(); i++) {
                    if(word.charAt(i) == guess) {
                        wordState.set(i, guess);
                    }
                }
                if(!wordState.contains('_')) {
                    System.out.println(getHangManArt(wrongGuesses));
                    System.out.println("YOU WIN");
                    System.out.println("THE WORD WAS "  + word );
                    break;
                }
            } else {
                wrongGuesses++;
                System.out.println("Wrong Guess!\n");
            }
    }


        if(wrongGuesses >= 6) {
            System.out.println(getHangManArt(wrongGuesses));
            System.out.println("Game Over!\n");
            System.out.println("The word was: " + word);
        }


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
