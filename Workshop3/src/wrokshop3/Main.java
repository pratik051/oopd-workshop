package wrokshop3;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        System.out.println("========== 1-7: ENCAPSULATION, IMMUTABILITY, POLYMORPHISM ==========");

        Name immutableName = new Name("Aarav", "Sharma");
        BeginnerCompetitor beginner = new BeginnerCompetitor(
            101, immutableName, "Nepal", new double[] {70, 80, 75});
        IntermediateCompetitor intermediate = new IntermediateCompetitor(
            102, new Name("Maya", "Rai"), "Nepal", new double[] {80, 85, 90});
        AdvancedCompetitor advanced = new AdvancedCompetitor(
            103, new Name("Rohan", "Thapa"), "India", new double[] {90, 95, 92});

        // Setters update allowed fields. ID has no setter because it is final.
        beginner.setCountry("Bhutan");
        beginner.setLevel("Intermediate");
        beginner.setName(new Name("Aarav", "Sharma"));
        System.out.println("Updated competitor: " + beginner.getFullDetails());

        // Validation examples (uncomment one at a time to see IllegalArgumentException):
        // beginner.setLevel("Expert");
        // new BeginnerCompetitor(-1, immutableName, "Nepal", new double[] {70});

        // Name is immutable: it has getters but no setters.
        System.out.println("Immutable name remains: " + immutableName.getFullName());

        // Runtime polymorphism: reference type is parent; object is AdvancedCompetitor.
        XXXCompetitor c = advanced;
        System.out.println("Runtime polymorphism score: " + c.getOverallScore());

        // Method overloading: simple average and weighted average.
        double[] scores = {70, 80, 90};
        System.out.printf("Simple average: %.2f%n", advanced.getOverallScore(scores));
        System.out.printf("Weighted average: %.2f%n",
            advanced.getOverallScore(scores, new double[] {1, 2, 3}));

        advanced.extraTraining();

        CompetitionRules rules = new CompetitionRules();
        rules.displayRules();
        new StrictCompetitionRules().displayRules();

        System.out.println("\\n========== 8-14: UPCASTING AND DOWNCASTING ==========");

        // Upcasting: ArcheryCompetitor object stored in Competitor reference.
        Competitor archeryAsParent = new ArcheryCompetitor(201, "Sita", 9);
        System.out.println("Upcast archery score: " + archeryAsParent.getOverallScore());
        // archeryAsParent.showArcheryTechnique(); // Compile-time error:
        // reference type Competitor does not declare showArcheryTechnique().
        ((ArcheryCompetitor) archeryAsParent).showArcheryTechnique();

        // Create each subclass, upcast, and store in ArrayList<Competitor>.
        ArrayList<Competitor> competitors = new ArrayList<Competitor>();
        competitors.add(new ArcheryCompetitor(202, "Anil", 8));
        competitors.add(new EsportsCompetitor(203, "Nisha", "Valorant", 12));
        competitors.add(new ShootingCompetitor(204, "Kabir", 10));

        System.out.println("\\nFull details using polymorphism:");
        for (Competitor competitor : competitors) {
            System.out.println(competitor.getFullDetails());
        }

        // Safe downcasting using instanceof for all child-specific methods.
        System.out.println("\\nSafe downcasting:");
        for (Competitor competitor : competitors) {
            if (competitor instanceof ArcheryCompetitor) {
                ((ArcheryCompetitor) competitor).showArcheryTechnique();
            } else if (competitor instanceof EsportsCompetitor) {
                ((EsportsCompetitor) competitor).showEsportsStats();
            } else if (competitor instanceof ShootingCompetitor) {
                ((ShootingCompetitor) competitor).showShootingStats();
            }
        }

        // Upcast EsportsCompetitor, check with instanceof, then downcast.
        Competitor esportsAsParent =
            new EsportsCompetitor(205, "Lina", "League of Legends", 15);
        if (esportsAsParent instanceof EsportsCompetitor) {
            EsportsCompetitor esports = (EsportsCompetitor) esportsAsParent;
            System.out.println("Game played: " + esports.getGamePlayed());
        }

        // Wrong downcast: actual object is ArcheryCompetitor, not EsportsCompetitor.
        Competitor archeryObject = new ArcheryCompetitor(206, "Bikash", 7);
        try {
            EsportsCompetitor wrongCast = (EsportsCompetitor) archeryObject;
            System.out.println(wrongCast.getGamePlayed());
        } catch (ClassCastException exception) {
            System.out.println("Caught ClassCastException: cannot cast an "
                + "ArcheryCompetitor object to EsportsCompetitor.");
        }

        System.out.println("\\nAll workshop demonstrations completed.");
    }
}
