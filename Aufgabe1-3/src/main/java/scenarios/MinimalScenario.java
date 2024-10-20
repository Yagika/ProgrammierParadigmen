package src.main.java.scenarios;

import src.main.java.scenarios.Scenario;
import src.main.java.statistics.Statistics;

/**
 * Represents a minimal construction scenario.
 * This class extends the abstract class Scenario and provides basic attributes
 * and methods relevant to a minimal construction context.
 */
public class MinimalScenario extends Scenario {
    /**
     * Name of the scenario
     */
    String name = "Minimal-Scenario";

    /**
     * Statistics object used for generating random values with deviations
     */
    Statistics statistics = new Statistics();

    /**
     * Number of residents in the scenario
     */
    int numberOfResidents = 50;

    /**
     * Returns the name of the scenario.
     *
     * @return the scenario name
     */
    @Override
    public String getName() {
        return name;
    }

    /**
     * Initializes the scenario by setting up the number of residents.
     */
    @Override
    public void initiate() {
        numberOfResidents = statistics.calculateRandomNumberWithDeviation(50, 10);
    }

    /**
     * Returns the construction costs for this scenario.
     *
     * @return total construction costs based on the number of residents
     */
    @Override
    public int getConstructionCosts() {
        return statistics.calculateRandomNumberWithDeviation(100000, 650) * numberOfResidents;
    }

    /**
     * Returns the construction emissions for this scenario.
     *
     * @return total construction emissions based on the number of residents
     */
    @Override
    public int getConstructionEmissions() {
        return statistics.calculateRandomNumberWithDeviation(200, 15) * numberOfResidents;
    }

    /**
     * Returns the renovation costs for this scenario.
     *
     * @return total renovation costs based on the number of residents
     */
    @Override
    public int getRenovationCosts() {
        return statistics.calculateRandomNumberWithDeviation(17500, 1500) * numberOfResidents;
    }

    /**
     * Returns the renovation emissions for this scenario.
     *
     * @return total renovation emissions based on the number of residents
     */
    @Override
    public int getRenovationEmissions() {
        return statistics.calculateRandomNumberWithDeviation(3000, 250) * numberOfResidents;
    }

    /**
     * Returns the increase in resident satisfaction after renovations.
     *
     * @return increase in satisfaction due to renovations
     */
    @Override
    public int getSatisfactionIncrease() {
        return statistics.calculateRandomNumberWithDeviation(15, 3);
    }

    /**
     * Returns the waste produced during renovations.
     *
     * @return total renovation waste based on the number of residents
     */
    @Override
    public int getRenovationWaste() {
        return statistics.calculateRandomNumberWithDeviation(150, 20) * numberOfResidents;
    }

    /**
     * Returns the operating emissions for this scenario.
     *
     * @return total operating emissions based on the number of residents
     */
    @Override
    public int getOperatingEmissions() {
        return statistics.calculateRandomNumberWithDeviation(1200, 100) * numberOfResidents;
    }

    /**
     * Returns the operating costs for this scenario.
     *
     * @return total operating costs based on the number of residents
     */
    @Override
    public int getOperatingCosts() {
        return statistics.calculateRandomNumberWithDeviation(2500, 200) * numberOfResidents;
    }

    /**
     * Returns the number of residents in this scenario.
     *
     * @return the number of residents
     */
    @Override
    public int getNumberOfResidents() {
        return numberOfResidents;
    }

    /**
     * Returns the expected lifetime of the building in this scenario.
     *
     * @return the building's lifetime in years
     */
    @Override
    public int getLifetime() {
        return statistics.calculateRandomNumberWithDeviation(50, 5);
    }


    /**
     * Returns the demolition costs for this scenario.
     *
     * @return total demolition costs based on the number of residents
     */
    @Override
    public int getDemolitionCosts() {
        return statistics.calculateRandomNumberWithDeviation(10000, 1000) * numberOfResidents;
    }

    /**
     * Returns the demolition emissions for this scenario.
     *
     * @return total demolition emissions based on the number of residents
     */
    @Override
    public int getDemolitionEmissions() {
        return statistics.calculateRandomNumberWithDeviation(2000, 200) * numberOfResidents;
    }

    /**
     * Returns the amount of waste produced during demolition.
     *
     * @return total demolition waste based on the number of residents
     */
    @Override
    public int getDemolitionWaste() {
        return statistics.calculateRandomNumberWithDeviation(4000, 300) * numberOfResidents;
    }

    /**
     * Returns the initial satisfaction level of residents.
     *
     * @return initial resident satisfaction level
     */
    @Override
    public int getInitialResidentSatisfaction() {
        return statistics.calculateRandomNumberWithDeviation(65, 5);
    }

    /**
     * Returns the average satisfaction decline per year.
     *
     * @return the annual decline in satisfaction
     */
    @Override
    public int getAverageSatisfactionDeclinePerYear() {
        return statistics.calculateRandomNumberWithDeviation(3, 1);
    }


}
