import java.util.Scanner;
import java.util.Random;

public class wordle {
    public static void main(String[] args) {
        String[] words = {"PYTHON", "JAVAS", "CODES", "STEEL", "GAMES"};
        int WORD_LENGTH = 5;
        int MAX_GUESSES = 6;

        Random rand = new Random();
        String secretWord = words[rand.nextInt(words.length)];
        
        Scanner scanner = new Scanner(System.in);
        int guesses = 0;
        boolean hasWon = false;

        System.out.println("Guess the " + WORD_LENGTH + "-letter word. You have " + MAX_GUESSES + " tries.");

        while (guesses < MAX_GUESSES && !hasWon) {
            System.out.print("Enter your guess: ");
            String guess = scanner.nextLine().toUpperCase();

            if (guess.length() != WORD_LENGTH) {
                System.out.println("Your guess must be " + WORD_LENGTH + " letters long.");
                continue;
            }

            guesses++;
            if (guess.equals(secretWord)) {
                hasWon = true;
                break;
            }

            String feedback = "";
            for (int i = 0; i < WORD_LENGTH; i++) {
                char guessChar = guess.charAt(i);
                if (guessChar == secretWord.charAt(i)) {
                    feedback += "[" + guessChar + "] "; // Correct position
                } else if (secretWord.indexOf(guessChar) != -1) {
                    feedback += "(" + guessChar + ") "; // Wrong position
                } else {
                    feedback += "[_] "; // Not in word
                }
            }
            System.out.println(feedback);
            System.out.println("You have " + (MAX_GUESSES - guesses) + " guesses left.");
        }
        
        if (hasWon) {
            System.out.println("You got it! The word was " + secretWord + ".");
        } else {
            System.out.println("Game over! The word was " + secretWord + ".");
        }
        scanner.close();
    }
}