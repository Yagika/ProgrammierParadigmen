package src.main.java.simulation;

public class ScenarioResults {
    int costPerResidentPerYear;
    int[] costPerResidentPerYearPerDecade;
    int emissionsPerResidentPerYear;
    int wastePerResidentPerYear;
    int[] decadeSatisfaction;
    int catastropheTimeStamp;
    int lifetime;
    int sustainabilityScore;
    int[] renovationTimeStamps;
    boolean fatalCatastrophe;
    public ScenarioResults(int costPerResidentPerYear, int[] costPerResidentPerYearPerDecade, int emissionsPerResidentPerYear, int wastePerResidentPerYear, int[] decadeSatisfaction, int catastropheTimeStamp, int lifetime, int sustainabilityScore, int[] renovationTimeStamps, boolean fatalCatastrophe) {
        this.costPerResidentPerYear = costPerResidentPerYear;
        this.costPerResidentPerYearPerDecade = costPerResidentPerYearPerDecade;
        this.emissionsPerResidentPerYear = emissionsPerResidentPerYear;
        this.wastePerResidentPerYear = wastePerResidentPerYear;
        this.decadeSatisfaction = decadeSatisfaction;
        this.catastropheTimeStamp = catastropheTimeStamp;
        this.lifetime = lifetime;
        this.sustainabilityScore = sustainabilityScore;
        this.renovationTimeStamps = renovationTimeStamps;
        this.fatalCatastrophe = fatalCatastrophe;
    }

    public boolean isFatalCatastrophe() {
        return fatalCatastrophe;
    }

    public int getSustainabilityScore() {
        return sustainabilityScore;
    }

    public int[] getRenovationTimeStamps() {
        return renovationTimeStamps;
    }

    public int getCostPerResidentPerYear() {
        return costPerResidentPerYear;
    }

    public int[] getCostPerResidentPerYearPerDecade() {
        return costPerResidentPerYearPerDecade;
    }

    public int getEmissionsPerResidentPerYear() {
        return emissionsPerResidentPerYear;
    }

    public int getWastePerResidentPerYear() {
        return wastePerResidentPerYear;
    }

    public int[] getDecadeSatisfaction() {
        return decadeSatisfaction;
    }

    public int getCatastropheTimeStamp() {
        return catastropheTimeStamp;
    }

    public int getLifetime() {
        return lifetime;
    }
}
