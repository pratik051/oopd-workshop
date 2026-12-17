package wrokshop3;

/** Separate hierarchy used for the upcasting/downcasting exercises. */
public class Competitor {
    private final int id;
    private final String name;

    public Competitor(int id, String name) {
        this.id = id;
        this.name = name;
    }

    public int getId() { return id; }
    public String getName() { return name; }

    public double getOverallScore() { return 0.0; }

    public String getFullDetails() {
        return "Competitor ID: " + id + ", Name: " + name
            + ", Overall score: " + String.format("%.2f", getOverallScore());
    }
}
