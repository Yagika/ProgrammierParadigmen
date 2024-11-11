package src.main.java.statistics;

import src.main.java.scenarios.Scenario;

import java.util.*;
/**
 * MAIN CLASS Author: Moritz & Larissa.
 * <p>
 * JAVA DOC Author: Larissa.
 * <p>
 * The Statistics class provides various statistical methods for generating random values,
 * such as catastrophe timestamps and renovation schedules. It also calculates random values
 * based on normal distribution for different simulation scenarios.
 * <p>
 * STYLE: OBJECT-ORIENTED, because it uses encapsulation (it hides internal details like how random numbers are generated),
 *              abstraction (it provides simple methods to interact with complex logic), and modularity (it groups related functionality together)
 * <p>
 * GOOD: The Statistics class focuses only on generating statistical values and performing calculations related to randomnes.
 * BAD: The Statistics class is tightly coupled to the Random class, which means it directly depends on it for its behavior.
 * BAD: The class doesn't handle potential errors that might arise from invalid input (e.g., negative standard deviations).
 */

public class Statistics {

    /**
     * Random object used for generating random numbers
     */
    private Random random = new Random();

    /**
     * Calculates a random number based on a mean and standard deviation.
     *
     * PRECONDITION: stdDev >= 0.
     * POSTCONDITION: Returns a random integer within approximately one standard deviation of the mean.
     *
     * @param mean   the average value
     * @param stdDev the deviation from the average
     * @return a rounded random number
     */
    public int calculateRandomNumberWithDeviation(int mean, double stdDev) {
        double randomValue = random.nextGaussian() * stdDev + mean;
        return (int) Math.max(mean - stdDev, Math.min(mean + stdDev, Math.round(randomValue)));
    }

    /**
     * Returns a random timestamp for a catastrophe event (within 300 years).
     *
     * POSTCONDITION: Returns an integer between 0 and 300.
     *
     * @return a random value between 0 and 300
     */
    public int returnCatastropheTimestamp() {
        //catastrophe in the first 50 or 100 years: likelihood 50/300 bzw. 100/300
        return random.nextInt(300 + 1);
    }

    /**
     * Returns whether a catastrophe is fatal.
     *
     * POSTCONDITION: Returns true if the catastrophe is fatal, otherwise false.
     *
     * @return true if the catastrophe is fatal, false otherwise
     */
    public boolean isFatalCatastrophe() {
        return random.nextBoolean();
    }

    /**
     * Calculates renovation timestamps over the lifetime of a building.
     *
     * PRECONDITION: cycle > 0, standardDev >= 0, lifetime > 0.
     * POSTCONDITION: Returns an array of renovation timestamps within the building's lifetime.
     *
     * @param cycle       renovation cycle
     * @param standardDev deviation from the cycle
     * @param lifetime    building's lifetime
     * @return an array of renovation timestamps
     *
     * ERROR: Does not validate that cycle is greater than 0 => runs into infinite loop if cycle is 0
     */
    private int[] computeRenovationTimeStamps(int cycle, int standardDev, int lifetime) {
        //every 20 years, a renovation is due
        List<Integer> renovationTimeStampsList = new ArrayList<>();
        renovationTimeStampsList.add(calculateRandomNumberWithDeviation(cycle, standardDev));

        while (renovationTimeStampsList.getLast() < lifetime + 20) {
            //calculate next renovation cycle
            int renovationCycle = calculateRandomNumberWithDeviation(cycle, standardDev);
            renovationTimeStampsList.add(renovationTimeStampsList.getLast() + renovationCycle);
        }
        //convert list to array
        int[] renovationTimeStamps = new int[renovationTimeStampsList.size()];
        for (int i = 0; i < renovationTimeStampsList.size(); i++) {
            renovationTimeStamps[i] = renovationTimeStampsList.get(i);
        }
        return renovationTimeStamps;
    }

    /**
     * Returns renovation timestamps based on the scenario.
     *
     * PRECONDITION: scenario is initialized and has cycle > 0, standardDev >= 0, lifetime > 0.
     * POSTCONDITION: Returns an array of renovation timestamps based on the scenario.
     *
     * @param scenario the scenario
     * @return renovation timestamps
     */
    public int[] returnRenovationTimeStamps(Scenario scenario) {
        int cycle = scenario.getRenovationCycle();
        int standardDev = scenario.getRenovationStandardDeviation();
        int lifetime = scenario.getLifetime();

        return computeRenovationTimeStamps(cycle, standardDev, lifetime);
    }

    /**
     * Returns a random integer between 0 (inclusive) and the specified maximum value (inclusive).
     *
     * PRECONDITION: max >= 0.
     * POSTCONDITION: Returns an integer between 0 and max.
     *
     * @param max the upper bound (inclusive) for the random number generation.
     * @return a randomly generated integer between 0 and max (inclusive).
     */
    public int returnRandom(int max) {
        return random.nextInt(max + 1);
    }
}
