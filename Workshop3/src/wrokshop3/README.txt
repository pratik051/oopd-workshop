OODP WORKSHOP 3 - JAVA / ECLIPSE
================================

Package name (as requested): wrokshop3

CONTENTS
--------
1. Encapsulation and access modifiers:
   - XXXCompetitor uses private fields and public getters/setters.
   - competitorID is final and is assigned in the constructor.
   - Setter validation rejects negative IDs, invalid levels and invalid data.
2. Immutable object:
   - Name has final fields, a constructor and no setters.
3. Polymorphism:
   - BeginnerCompetitor, IntermediateCompetitor and AdvancedCompetitor
     override getOverallScore() with different multipliers.
   - Main demonstrates runtime polymorphism.
4. Overloading:
   - getOverallScore(double[]) calculates a simple average.
   - getOverallScore(double[], double[]) calculates a weighted average.
5. Static/final topic:
   - competitorID is final.
   - CompetitionRules.displayRules() is final.
   - StrictCompetitionRules shows the attempted override commented out.
6. Upcasting/downcasting:
   - Competitor parent with ArcheryCompetitor, EsportsCompetitor and
     ShootingCompetitor subclasses.
   - Main demonstrates upcasting, ArrayList<Competitor>, instanceof,
     safe downcasting, and handling ClassCastException.

IMPORTANT NOTES
---------------
- The worksheet first asks for setters for all fields, but later specifically
  requires competitorID to be final. A final ID cannot have a working setter.
  Therefore this solution provides getCompetitorID() but intentionally no
  setCompetitorID().
- The worksheet's requested final-method override and invalid reference call
  are compile-time errors. They are included as comments so the complete
  Eclipse project remains buildable. Remove the comment markers to observe
  those compiler errors.
- Name is immutable. To change a competitor's name, assign a new Name object
  through XXXCompetitor.setName(), rather than modifying an existing Name.

RUN IN ECLIPSE
-------------
1. Extract this ZIP file.
2. Open Eclipse.
3. Select File > Import.
4. Select General > Existing Projects into Workspace > Next.
5. Browse to the extracted Workshop3_Eclipse folder.
6. Select the project and click Finish.
7. Expand src > wrokshop3.
8. Open Main.java and choose Run > Run As > Java Application.

The project uses standard Java syntax compatible with Java 8 or later.
