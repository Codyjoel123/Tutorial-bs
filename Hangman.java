import java.util.Scanner;
import java.util.ArrayList;

public class Hangman {
    public static void main(String[] args){
        String word = "Shawarma";
        Scanner scan = new Scanner(System.in);
        ArrayList<Character> empty = new ArrayList<>();
        int wrong = 0;

        for(int i = 0; i<word.length();i++){
            empty.add('_');
        }
        System.out.println("Welcome to WordGuess!");
        displayWord(empty);
        while(empty.contains('_') && wrong < 12){
            System.out.print("Enter your guess: ");
            String input = scan.nextLine().trim();
            if(input.isEmpty()){
                continue;
            }
            char guess = input.charAt(0);
            boolean found = false;
            for(int i = 0; i < word.length(); i++){
                if(Character.toLowerCase(word.charAt(i)) == Character.toLowerCase(guess)){
                    empty.set(i, word.charAt(i));
                    found = true;
                }
            }
            if(!found){
                System.out.println(Art(wrong));
                wrong++;
                System.out.println("Try again");
            }
            displayWord(empty);
        }
        if(empty.contains('_')){System.out.println("You lost :/");}
        else{System.out.println("Winner winner chicken dinner!!!");}
        scan.close();
    }

    private static void displayWord(ArrayList<Character> letters){
        for(char letter : letters){
            System.out.print(letter + " ");
        }
        System.out.println();
    }

    public static String Art(int wrong) {
        return switch (wrong) {
                case 0, 1 -> "";
                case 2 -> """
                         O
                        """;
                case 3 -> """
                         O
                         |
                        """;
                case 4 -> """
                         O
                        /|\\
                        """;
                case 5 -> """
                         O
                        /|\\
                        /
                        """;
                case 6 -> """
                         O
                        /|\\
                        / \\
                        """;
                case 7 -> """
                         O
                        /|\\
                         |
                        / \\
                        """;
                case 8 -> """
                         O
                        //|\\
                         |
                        / \\
                        """;
                case 9 -> """
                         O
                        //|\\\\
                         |
                        / \\
                        """;
                case 10 -> """
                         O
                        //|\\\\
                         |
                        // \\
                        """;
                case 11 -> """
                         O
                        //|\\\\
                         |
                        // \\\\
                        """;
                default -> throw new IllegalArgumentException("wrong must be between 0 and 11");
        };
    }  
}

