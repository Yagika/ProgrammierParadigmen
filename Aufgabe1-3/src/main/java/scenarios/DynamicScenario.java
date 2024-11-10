package src.main.java.scenarios;

import src.main.java.architecture.ArchitecturalQuality;
import src.main.java.material.model.Material;

import java.util.Map;

/**
 * STYLE: OBJECT ORIENTED
 *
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
    private Map<Material, Double> buildPlan;

    /**
     * Constructor that sets the scenario's name and parameters, and initializes the number of residents.
     *
     * @param name       the name of the scenario
     * @param parameters the scenario parameters
     */
    public DynamicScenario(String name, Map<String, Integer> parameters, Map<Material, Double> buildPlan) {
        this.name = name;
        this.parameters = parameters;
        this.architecturalQuality = new ArchitecturalQuality();
        this.buildPlan = buildPlan;
        initiate();
    }

    /**
     * Initializes all scenario values by computing each one based on parameters.
     */
    @Override
    public void initiate() {
        numberOfResidents = parameters.getOrDefault("numberOfResidents", 50);
        constructionCosts = parameters.get("constructionCosts") * numberOfResidents;
        constructionEmissions = parameters.get("constructionEmissions") * numberOfResidents;
        renovationCosts = parameters.get("renovationCosts") * numberOfResidents;
        renovationEmissions = parameters.get("renovationEmissions") * numberOfResidents;
        renovationWaste = parameters.get("renovationWaste") * numberOfResidents;
        operatingEmissions = parameters.get("operatingEmissions") * numberOfResidents;
        operatingCosts = parameters.get("operatingCosts") * numberOfResidents;
        demolitionCosts = parameters.get("demolitionCosts") * numberOfResidents;
        demolitionWaste = parameters.get("demolitionWaste") * numberOfResidents;
        demolitionEmissions = parameters.get("demolitionEmissions") * numberOfResidents;
        initialResidentSatisfaction = parameters.get("initialResidentSatisfaction");
        averageSatisfactionDeclinePerYear = parameters.get("averageSatisfactionDeclinePerYear");
        satisfactionIncrease = parameters.get("satisfactionIncrease");
        renovationCycle = parameters.get("renovationCycle");
        renovationStdDev = parameters.get("renovationStdDev");
        lifetime = parameters.get("lifetime");
    }

    // Getters for various scenario attributes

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
     * Returns the parameters of the scenario.
     *
     * @return a Map containing the parameter names as keys and their corresponding integer values.
     */

    public Map<String, Integer> getParameters() {
        return parameters;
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

    /**
     * Returns the build plan of the building
     *
     * @return the build plan.
     */
    @Override
    public Map<Material, Double> getMaterials() {
        return buildPlan;
    }
}
