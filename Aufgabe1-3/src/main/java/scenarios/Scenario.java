package src.main.java.scenarios;

import src.main.java.material.model.Material;

import java.util.Map;
/**
 * MAIN CLASS Author: Yana.
 * <p>
 * JAVA DOC Author: Larissa.
 * <p>
 * Abstract class representing a construction scenario.(Module)
 * This class defines the essential methods that any specific scenario must implement,
 * covering aspects such as construction, renovation, operating costs, demolition, and resident satisfaction.
 * <p>
 * STYLE: OBJECT-ORIENTED, because of the Encapsulation, Polymorphism, Inheritance (the class itself is abstract and doesn't hold data, it defines the methods that any concrete subclass must implement.
 *      This ensures that the subclasses can manage their own internal state and calculations.)
 * <p>
 * BAD: Excessive Number of Methods. As an abstract class, Scenario forces subclasses to implement all methods, even though some methods might have default or common behavior that could be shared across multiple subclasses.
 * GOOD: Abstract methods provide a clear and consistent interface that must be implemented by the subclasses. This ensures uniformity across different types of scenarios. The use of inheritance allows concrete scenario classes to inherit the fundamental functionality from Scenario
 * SOLUTION: this class should be removed instead there should be a class Scenario with multiple subtypes which inherit methods like computeConstructionEmissions,
 *          but implements constructor and methods like computeMaterialListForHighQuality() themselves.

 */
public abstract class Scenario {

    /**
     * Initializes the scenario setup
     */
    public abstract void initiate();

    //Getter for computed information

    /**
     * Returns the name of the scenario
     */
    public abstract String getName();

    /**
     * Returns the parameters of the scenario.
     */
    public abstract Map<String, Integer> getParameters();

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

    /**
     * Returns the materials used in the scenario
     */
    public abstract Map<Material, Double> getMaterials();
}
