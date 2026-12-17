package wrokshop3;

import java.util.Arrays;

/**
 * Parent class for the encapsulation, validation, overloading and overriding
 * exercises. competitorID is final, so it is assigned only in the constructor.
 */
public class XXXCompetitor {
    private final int competitorID;
    private Name name;
    private String level;
    private String country;
    private double[] scores;

    public XXXCompetitor(int competitorID, Name name, String level,
                         String country, double[] scores) {
        if (competitorID < 0) {
            throw new IllegalArgumentException("competitorID cannot be negative.");
        }
        this.competitorID = competitorID;
        setName(name);
        setLevel(level);
        setCountry(country);
        setScores(scores);
    }

    public int getCompetitorID() { return competitorID; }
    public Name getName() { return name; }
    public String getLevel() { return level; }
    public String getCountry() { return country; }
    public double[] getScores() { return Arrays.copyOf(scores, scores.length); }

    public void setName(Name name) {
        if (name == null) throw new IllegalArgumentException("Name cannot be null.");
        this.name = name;
    }

    public void setLevel(String level) {
        if (!"Beginner".equals(level) && !"Intermediate".equals(level)
                && !"Advanced".equals(level)) {
            throw new IllegalArgumentException(
                "Level must be Beginner, Intermediate, or Advanced.");
        }
        this.level = level;
    }

    public void setCountry(String country) {
        if (country == null || country.trim().isEmpty()) {
            throw new IllegalArgumentException("Country cannot be empty.");
        }
        this.country = country;
    }

    public void setScores(double[] scores) {
        if (scores == null || scores.length == 0) {
            throw new IllegalArgumentException("At least one score is required.");
        }
        for (double score : scores) {
            if (score < 0 || Double.isNaN(score) || Double.isInfinite(score)) {
                throw new IllegalArgumentException("Scores must be valid non-negative numbers.");
            }
        }
        this.scores = Arrays.copyOf(scores, scores.length);
    }

    // Average score. Subclasses override this method.
    public double getOverallScore() {
        return getOverallScore(scores);
    }

    // Overload 1: calculate a simple average for a supplied score array.
    public double getOverallScore(double[] values) {
        validateValues(values);
        double total = 0;
        for (double value : values) total += value;
        return total / values.length;
    }

    // Overload 2: weighted average. Higher level competitors get higher weight.
    public double getOverallScore(double[] values, double[] weights) {
        validateValues(values);
        if (weights == null || values.length != weights.length) {
            throw new IllegalArgumentException("Scores and weights must have equal lengths.");
        }
        double weightedTotal = 0;
        double totalWeight = 0;
        for (int i = 0; i < values.length; i++) {
            if (weights[i] < 0) throw new IllegalArgumentException("Weights cannot be negative.");
            weightedTotal += values[i] * weights[i];
            totalWeight += weights[i];
        }
        if (totalWeight == 0) throw new IllegalArgumentException("Total weight must be greater than zero.");
        return weightedTotal / totalWeight;
    }

    protected double levelMultiplier() {
        if ("Beginner".equals(level)) return 1.0;
        if ("Intermediate".equals(level)) return 1.1;
        return 1.2;
    }

    protected double[] scoreValues() { return getScores(); }

    private void validateValues(double[] values) {
        if (values == null || values.length == 0) {
            throw new IllegalArgumentException("Scores cannot be empty.");
        }
    }

    public String getFullDetails() {
        return "ID: " + competitorID + ", Name: " + name
            + ", Level: " + level + ", Country: " + country
            + ", Overall score: " + String.format("%.2f", getOverallScore());
    }

    @Override
    public String toString() { return getFullDetails(); }
}
