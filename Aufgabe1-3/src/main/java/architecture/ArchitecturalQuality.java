package src.main.java.architecture;

import src.main.java.scenarios.Scenario;
import src.main.java.statistics.Statistics;

/**
 * Represents the architectural quality of a building based on its design,
 * historical, and community values. The quality is calculated as a weighted
 * average of these values, with an added luck component to reflect variability.
 */
public class ArchitecturalQuality {
    Statistics statistics = new Statistics();
    private int designValue;
    private int historicalValue;
    private int communityValue;
    private int architecturalValue;


    /**
     * Constructs an instance of {@link ArchitecturalQuality} with random values
     * for design, historical, and community significance.
     */
    public ArchitecturalQuality(Scenario scenario) {
        this.designValue = statistics.returnRandom(100);
        this.historicalValue = statistics.returnRandom(100);
        this.communityValue = statistics.returnRandom(100);
    }

    /**
     * Calculates the overall architectural quality score based on the weighted
     * contributions of design, historical, and community values. The score is
     * influenced by the provided scenario type.
     *
     * @param scenario The scenario type that influences the architectural quality.
     */
    public void calculateArchitecturalQuality(Scenario scenario){
        double designWeight = 0.4;
        double historicalWeight = 0.4;
        double communityWeight = 0.2;


        double baseScore = (designValue * designWeight) +
                (historicalValue * historicalWeight) +
                (communityValue * communityWeight);

        int luckComponent = statistics.returnRandom(21) - 10;
        int finalScore = (int)(baseScore + luckComponent);


        this.architecturalValue = Math.clamp(finalScore, 0, 100);

    }

    /**
     * Retrieves the calculated architectural quality score for the building.
     *
     * @return The architectural quality score, which is an integer value
     *         ranging from 0 to 100, reflecting the weighted assessment
     *         based on design, historical, and community values,
     *         along with any luck component adjustments.
     */
    public int getArchitecturalQuality(){
        return this.architecturalValue;
    }
}
