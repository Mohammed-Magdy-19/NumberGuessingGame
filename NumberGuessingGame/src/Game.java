public class Game {

    private final Player player;
    private final GameEngine engine;

    public Game(Player player, GameEngine engine) {
        this.player = player;
        this.engine = engine;
    }

    public void run() {
        printWelcome();

        boolean playing = true;
        while (playing) {
            int result = engine.playOneGame();

            if (result == -1) {
                // Gave up
                System.out.println("No score recorded for this round.");
            } else {
                // Successful game
                player.recordGame(result);
                printGameSummary(result);
            }

            playing = engine.wantToPlayAgain();
        }

        printFinalSummary();
    }

    private void printWelcome() {
        System.out.println("======================================");
        System.out.println("     NUMBER GUESSING GAME            ");
        System.out.println("======================================");
        System.out.println("Hello, " + player.getName() + "!\n");
        System.out.println("Try to guess the number in as few attempts as possible.");
        System.out.println("You can give up anytime by typing -1.\n");
    }

    private void printGameSummary(int attempts) {
        System.out.printf("Great! You found it in %d attempts!%n", attempts);
    }

    private void printFinalSummary() {
        System.out.println("\n======================================");
        System.out.println("         GAME OVER - Summary         ");
        System.out.println("======================================");
        System.out.println("Player: " + player.getName());
        System.out.println("Games completed: " + player.getGamesPlayed());

        if (player.getGamesPlayed() > 0) {
            System.out.printf("Average attempts per game: %.1f%n", player.getAverageAttempts());
        } else {
            System.out.println("You didn't finish any game yet.");
        }

        System.out.println("======================================");
    }
}