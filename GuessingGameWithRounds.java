import java.util.Random;
import java.util.Scanner;

public class GuessingGameWithRounds {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        final int MAX_ATTEMPTS = 5;
        final int MIN = 1;
        final int MAX = 100;

        int roundsPlayed = 0;
        int roundsWon = 0;
        boolean playAgain = true;

        System.out.println(" Welcome to the Multi-Round Number Guessing Game!");

        while (playAgain) {
            int targetNumber = random.nextInt(MAX - MIN + 1) + MIN;
            int attemptsLeft = MAX_ATTEMPTS;
            boolean guessedCorrectly = false;

            roundsPlayed++;
            System.out.println("\n Round " + roundsPlayed + ": Guess a number between " + MIN + " and " + MAX);
            System.out.println("You have " + MAX_ATTEMPTS + " attempts.");

            while (attemptsLeft > 0) {
                System.out.print("Enter your guess: ");
                int guess;

                try {
                    guess = Integer.parseInt(scanner.nextLine());
                } catch (NumberFormatException e) {
                    System.out.println(" Invalid input. Please enter a valid number.");
                    continue;
                }

                if (guess < MIN || guess > MAX) {
                    System.out.println(" Your guess must be between " + MIN + " and " + MAX);
                    continue;
                }

                attemptsLeft--;

                if (guess == targetNumber) {
                    System.out.println("🎉 Correct! You guessed the number!");
                    guessedCorrectly = true;
                    roundsWon++;
                    break;
                } else if (guess < targetNumber) {
                    System.out.println(" Too low. Attempts left: " + attemptsLeft);
                } else {
                    System.out.println(" Too high. Attempts left: " + attemptsLeft);
                }
            }

            if (!guessedCorrectly) {
                System.out.println(" You've used all attempts. The number was: " + targetNumber);
            }

            // Ask if user wants to play another round
            System.out.print("\nDo you want to play another round? (yes/no): ");
            String response = scanner.nextLine().trim().toLowerCase();
            playAgain = response.equals("yes") || response.equals("y");
        }

        // Final Score
        System.out.println("\n Game Over!");
        System.out.println("Total Rounds Played: " + roundsPlayed);
        System.out.println("Rounds Won: " + roundsWon);
        System.out.println("Your Score: " + (roundsWon * 10) + " points  (10 pts per win)");
        System.out.println("Thanks for playing!");

        scanner.close();
    }
}

