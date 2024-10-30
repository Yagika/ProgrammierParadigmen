package src.main.java.scenarios;

import src.main.java.statistics.Statistics;

/**
 * This class models an ecological scenario. (Module)
 * It extends the abstract class Scenario, which acts as a foundation for different types of scenarios.
 * The class offers specific implementations of methods that pertain to ecological construction and renovation.
 */
public class EcologicalScenario extends Scenario {

    /**
     * Name of the scenario
     */
    private String name = "Ecological-Scenario";
    /**
     * Statistics object for calculating random values with deviations
     */
    private Statistics statistics = new Statistics();
    /**
     * Number of residents in the scenario
     */
    private int numberOfResidents = 50;

    /**
     * The construction costs of the scenario in Euros.
     */
    private int constructionCosts;

    /**
     * The CO2 emissions produced during construction in kg CO2.
     */
    private int constructionEmissions;

    /**
     * The renovation costs of the scenario in Euros.
     */
    private int renovationCosts;

    /**
     * The CO2 emissions produced during renovation in kg CO2.
     */
    private int renovationEmissions;

    /**
     * The amount of waste produced during renovation in kg.
     */
    private int renovationWaste;

    /**
     * The CO2 emissions produced during ongoing operations in kg CO2 per year.
     */
    private int operatingEmissions;

    /**
     * The ongoing operating costs of the scenario in Euros per year.
     */
    private int operatingCosts;

    /**
     * The lifetime of the building in years.
     */
    private int lifetime;

    /**
     * The demolition costs of the building in Euros.
     */
    private int demolitionCosts;

    /**
     * The CO2 emissions produced during demolition in kg CO2.
     */
    private int demolitionEmissions;

    /**
     * The amount of waste produced during demolition in kg.
     */
    private int demolitionWaste;

    /**
     * The initial satisfaction level of the residents on a scale of 1 to 10.
     */
    private int initialResidentSatisfaction;

    /**
     * The average decline in resident satisfaction per year.
     */
    private int averageSatisfactionDeclinePerYear;

    /**
     * The increase in resident satisfaction due to renovation on a scale of 1 to 10.
     */
    private int satisfactionIncrease;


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
     * Initializes the scenario, setting up all information.
     *
     */
    @Override
    public void initiate() {
        numberOfResidents = computeNumberOfResidents();
        constructionCosts = computeConstructionCosts();
        constructionEmissions = computeConstructionEmissions();
        renovationCosts = computeRenovationCosts();
        renovationEmissions = computeRenovationEmissions();
        renovationWaste = computeRenovationWaste();
        operatingEmissions = computeOperatingEmissions();
        operatingCosts = computeOperatingCosts();
        lifetime = computeLifetime();
        demolitionCosts = computeDemolitionCosts();
        demolitionWaste = computeDemolitionWaste();
        demolitionEmissions = computeDemolitionEmissions();
        initialResidentSatisfaction = computeInitialResidentSatisfaction();
        averageSatisfactionDeclinePerYear = computeAverageSatisfactionDeclinePerYear();
        satisfactionIncrease = computeSatisfactionIncrease();

    }

    /**
     * Returns the construction costs.
     *
     * <p>The costs are based on the number of residents, with a random variation
     * added. A random value is generated using the {@code calculateRandomNumberWithDeviation}
     * method from the {@code statistics} class (module), centered around a base cost of
     * 125,000 with a deviation of 650.</p>
     *
     * @return total construction costs based on the number of residents
     */
    @Override
    public int computeConstructionCosts() {
        return statistics.calculateRandomNumberWithDeviation(125000, 650) * numberOfResidents;
    }


    /**
     * Returns the construction emissions.
     *
     * <p>The emissions are based on the number of residents, with a random variation
     * applied. A random value is generated using the {@code calculateRandomNumberWithDeviation}
     * method from the {@code statistics} class (module), with a base value of 120 and a deviation of 10.</p>
     *
     * @return total construction emissions based on the number of residents
     */
    @Override
    public int computeConstructionEmissions() {
        return statistics.calculateRandomNumberWithDeviation(120, 10) * numberOfResidents;
    }

