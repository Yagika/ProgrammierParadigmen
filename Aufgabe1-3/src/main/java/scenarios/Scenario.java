package src.main.java.scenarios;

/**
 * Abstract class representing a construction scenario.(Module)
 * This class defines the essential methods that any specific scenario must implement,
 * covering aspects such as construction, renovation, operating costs, demolition, and resident satisfaction.
 */
public abstract class Scenario {

    /**
     * Returns the name of the scenario
     */
    public abstract String getName();

    /**
     * Initializes the scenario setup
     */
    public abstract void initiate();

    //Construction Costs and Emissions

    /**
     * Returns computed total construction costs associated with the scenario
     */
    public abstract int computeConstructionCosts();

    /**
     * Returns computed total emissions produced during construction
     */
    public abstract int computeConstructionEmissions();

    //Renovations

    /**
     * Returns computed renovation costs for this scenario
     */
    public abstract int computeRenovationCosts();

    /**
     * Returns computed emissions produced during renovations
     */
    public abstract int computeRenovationEmissions();

    /**
     * Returns computed amount of waste produced during renovations
     */
    public abstract int computeRenovationWaste();

    /**
     * Calculates the number of years between each major renovation.
     */
    public abstract int computeRenovationCycle();

    /**
     * Calculates the standard deviation for the renovation cycle timing.
     */
    public abstract int computeRenovationStandardDeviation();

    //Operating Costs

    /**
     * Returns computed emissions produced during the operation of the scenario
     */
    public abstract int computeOperatingEmissions();

    /*Returns computed operating energy consumption costs*/
    public abstract int computeOperatingCosts();

    //Other Metrics

    /**
     * Returns computed number of residents in the scenario
     */
    public abstract int computeNumberOfResidents();

    /**
     * Returns computed expected lifetime of the scenario
     */
    public abstract int computeLifetime();

    //Demolition

    /**
     * Returns computed costs associated with demolition
     */
    public abstract int computeDemolitionCosts();

    /**
     * Returns computed emissions produced during demolition
     */
    public abstract int computeDemolitionEmissions();

    /**
     * Returns computed amount of waste produced during demolition
     */
    public abstract int computeDemolitionWaste();

    //Satisfaction

    /**
     * Returns computed initial resident satisfaction level
     */
    public abstract int computeInitialResidentSatisfaction();

    /**
     * Returns computed average decline in satisfaction per year
     */
    public abstract int computeAverageSatisfactionDeclinePerYear();

    /**
     * Returns computed increase in resident satisfaction due to renovations
     */
    public abstract int computeSatisfactionIncrease();


    //Getter for computed information

    /**
     * Returns computed total construction costs associated with the scenario
     */
    public abstract int getConstructionCosts();

    /**
     * Returns the total emissions produced during construction
     */
    public abstract int getConstructionEmissions();

    //Renovations

    /**
     * Returns the renovation costs for this scenario
     */
    public abstract int getRenovationCosts();

    /**
     * Returns the emissions produced during renovations
     */
    public abstract int getRenovationEmissions();

    /**
     * Returns the amount of waste produced during renovations
     */
    public abstract int getRenovationWaste();

    /**
     * Returns the number of years between each major renovation.
     */
    public abstract int getRenovationCycle();

    /**
     * Returns the standard deviation for the renovation cycle timing.
     */
    public abstract int getRenovationStandardDeviation();

    //Operating Costs

    /**
     * Returns the emissions produced during the operation of the scenario
     */
    public abstract int getOperatingEmissions();

    /**
     * Returns the operating energy consumption costs
     */
    public abstract int getOperatingCosts();

    //Other Metrics

    /**
     * Returns the number of residents in the scenario
     */
    public abstract int getNumberOfResidents();

    /**
     * Returns the expected lifetime of the scenario
     */
    public abstract int getLifetime();

    //Demolition

    /**
     * Returns the costs associated with demolition
     */
    public abstract int getDemolitionCosts();

    /**
     * Returns the emissions produced during demolition
     */
    public abstract int getDemolitionEmissions();

    /**
     * Returns the amount of waste produced during demolition
     */
    public abstract int getDemolitionWaste();

    //Satisfaction

    /**
     * Returns the initial resident satisfaction level
     */
    public abstract int getInitialResidentSatisfaction();

    /**
     * Returns the average decline in satisfaction per year
     */
    public abstract int getAverageSatisfactionDeclinePerYear();

    /**
     * Returns the increase in resident satisfaction due to renovations
     */
    public abstract int getSatisfactionIncrease();

    /**
     * Returns the architectural quality of the building
     */
    public abstract int getArchitecturalQuality();
}