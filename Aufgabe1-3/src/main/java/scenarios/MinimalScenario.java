package src.main.java.scenarios;

import src.main.java.scenarios.Scenario;
import src.main.java.statistics.Statistics;

/**
 * Represents a minimal construction scenario. (Module)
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
     * Initializes the scenario, setting up the number of residents.
     *
     * <p>This method assigns the number of residents using a random value generated using
     * the {@code calculateRandomNumberWithDeviation}
     * method from the {@code statistics} class (module), with a base of 50
     * and a deviation of 10 to simulate varying population sizes in the scenario.</p>
     */
    @Override
    public void initiate() {
        numberOfResidents = statistics.calculateRandomNumberWithDeviation(50, 10);
    }

    /**
     * Returns the construction costs.
     *
     * <p>The costs are based on the number of residents, with a random variation
     * added. A random value is generated using the {@code calculateRandomNumberWithDeviation}
     * method from the {@code statistics} class (module), centered around a base cost of
     * 100,000 with a deviation of 650.</p>
     *
     * @return total construction costs based on the number of residents
     */

    @Override
    public int getConstructionCosts() {
        return statistics.calculateRandomNumberWithDeviation(100000, 650) * numberOfResidents;
    }

    /**
     * Returns the construction emissions.
     *
     * <p>The emissions are based on the number of residents, with a random variation
     * applied. A random value is generated using the {@code calculateRandomNumberWithDeviation}
     * method from the {@code statistics} class (module), with a base value of 200 and a deviation of 15.</p>
     *
     * @return total construction emissions based on the number of residents
     */
    @Override
    public int getConstructionEmissions() {
        return statistics.calculateRandomNumberWithDeviation(200, 15) * numberOfResidents;
    }

    /**
     * Returns the renovation costs.
     *
     * <p>The renovation costs are calculated based on the number of residents.
     * A random variation is applied using the {@code calculateRandomNumberWithDeviation}
     * method from the {@code statistics} class (module), around a base value of 17,500 with a deviation of 1,500.</p>
     *
     * @return total renovation costs based on the number of residents
     */
    @Override
    public int getRenovationCosts() {
        return statistics.calculateRandomNumberWithDeviation(17500, 1500) * numberOfResidents;
    }

    /**
     * Returns the renovation emissions.
     *
     * <p>The renovation emissions are calculated similarly to costs, using the {@code calculateRandomNumberWithDeviation}
     * method from the {@code statistics} class (module), with a base value of 3,000 and a deviation of 250.</p>
     *
     * @return total renovation emissions based on the number of units
     */
    @Override
    public int getRenovationEmissions() {
        return statistics.calculateRandomNumberWithDeviation(3000, 250) * numberOfResidents;
    }

    /**
     * Returns the satisfaction increase after renovations.
     *
     * <p>This method returns a random value around a base increase of 15 with a deviation of 3
     * using the {@code calculateRandomNumberWithDeviation} method from the {@code statistics} class (module)
     * to represent the change in satisfaction following a renovation.</p>
     *
     * @return increase in satisfaction after renovations
     */
    @Override
    public int getSatisfactionIncrease() {
        return statistics.calculateRandomNumberWithDeviation(15, 3);
    }

    /**
     * Returns the waste generated during renovation.
     *
     * <p>The waste is calculated based on the number of residents, using the {@code calculateRandomNumberWithDeviation}
     * method from the {@code statistics} class (module) with a base value of 150 and a deviation of 20.</p>
     *
     * @return total renovation waste based on the number of residents
     */
    @Override
    public int getRenovationWaste() {
        return statistics.calculateRandomNumberWithDeviation(150, 20) * numberOfResidents;
    }

    /**
     * Returns the operating emissions.
     *
     * <p>Calculates operating emissions using the {@code calculateRandomNumberWithDeviation} method from the {@code statistics}
     * class (module) with a base value of 1,200 and a deviation of 100, adjusted for the number of residents.</p>
     *
     * @return total operating emissions based on the number of residents
     */
    @Override
    public int getOperatingEmissions() {
        return statistics.calculateRandomNumberWithDeviation(1200, 100) * numberOfResidents;
    }

    /**
     * Returns the operating costs.
     *
     * <p>Calculates operating costs based on the {@code calculateRandomNumberWithDeviation} method from the {@code statistics}
     * class (module) with a base value of 2,500 and a deviation of 200, multiplied by the number of residents.</p>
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
     * Returns the building's lifetime.
     *
     * <p>The building's lifetime is calculated using a random variation around a base of
     * 50 years with a deviation of 5 years, using the {@code calculateRandomNumberWithDeviation}
     * method from the {@code statistics} class (module).</p>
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
     * <p>The demolition costs are based on the number of residents, using the {@code calculateRandomNumberWithDeviation}
     * method from the {@code statistics} class (module) with a base value of 10,000 and a deviation of 1,000.</p>
     *
     * @return total demolition costs based on the number of residents
     */
    @Override
    public int getDemolitionCosts() {
        return statistics.calculateRandomNumberWithDeviation(10000, 1000) * numberOfResidents;
    }

    /**
     * Returns the demolition emissions.
     *
     * <p>The demolition emissions are based on the number of residents, using the {@code calculateRandomNumberWithDeviation}
     * method from the {@code statistics} class (module) with a base value of 2,000 and a deviation of 200.</p>
     *
     * @return total demolition emissions based on the number of residents
     */
    @Override
    public int getDemolitionEmissions() {
        return statistics.calculateRandomNumberWithDeviation(2000, 200) * numberOfResidents;
    }

    /**
     * Returns the demolition waste generated.
     *
     * <p>The demolition waste is calculated based on the number of residents, using the {@code calculateRandomNumberWithDeviation}
     * method from the {@code statistics} class (module) with a base value of 4,00 and a deviation of 300.</p>
     *
     * @return total demolition waste based on the number of residents
     */
    @Override
    public int getDemolitionWaste() {
        return statistics.calculateRandomNumberWithDeviation(4000, 300) * numberOfResidents;
    }

    /**
     * Returns the initial resident satisfaction.
     *
     * <p>Calculates the initial satisfaction level of residents, using the {@code calculateRandomNumberWithDeviation}
     * method from the {@code statistics} class (module) with a base value of 65 and a deviation of 5.</p>
     *
     * @return initial satisfaction level of the residents
     */
    @Override
    public int getInitialResidentSatisfaction() {
        return statistics.calculateRandomNumberWithDeviation(65, 5);
    }

    /**
     * Returns the average satisfaction decline per year.
     *
     * <p>Calculates the average decline in resident satisfaction each year, based on the {@code calculateRandomNumberWithDeviation}
     * method from the {@code statistics} class (module) with a base value of 3 and a deviation of 1.</p>
     *
     * @return average annual decline in resident satisfaction
     */
    @Override
    public int getAverageSatisfactionDeclinePerYear() {
        return statistics.calculateRandomNumberWithDeviation(3, 1);
    }


}
