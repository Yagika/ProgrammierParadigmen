package src.main.java.scenarios;

import src.main.java.statistics.Statistics;

/**
 * Represents a high-quality construction scenario.
 * This class extends the abstract class Scenario and provides method implementations
 * related to construction, renovation, and operational aspects of a high-quality project.
 */
public class HighQualityScenario extends Scenario {

    /**
     * Name of the scenario
     */
    String name = "High-Quality-Scenario";
    /**
     * Statistics object for calculating random values with deviations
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
     * Initializes the scenario, setting up the number of residents.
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
        return statistics.calculateRandomNumberWithDeviation(150000, 650) * numberOfResidents;
    }

    /**
     * Returns the construction emissions for this scenario.
     *
     * @return total construction emissions based on the number of residents
     */
    @Override
    public int getConstructionEmissions() {
        return statistics.calculateRandomNumberWithDeviation(100, 5) * numberOfResidents;
    }

    /**
     * Returns the renovation costs for this scenario.
     *
     * @return total renovation costs based on the number of residents
     */
    @Override
    public int getRenovationCosts() {
        return statistics.calculateRandomNumberWithDeviation(30000, 3000) * numberOfResidents;
    }

    /**
     * Returns the renovation emissions for this scenario.
     *
     * @return total renovation emissions based on the number of residents
     */
    @Override
    public int getRenovationEmissions() {
        return statistics.calculateRandomNumberWithDeviation(1500, 150) * numberOfResidents;
    }

    /**
     * Returns the increase in resident satisfaction after renovations.
     *
     * @return increase in satisfaction due to renovations
     */
    @Override
    public int getSatisfactionIncrease() {
        return statistics.calculateRandomNumberWithDeviation(25, 5);
    }

    /**
     * Returns the waste produced during renovations.
     *
     * @return total renovation waste based on the number of residents
     */
    @Override
    public int getRenovationWaste() {
        return statistics.calculateRandomNumberWithDeviation(100, 15) * numberOfResidents;
    }

    /**
     * Returns the operating emissions for this scenario.
     *
     * @return total operating emissions based on the number of residents
     */
    @Override
    public int getOperatingEmissions() {
        return statistics.calculateRandomNumberWithDeviation(700, 50) * numberOfResidents;
    }

    /**
     * Returns the operating costs for this scenario.
     *
     * @return total operating costs based on the number of residents
     */
    @Override
    public int getOperatingCosts() {
        return statistics.calculateRandomNumberWithDeviation(1800, 200) * numberOfResidents;
    }

    /**
     * Returns the number of residents in the scenario.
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
        return statistics.calculateRandomNumberWithDeviation(100, 10);
    }


    /**
     * Returns the demolition costs for this scenario.
     *
     * @return total demolition costs based on the number of residents
     */
    @Override
    public int getDemolitionCosts() {
        return statistics.calculateRandomNumberWithDeviation(15000, 1500) * numberOfResidents;
    }

    /**
     * Returns the demolition emissions for this scenario.
     *
     * @return total demolition emissions based on the number of residents
     */
    @Override
    public int getDemolitionEmissions() {
        return statistics.calculateRandomNumberWithDeviation(1000, 120) * numberOfResidents;
    }

    /**
     * Returns the waste produced during demolition.
     *
     * @return total demolition waste based on the number of residents
     */
    @Override
    public int getDemolitionWaste() {
        return statistics.calculateRandomNumberWithDeviation(2000, 200) * numberOfResidents;
    }

    /**
     * Returns the initial satisfaction of residents.
     *
     * @return initial resident satisfaction level
     */
    @Override
    public int getInitialResidentSatisfaction() {
        return statistics.calculateRandomNumberWithDeviation(85, 5);
    }

    /**
     * Returns the average satisfaction decline per year.
     *
     * @return annual satisfaction decline rate
     */
    @Override
    public int getAverageSatisfactionDeclinePerYear() {
        return statistics.calculateRandomNumberWithDeviation(2, 1);
    }

}
