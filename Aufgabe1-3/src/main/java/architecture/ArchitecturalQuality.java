package src.main.java.architecture;

import src.main.java.statistics.Statistics;

/**
 * MAIN CLASS Author: Larissa.
 * <p>
 * JAVA DOC Author: Yana.
 * <p>
 * STYLE: OBJECT-ORIENTED
 * <p>
 * Represents the architectural quality of a building based on its design,
 * historical, and community values. The quality is calculated as a weighted
 * average of these values, with an added luck component to reflect variability.
 * <p>
 * GOOD: The class clearly calculates architectural quality based on weighted factors.
 * GOOD: Randomness is introduced through a luck component, simulating unpredictability.*
 * BAD: Hardcoded weights and luck range reduce flexibility.
 * ERROR: Lack of flexibility (Hardcoded weights and luck range).
 * SOLUTION: Allow passing of weights and luck range as parameters for better flexibility.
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
     * <p>
     * Postconditions: An instance of ArchitecturalQuality is created, and the architectural quality score is calculated.
     */
    public ArchitecturalQuality() {
        this.designValue = statistics.returnRandom(100);
        this.historicalValue = statistics.returnRandom(100);
        this.communityValue = statistics.returnRandom(100);

        this.calculateArchitecturalQuality();
    }

    /**
     * Calculates the overall architectural quality score based on the weighted
     * contributions of design, historical, and community values. The score is
     * influenced by the provided scenario type.
     * <p>
     * Preconditions: The designValue, historicalValue, and communityValue must be set (calculated at constructor).
     * Postconditions: The architectural quality score is calculated and set within the valid range of 0 to 100.
     */
    public void calculateArchitecturalQuality() {
        double designWeight = 0.4;
        double historicalWeight = 0.4;
        double communityWeight = 0.2;


        double baseScore = (designValue * designWeight) +
                (historicalValue * historicalWeight) +
                (communityValue * communityWeight);


        int luckComponent = statistics.returnRandom(21) - 10;
        int finalScore = (int) (baseScore + luckComponent);


        this.architecturalValue = Math.clamp(finalScore, 0, 100);

    }

    /**
     * Retrieves the calculated architectural quality score for the building.
     * <p>
     * Preconditions: The architectural quality score must have been calculated (either in the constructor or via calculateArchitecturalQuality).
     * Postconditions: Returns the architectural quality score.
     *
     * @return The architectural quality score, which is an integer value ranging from 0 to 100, reflecting the weighted
     * assessment based on design, historical, and community values, along with any luck component adjustments.
     */
    public int getArchitecturalQuality() {
        return this.architecturalValue;
    }
}
