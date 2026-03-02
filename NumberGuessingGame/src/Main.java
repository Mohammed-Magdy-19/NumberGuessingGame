import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter your name: ");
        String name = scanner.nextLine().trim();

        Player player = new Player(name);
        GameEngine engine = new GameEngine();

        Game game = new Game(player, engine);
        game.run();

        engine.close();
        scanner.close();

        System.out.println("\nThanks for playing! See you next time.");
    }
}