import java.util.Scanner;

public class GameEngine {

    private static final int MAX_NUMBER = 100;
    private final Scanner input = new Scanner(System.in);

    public GameEngine() {
    }

    public int playOneGame() {
        int secretNumber = (int) (Math.random() * MAX_NUMBER) + 1;
        int attempts = 0;
        boolean guessed = false;
        boolean gaveUp = false;

        System.out.println("\nI'm thinking of a number between 1 and " + MAX_NUMBER + "...");
        System.out.println("(Type -1 at any time to give up)");

        while (!guessed && !gaveUp) {
            int guess = getValidGuessOrGiveUp();

            if (guess == -1) {
                gaveUp = true;
                System.out.println("You gave up! The number was: " + secretNumber);
                break;
            }

            attempts++;

            if (guess == secretNumber) {
                guessed = true;
                System.out.println("Correct! You got it!");
            } else if (guess < secretNumber) {
                System.out.println("Too low → try higher!");
            } else {
                System.out.println("Too high → try lower!");
            }
        }

        return gaveUp ? -1 : attempts;
    }

    private int getValidGuessOrGiveUp() {
        while (true) {
            System.out.print("Your guess: ");
            String line = input.nextLine().trim();

            try {
                int guess = Integer.parseInt(line);

                if (guess == -1 || (guess >= 1 && guess <= MAX_NUMBER)) {
                    return guess;
                }

                System.out.println("Number must be between 1 and " + MAX_NUMBER + " (or -1 to give up).");
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number (or -1 to give up).");
            }
        }
    }

    public boolean wantToPlayAgain() {
        while (true) {
            System.out.print("\nPlay again? (y/n): ");
            String ans = input.nextLine().trim().toLowerCase();
            if (ans.equals("y") || ans.equals("yes")) return true;
            if (ans.equals("n") || ans.equals("no")) return false;
            System.out.println("Please answer y or n.");
        }
    }

    public void close() {
        input.close();
    }
}