package wrokshop3;

public class ArcheryCompetitor extends Competitor {
    private final int arrowsHit;

    public ArcheryCompetitor(int id, String name, int arrowsHit) {
        super(id, name);
        this.arrowsHit = arrowsHit;
    }

    @Override
    public double getOverallScore() { return arrowsHit * 10.0; }

    public void showArcheryTechnique() {
        System.out.println(getName() + " is demonstrating archery technique.");
    }

    @Override
    public String getFullDetails() {
        return super.getFullDetails() + ", Arrows hit: " + arrowsHit;
    }
}
