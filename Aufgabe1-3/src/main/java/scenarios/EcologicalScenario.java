package src.main.java.scenarios;

import src.main.java.statistics.Statistics;

/**
 * This class models an ecological scenario.
 * It extends the abstract class Scenario, which acts as a foundation for different types of scenarios.
 * The class offers specific implementations of methods that pertain to ecological construction and renovation.
 */
public class EcologicalScenario extends Scenario {

    /**
     * Name of the scenario
     */
    String name = "Ecological-Scenario";
    /**
     * Statistics object for calculating random values with deviations
     */
    Statistics statistics = new Statistics();
    /**
     * Number of residents in the scenario
     */
    int numberOfResidents = 50;

    /**
     * Returns the scenario name.
     *
     * @return the name of the scenario
     */
    @Override
    public String getName() {
        return name;
    }

    /**
     * Initializes the scenario by setting the number of residents.
     */
    @Override
    public void initiate() {
        numberOfResidents = statistics.calculateRandomNumberWithDeviation(50, 10);
    }

    /**
     * Returns the construction costs.
     *
     * @return total construction costs based on the number of residents
     */
    @Override
    public int getConstructionCosts() {
        return statistics.calculateRandomNumberWithDeviation(125000, 650) * numberOfResidents;
    }


    /**
     * Returns the construction emissions.
     *
     * @return total construction emissions based on the number of residents
     */
    @Override
    public int getConstructionEmissions() {
        return statistics.calculateRandomNumberWithDeviation(120, 100) * numberOfResidents;
    }

    /**
     * Returns the renovation costs.
     *
     * @return total renovation costs based on the number of residents
     */
    @Override
    public int getRenovationCosts() {
        return statistics.calculateRandomNumberWithDeviation(22500, 2000) * numberOfResidents;
    }

    /**
     * Returns the renovation emissions.
     *
     * @return total renovation emissions based on the number of residents
     */
    @Override
    public int getRenovationEmissions() {
        return statistics.calculateRandomNumberWithDeviation(2000, 200) * numberOfResidents;
    }

    /**
     * Returns the satisfaction increase after renovations.
     *
     * @return increase in resident satisfaction after renovations
     */
    @Override
    public int getSatisfactionIncrease() {
        return statistics.calculateRandomNumberWithDeviation(20, 4);
    }

    /**
     * Returns the waste generated during renovation.
     *
     * @return total renovation waste based on the number of residents
     */
    @Override
    public int getRenovationWaste() {
        return statistics.calculateRandomNumberWithDeviation(80, 15) * numberOfResidents;
    }

    /**
     * Returns the operating emissions.
     *
     * @return total operating emissions based on the number of residents
     */
    @Override
    public int getOperatingEmissions() {
        return statistics.calculateRandomNumberWithDeviation(600, 50) * numberOfResidents;
    }

    /**
     * Returns the operating costs.
     *
     * @return total operating costs based on the number of residents
     */
    @Override
    public int getOperatingCosts() {
        return statistics.calculateRandomNumberWithDeviation(1500, 150) * numberOfResidents;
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
     * Returns the building's lifetime.
     *
     * @return the expected lifetime of the building in years
     */
    @Override
    public int getLifetime() {
        return statistics.calculateRandomNumberWithDeviation(50, 5);
    }

    /**
     * Returns the demolition costs.
     *
     * @return total demolition costs based on the number of residents
     */
    @Override
    public int getDemolitionCosts() {
        return statistics.calculateRandomNumberWithDeviation(12000, 1200) * numberOfResidents;
    }

    /**
     * Returns the demolition emissions.
     *
     * @return total demolition emissions based on the number of residents
     */
    @Override
    public int getDemolitionEmissions() {
        return statistics.calculateRandomNumberWithDeviation(1200, 150) * numberOfResidents;
    }

    /**
     * Returns the waste generated during demolition.
     *
     * @return total demolition waste based on the number of residents
     */
    @Override
    public int getDemolitionWaste() {
        return statistics.calculateRandomNumberWithDeviation(2500, 250) * numberOfResidents;
    }

    /**
     * Returns the initial resident satisfaction.
     *
     * @return initial satisfaction level of the residents
     */
    @Override
    public int getInitialResidentSatisfaction() {
        return statistics.calculateRandomNumberWithDeviation(75, 5);
    }

    /**
     * Returns the average satisfaction decline per year.
     *
     * @return average annual decline in resident satisfaction
     */
    @Override
    public int getAverageSatisfactionDeclinePerYear() {
        return statistics.calculateRandomNumberWithDeviation(2, 1);
    }

}