    /**
     * Returns the renovation costs.
     *
     * <p>The renovation costs are calculated based on the number of residents.
     * A random variation is applied using the {@code calculateRandomNumberWithDeviation}
     * method from the {@code statistics} class (module), around a base value of 22,500 with a deviation of 2,000.</p>
     *
     * @return total renovation costs based on the number of residents
     */
    @Override
    public int computeRenovationCosts() {
        return statistics.calculateRandomNumberWithDeviation(22500, 2000) * numberOfResidents;
    }

    /**
     * Returns the renovation emissions.
     *
     * <p>The renovation emissions are calculated similarly to costs, using the {@code calculateRandomNumberWithDeviation}
     * method from the {@code statistics} class (module), with a base value of 2,000 and a deviation of 200.</p>
     *
     * @return total renovation emissions based on the number of units
     */
    @Override
    public int computeRenovationEmissions() {
        return statistics.calculateRandomNumberWithDeviation(2000, 200) * numberOfResidents;
    }

    /**
     * Returns the satisfaction increase after renovations.
     *
     * <p>This method returns a random value around a base increase of 20 with a deviation of 4
     * using the {@code calculateRandomNumberWithDeviation} method from the {@code statistics} class (module)
     * to represent the change in satisfaction following a renovation.</p>
     *
     * @return increase in satisfaction after renovations
     */
    @Override
    public int computeSatisfactionIncrease() {
        return statistics.calculateRandomNumberWithDeviation(20, 4);
    }


    /**
     * Returns the waste generated during renovation.
     *
     * <p>The waste is calculated based on the number of residents, using the {@code calculateRandomNumberWithDeviation}
     * method from the {@code statistics} class (module) with a base value of 80 and a deviation of 15.</p>
     *
     * @return total renovation waste based on the number of residents
     */
    @Override
    public int computeRenovationWaste() {
        return statistics.calculateRandomNumberWithDeviation(80, 15) * numberOfResidents;
    }

    /**
     * Returns the operating emissions.
     *
     * <p>Calculates operating emissions using the {@code calculateRandomNumberWithDeviation} method from the {@code statistics}
     * class (module) with a base value of 600 and a deviation of 50, adjusted for the number of residents.</p>
     *
     * @return total operating emissions based on the number of residents
     */
    @Override
    public int computeOperatingEmissions() {
        return statistics.calculateRandomNumberWithDeviation(600, 50) * numberOfResidents;
    }

    /**
     * Returns the operating costs.
     *
     * <p>Calculates operating costs based on the {@code calculateRandomNumberWithDeviation} method from the {@code statistics}
     * class (module) with a base value of 1,500 and a deviation of 150, multiplied by the number of residents.</p>
     *
     * @return total operating costs based on the number of residents
     */
    @Override
    public int computeOperatingCosts() {
        return statistics.calculateRandomNumberWithDeviation(1500, 150) * numberOfResidents;
    }

