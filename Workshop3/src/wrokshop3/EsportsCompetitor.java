package wrokshop3;

public class EsportsCompetitor extends Competitor {
    private final String gamePlayed;
    private final int wins;

    public EsportsCompetitor(int id, String name, String gamePlayed, int wins) {
        super(id, name);
        this.gamePlayed = gamePlayed;
        this.wins = wins;
    }

    public String getGamePlayed() { return gamePlayed; }
    public void showEsportsStats() {
        System.out.println(getName() + " plays " + gamePlayed + " and has " + wins + " wins.");
    }

    @Override
    public double getOverallScore() { return wins * 5.0; }

    @Override
    public String getFullDetails() {
        return super.getFullDetails() + ", Game: " + gamePlayed + ", Wins: " + wins;
    }
}
