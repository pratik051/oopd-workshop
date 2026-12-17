package wrokshop3;

public class ShootingCompetitor extends Competitor {
    private final int targetsHit;

    public ShootingCompetitor(int id, String name, int targetsHit) {
        super(id, name);
        this.targetsHit = targetsHit;
    }

    public void showShootingStats() {
        System.out.println(getName() + " hit " + targetsHit + " targets.");
    }

    @Override
    public double getOverallScore() { return targetsHit * 8.0; }

    @Override
    public String getFullDetails() {
        return super.getFullDetails() + ", Targets hit: " + targetsHit;
    }
}
