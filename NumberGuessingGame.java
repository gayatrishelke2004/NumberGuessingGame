import java.util.Random;
import java.util.Scanner;

public class NumberGuessingGame {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random rand = new Random();

        int numberToGuess = rand.nextInt(100) + 1; // Random number 1–100
        int guess = 0;
        int attempts = 0;

        System.out.println(" Welcome to the Number Guessing Game!");
        System.out.println("I have selected a number between 1 and 100.");
        System.out.println("Can you guess it?");

        while (guess != numberToGuess) {
            System.out.print("Enter your guess: ");
            
            // Check if input is valid integer
            if (!sc.hasNextInt()) {
                System.out.println(" Please enter a valid number.");
                sc.next();
                continue;
            }

            guess = sc.nextInt();
            attempts++;

            if (guess < numberToGuess) {
                System.out.println("Too low! 📉");
            } else if (guess > numberToGuess) {
                System.out.println("Too high! 📈");
            } else {
                System.out.println("✅ Congratulations! You guessed it in " + attempts + " attempts.");
            }
        }

        sc.close();
    }
}