    /**
     * Returns the number of residents in the scenario.
     *
     * @return the number of residents
     */
    @Override
    public int computeNumberOfResidents() {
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
    public int computeLifetime() {
        return statistics.calculateRandomNumberWithDeviation(50, 5);
    }

    /**
     * Returns the demolition costs.
     *
     * <p>The demolition costs are based on the number of residents, using the {@code calculateRandomNumberWithDeviation}
     * method from the {@code statistics} class (module) with a base value of 12,000 and a deviation of 1,200.</p>
     *
     * @return total demolition costs based on the number of residents
     */
    @Override
    public int computeDemolitionCosts() {
        return statistics.calculateRandomNumberWithDeviation(12000, 1200) * numberOfResidents;
    }

    /**
     * Returns the demolition emissions.
     *
     * <p>The demolition emissions are based on the number of residents, using the {@code calculateRandomNumberWithDeviation}
     * method from the {@code statistics} class (module) with a base value of 1,200 and a deviation of 150.</p>
     *
     * @return total demolition emissions based on the number of residents
     */

    @Override
    public int computeDemolitionEmissions() {
        return statistics.calculateRandomNumberWithDeviation(1200, 150) * numberOfResidents;
    }

    /**
     * Returns the demolition waste generated.
     *
     * <p>The demolition waste is calculated based on the number of residents, using the {@code calculateRandomNumberWithDeviation}
     * method from the {@code statistics} class (module) with a base value of 2,500 and a deviation of 250.</p>
     *
     * @return total demolition waste based on the number of residents
     */
    @Override
    public int computeDemolitionWaste() {
        return statistics.calculateRandomNumberWithDeviation(2500, 250) * numberOfResidents;
    }

    /**
     * Returns the initial resident satisfaction.
     *
     * <p>Calculates the initial satisfaction level of residents, using the {@code calculateRandomNumberWithDeviation}
     * method from the {@code statistics} class (module) with a base value of 80 and a deviation of 10.</p>
     *
     * @return initial satisfaction level of the residents
     */
    @Override
    public int computeInitialResidentSatisfaction() {
        return statistics.calculateRandomNumberWithDeviation(75, 5);
    }

    /**
     * Returns the average satisfaction decline per year.
     *
     * <p>Calculates the average decline in resident satisfaction each year, based on the {@code calculateRandomNumberWithDeviation}
     * method from the {@code statistics} class (module) with a base value of 2 and a deviation of 1.</p>
     *
     * @return average annual decline in resident satisfaction
     */
    @Override
    public int computeAverageSatisfactionDeclinePerYear() {
        return statistics.calculateRandomNumberWithDeviation(2, 1);
    }

    /**
     * Returns the construction costs of the scenario.
     *
     * @return the construction costs in Euros.
     */
    @Override
    public int getConstructionCosts() {
        return constructionCosts;
    }

    /**
     * Returns the CO2 emissions produced during construction.
     *
     * @return the construction emissions in kg CO2.
     */
    @Override
    public int getConstructionEmissions() {
        return constructionEmissions;
    }

    /**
     * Returns the renovation costs of the scenario.
     *
     * @return the renovation costs in Euros.
     */
    @Override
    public int getRenovationCosts() {
        return renovationCosts;
    }

    /**
     * Returns the CO2 emissions produced during renovation.
     *
     * @return the renovation emissions in kg CO2.
     */
    @Override
    public int getRenovationEmissions() {
        return renovationEmissions;
    }

    /**
     * Returns the amount of waste produced during renovation.
     *
     * @return the renovation waste in kg.
     */
    @Override
    public int getRenovationWaste() {
        return renovationWaste;
    }

    /**
     * Returns the CO2 emissions produced during ongoing operations.
     *
     * @return the operating emissions in kg CO2 per year.
     */
    @Override
    public int getOperatingEmissions() {
        return operatingEmissions;
    }

    /**
     * Returns the ongoing operating costs of the scenario.
     *
     * @return the operating costs in Euros per year.
     */
    @Override
    public int getOperatingCosts() {
        return operatingCosts;
    }

    /**
     * Returns the number of residents in the scenario.
     *
     * @return the number of residents.
     */
    @Override
    public int getNumberOfResidents() {
        return numberOfResidents;
    }

    /**
     * Returns the lifetime of the building in years.
     *
     * @return the lifetime in years.
     */
    @Override
    public int getLifetime() {
        return lifetime;
    }

    /**
     * Returns the demolition costs of the building.
     *
     * @return the demolition costs in Euros.
     */
    @Override
    public int getDemolitionCosts() {
        return demolitionCosts;
    }

    /**
     * Returns the CO2 emissions produced during demolition.
     *
     * @return the demolition emissions in kg CO2.
     */
    @Override
    public int getDemolitionEmissions() {
        return demolitionEmissions;
    }

    /**
     * Returns the amount of waste produced during demolition.
     *
     * @return the demolition waste in kg.
     */
    @Override
    public int getDemolitionWaste() {
        return demolitionWaste;
    }

    /**
     * Returns the initial satisfaction level of the residents.
     *
     * @return the satisfaction level on a scale of 1 to 10.
     */
    @Override
    public int getInitialResidentSatisfaction() {
        return initialResidentSatisfaction;
    }

    /**
     * Returns the average decline in resident satisfaction per year.
     *
     * @return the decline in satisfaction per year.
     */
    @Override
    public int getAverageSatisfactionDeclinePerYear() {
        return averageSatisfactionDeclinePerYear;
    }

    /**
     * Returns the increase in satisfaction due to renovation.
     *
     * @return the increase in satisfaction on a scale of 1 to 10.
     */
    @Override
    public int getSatisfactionIncrease() {
        return satisfactionIncrease;
    }

 }
