public class Player {
    private String name;
    private int gamesPlayed;
    private int totalAttempts;

    public Player(String name) {
        this.name = name.isEmpty() ? "Player" : name;
        this.gamesPlayed = 0;
        this.totalAttempts = 0;
    }

    public String getName() {
        return name;
    }

    public void recordGame(int attempts) {
        gamesPlayed++;
        totalAttempts += attempts;
    }

    public int getGamesPlayed() {
        return gamesPlayed;
    }

    public double getAverageAttempts() {
        return gamesPlayed == 0 ? 0 : (double) totalAttempts / gamesPlayed;
    }
}