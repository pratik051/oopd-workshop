package wrokshop3;

/**
 * Demonstrates inheritance of a class with a final method.
 */
public class StrictCompetitionRules extends CompetitionRules {
    // This would cause a compile-time error because displayRules() is final:
    // @Override
    // public void displayRules() { System.out.println("Changed rules"); }
}
