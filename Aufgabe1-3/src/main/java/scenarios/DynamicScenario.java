package src.main.java.scenarios;

import src.main.java.architecture.ArchitecturalQuality;

import java.util.Map;

/**
 * Represents a dynamic scenario with various parameters, such as costs, emissions, and satisfaction.
 */
public class DynamicScenario extends Scenario {
    private String name;
    private int numberOfResidents;
    private int constructionCosts;
    private int constructionEmissions;
    private int renovationCosts;
    private int renovationEmissions;
    private int renovationWaste;
    private int operatingEmissions;
    private int operatingCosts;
    private int lifetime;
    private int demolitionCosts;
    private int demolitionEmissions;
    private int demolitionWaste;
    private int initialResidentSatisfaction;
    private int averageSatisfactionDeclinePerYear;
    private int satisfactionIncrease;
    private int renovationCycle;
    private int renovationStdDev;
    private Map<String, Integer> parameters;

    private ArchitecturalQuality architecturalQuality;

    /**
     * Constructor that sets the scenario's name and parameters, and initializes the number of residents.
     *
     * @param name       the name of the scenario
     * @param parameters the scenario parameters
     */
    public DynamicScenario(String name, Map<String, Integer> parameters) {
        this.name = name;
        this.parameters = parameters;
        this.numberOfResidents = parameters.getOrDefault("numberOfResidents", 50);
        this.architecturalQuality = new ArchitecturalQuality();
        initiate();
    }

    /**
     * Initializes all scenario values by computing each one based on parameters.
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
        renovationCycle = computeRenovationCycle();
        renovationStdDev = computeRenovationStandardDeviation();
    }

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
     * Computes construction costs based on the number of residents.
     *
     * @return the construction costs
     */
    @Override
    public int computeConstructionCosts() {
        return parameters.get("constructionCosts") * numberOfResidents;
    }

    /**
     * Computes construction emissions based on the number of residents.
     *
     * @return the construction emissions
     */
    @Override
    public int computeConstructionEmissions() {
        return parameters.get("constructionEmissions") * numberOfResidents;
    }

    /**
     * Computes renovation costs based on the number of residents.
     *
     * @return the renovation costs
     */
    @Override
    public int computeRenovationCosts() {
        return parameters.get("renovationCosts") * numberOfResidents;
    }

    /**
     * Computes renovation emissions based on the number of residents.
     *
     * @return the renovation emissions
     */
    @Override
    public int computeRenovationEmissions() {
        return parameters.get("renovationEmissions") * numberOfResidents;
    }

    /**
     * Returns the increase in resident satisfaction after renovation.
     *
     * @return the satisfaction increase
     */
    @Override
    public int computeSatisfactionIncrease() {
        return parameters.get("satisfactionIncrease");
    }

    /**
     * Computes renovation waste based on the number of residents.
     *
     * @return the renovation waste
     */
    @Override
    public int computeRenovationWaste() {
        return parameters.get("renovationWaste") * numberOfResidents;
    }

    /**
     * Computes ongoing operating emissions based on the number of residents.
     *
     * @return the operating emissions
     */
    @Override
    public int computeOperatingEmissions() {
        return parameters.get("operatingEmissions") * numberOfResidents;
    }

    /**
     * Computes ongoing operating costs based on the number of residents.
     *
     * @return the operating costs
     */
    @Override
    public int computeOperatingCosts() {
        return parameters.get("operatingCosts") * numberOfResidents;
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
     * Computes the lifetime of the building.
     *
     * @return the building lifetime
     */
    @Override
    public int computeLifetime() {
        return parameters.get("lifetime");
    }

    /**
     * Computes demolition costs based on the number of residents.
     *
     * @return the demolition costs
     */
    @Override
    public int computeDemolitionCosts() {
        return parameters.get("demolitionCosts") * numberOfResidents;
    }

    /**
     * Computes CO2 emissions during demolition based on the number of residents.
     *
     * @return the demolition emissions
     */
    @Override
    public int computeDemolitionEmissions() {
        return parameters.get("demolitionEmissions") * numberOfResidents;
    }

    /**
     * Computes waste produced during demolition based on the number of residents.
     *
     * @return the demolition waste
     */
    @Override
    public int computeDemolitionWaste() {
        return parameters.get("demolitionWaste") * numberOfResidents;
    }

    /**
     * Returns the initial satisfaction level of residents.
     *
     * @return the initial satisfaction level
     */
    @Override
    public int computeInitialResidentSatisfaction() {
        return parameters.get("initialResidentSatisfaction");
    }

    /**
     * Computes the average yearly decline in resident satisfaction.
     *
     * @return the satisfaction decline per year
     */
    @Override
    public int computeAverageSatisfactionDeclinePerYear() {
        return parameters.get("averageSatisfactionDeclinePerYear");
    }

    /**
     * Returns the renovation cycle in years.
     *
     * @return the renovation cycle
     */
    @Override
    public int computeRenovationCycle() {
        return parameters.get("renovationCycle");
    }

    /**
     * Returns the standard deviation of the renovation cycle.
     *
     * @return the renovation standard deviation
     */
    @Override
    public int computeRenovationStandardDeviation() {
        return parameters.get("renovationStdDev");
    }

    // Getters for various scenario attributes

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
    /**
     * Returns the number of years between each major renovation of the building.
     *
     * @return the number of years between renovations (renovation cycle).
     */
    @Override
    public int getRenovationCycle() {
        return renovationCycle;
    }
    /**
     * Returns the variability in the timing of renovations, expressed as the standard deviation in years.
     *
     * @return the standard deviation of the renovation cycle in years.
     */
    @Override
    public int getRenovationStandardDeviation() {
        return renovationStdDev;
    }

    /**
     * Returns the architectural quality of the building
     *
     * @return the architectural quality.
     */
    @Override
    public int getArchitecturalQuality(){
        this.architecturalQuality.calculateArchitecturalQuality();
        return this.architecturalQuality.getArchitecturalQuality();
    }
}
