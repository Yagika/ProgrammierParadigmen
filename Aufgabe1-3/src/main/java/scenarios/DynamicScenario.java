package src.main.java.scenarios;

import src.main.java.architecture.ArchitecturalQuality;
import src.main.java.material.model.Material;

import java.util.Map;
/**
 * MAIN CLASS Author: Yana.
 * <p>
 * JAVA DOC Author: Larissa.
 * <p>
 * Represents a dynamic scenario with various parameters, such as costs, emissions, and satisfaction.
 * <p>
 * STYLE: OBJECT-ORIENTED, because the class encapsulates the properties and behaviors of a dynamic scenario. Access to these properties is done through methods,
 * such as the constructor or other internal methods like initiate(), which control how values are set and calculated.
 * <p>
 * GOOD: The class encapsulates all relevant scenario data ,these fields are private and can only be accessed through public methods. The scenario encapsulates its parameters and computations.
 * BAD: The class has many fields, and it encapsulates a lot of logic related to both storing and computing scenario data. This violates the Single Responsibility Principle.
 * BAD: The constructor for DynamicScenario takes a Map<String, Integer> for parameters, but this method could be more flexible by allowing individual parameters to be passed directly.
 * ERROR: relies on correct parameter names if a false name is provided, the system could become inconsistent.
 * SOLUTION: Separating the logic for computing different aspects of the scenario (e.g., costs, satisfaction, emissions) into separate classes,
 *              Instead of using string keys like "constructionCosts" there should be constants for each parameter.
 *              Instead of tightly coupling the DynamicScenario to the parameters map, more arguments to the constructor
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
     * PRECONDITION: the name parameter is a non-null, non-empty string, the parameters map is non-null and contains all required parameter keys,
     *          the buildPlan map is either null or a valid map of material quantities.
     * POSTCONDITION: the name field is set to the provided name, the parameters field is set to the provided parameters
     *              the architecturalQuality field is initialized as a new ArchitecturalQuality object, the buildPlan field is set to the provided build plan,
     *              the initiate method to initialize scenario attributes based on parameters.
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
     *
     * PRECONDITION: the parameters map is initialized and contains valid values for all required keys.
     * POSTCONDITION: Scenario attributes such as numberOfResidents, constructionCosts, renovationCosts, emissions, waste, satisfaction metrics,
     *          and lifecycle parameters are set based on parameter values.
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
     * PRECONDITION: name is initialized.
     * POSTCONDITION: Returns the name of the scenario.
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
     * PRECONDITION: parameters is initialized.
     * POSTCONDITION: Returns a map with scenario parameters and values.
     *
     * @return a Map containing the parameter names as keys and their corresponding integer values.
     */

    public Map<String, Integer> getParameters() {
        return parameters;
    }

    /**
     * Returns the construction costs of the scenario.
     *
     * PRECONDITION: constructionCosts is initialized.
     * POSTCONDITION: Returns the construction costs in Euros.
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
     * PRECONDITION: constructionEmissions is initialized.
     * POSTCONDITION: Returns the construction emissions in kg CO2.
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
     * PRECONDITION: renovationCosts is initialized.
     * POSTCONDITION: Returns the renovation costs in Euros.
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
     * PRECONDITION: renovationEmissions is initialized.
     * POSTCONDITION: Returns the renovation emissions in kg CO2.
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
     * PRECONDITION: renovationWaste is initialized.
     * POSTCONDITION: Returns the renovation waste in kg.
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
     * PRECONDITION: operatingEmissions is initialized.
     * POSTCONDITION: Returns the operating emissions in kg CO2 per year.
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
     * PRECONDITION: operatingCosts is initialized.
     * POSTCONDITION: Returns the operating costs in Euros per year.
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
     * PRECONDITION: numberOfResidents is initialized.
     * POSTCONDITION: Returns the number of residents.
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
     * PRECONDITION: lifetime is initialized.
     * POSTCONDITION: Returns the lifetime in years.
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
     * PRECONDITION: demolitionCosts is initialized.
     * POSTCONDITION: Returns the demolition costs in Euros.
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
     * PRECONDITION: demolitionEmissions is initialized.
     * POSTCONDITION: Returns the demolition emissions in kg CO2.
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
     * PRECONDITION: demolitionWaste is initialized.
     * POSTCONDITION: Returns the demolition waste in kg.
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
     * PRECONDITION: initialResidentSatisfaction is initialized.
     * POSTCONDITION: Returns the satisfaction level on a scale of 1 to 10.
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
     * PRECONDITION: averageSatisfactionDeclinePerYear is initialized.
     * POSTCONDITION: Returns the decline in satisfaction per year.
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
     * PRECONDITION: satisfactionIncrease is initialized.
     * POSTCONDITION: Returns the increase in satisfaction on a scale of 1 to 10.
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
     * PRECONDITION: renovationCycle is initialized.
     * POSTCONDITION: Returns the renovation cycle in years.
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
     * PRECONDITION: renovationStdDev is initialized.
     * POSTCONDITION: Returns the standard deviation of the renovation cycle in years.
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
     * PRECONDITION: architecturalQuality is initialized.
     * POSTCONDITION: Returns the architectural quality score.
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
     * PRECONDITION: buildPlan is initialized.
     * POSTCONDITION: Returns the build plan as a map of materials and quantities.
     *
     * @return the build plan.
     */
    @Override
    public Map<Material, Double> getMaterials() {
        return buildPlan;
    }
}
