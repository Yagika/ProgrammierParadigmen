package src.main.java.simulation;

/**
 * MAIN CLASS Author: Moritz.
 * <p>
 * JAVA DOC Author: Larissa.
 * <p>
 * This class represents the results of a scenario in the simulation.
 * It stores various metrics such as costs, emissions, waste, and satisfaction
 * over multiple decades, as well as information about catastrophic events.
 * <p>
 * STYLE: OBJECT-ORIENTED, because it encapsulates various attributes related to the results of a scenario in object and methods.
 * <p>
 * GOOD: The class can be reused in different parts of the application to store and retrieve scenario data, provides a high-level abstraction for scenario results, without exposing the internal details of how the data is stored or calculated.
 * BAD: The class does not seem to take advantage of inheritance or polymorphism. The use of inheritance could help extend or specialize the behavior of ScenarioResults.
 */
public class ScenarioResults {
    // Private fields to ensure encapsulation
    private int costPerResidentPerYear;
    private int[] costPerResidentPerYearPerDecade;
    private int emissionsPerResidentPerYear;
    private int wastePerResidentPerYear;
    private int[] decadeSatisfaction;
    private int catastropheTimeStamp;
    private int lifetime;
    private int sustainabilityScore;
    private int[] renovationTimeStamps;
    private boolean fatalCatastrophe;
    private int architecturalQuality;

    private int reusedEmission;

    private int reusedCosts;


    /**
     * Constructor for the ScenarioResults class.
     * PRECONDITION: All array parameters must not be null, and arrays must have valid lengths as per data requirements.
     * POSTCONDITION: All parameters are set to their respective fields.
     *
     * @param costPerResidentPerYear          Annual cost per resident.
     * @param costPerResidentPerYearPerDecade Cost per resident per decade.
     * @param emissionsPerResidentPerYear     Annual emissions per resident.
     * @param wastePerResidentPerYear         Annual waste per resident.
     * @param decadeSatisfaction              Satisfaction levels over multiple decades.
     * @param catastropheTimeStamp            Timestamp of a catastrophe in the simulation.
     * @param lifetime                        The scenario's lifetime in years.
     * @param sustainabilityScore             The sustainability score of the scenario.
     * @param renovationTimeStamps            Timestamps for renovations.
     * @param fatalCatastrophe                Whether a fatal catastrophe occurred.
     * @param architecturalQuality            The architectural Quality of the scenerio.
     * @param reusedCosts                     Saved costs because of revitalization.
     * @param reusedEmission                  Saved emission because of revitalization.
     */
    public ScenarioResults(int costPerResidentPerYear, int[] costPerResidentPerYearPerDecade, int emissionsPerResidentPerYear, int wastePerResidentPerYear, int[] decadeSatisfaction, int catastropheTimeStamp, int lifetime, int sustainabilityScore, int[] renovationTimeStamps, boolean fatalCatastrophe, int architecturalQuality, int reusedEmission, int reusedCosts) {
        this.costPerResidentPerYear = costPerResidentPerYear;
        this.costPerResidentPerYearPerDecade = costPerResidentPerYearPerDecade;
        this.emissionsPerResidentPerYear = emissionsPerResidentPerYear;
        this.wastePerResidentPerYear = wastePerResidentPerYear;
        this.decadeSatisfaction = decadeSatisfaction;
        this.catastropheTimeStamp = catastropheTimeStamp;
        this.lifetime = lifetime;
        this.sustainabilityScore = sustainabilityScore;
        this.renovationTimeStamps = renovationTimeStamps;
        this.fatalCatastrophe = fatalCatastrophe;
        this.architecturalQuality = architecturalQuality;
        this.reusedEmission = reusedEmission;
        this.reusedCosts = reusedCosts;
    }


    /**
     * Returns whether a fatal catastrophe has occurred.
     *
     * PRECONDITION: fatalCatastrophe field is initialized.
     * POSTCONDITION: Returns true if fatalCatastrophe is true, false otherwise.
     *
     * @return true if a fatal catastrophe occurred, otherwise false.
     */
    public boolean isFatalCatastrophe() {
        return fatalCatastrophe;
    }

    /**
     * Returns the sustainability score of the scenario.
     *
     * PRECONDITION: sustainabilityScore is within a valid range (0-100).
     * POSTCONDITION: Returns an integer representing the sustainability score.
     *
     * @return The sustainability score.
     */
    public int getSustainabilityScore() {
        return sustainabilityScore;
    }

    /**
     * Returns the renovation timestamps.
     *
     * PRECONDITION: renovationTimeStamps array is initialized and contains valid timestamps or is empty if no renovations occurred.
     * POSTCONDITION: Returns an array representing the timestamps for renovations in the scenario.
     *
     * @return An array with the renovation timestamps.
     */
    public int[] getRenovationTimeStamps() {
        return renovationTimeStamps;
    }

    /**
     * Returns the annual cost per resident.
     *
     * PRECONDITION: costPerResidentPerYear is initialized and represents a non-negative value.
     * POSTCONDITION: Returns an integer representing the annual cost per resident.
     *
     * @return The annual cost per resident.
     */
    public int getCostPerResidentPerYear() {
        return costPerResidentPerYear;
    }

    /**
     * Returns the cost per resident per decade.
     *
     * PRECONDITION: costPerResidentPerYearPerDecade array is initialized and contains valid cost values per decade.
     * POSTCONDITION: Returns an array representing the costs per resident for each decade.
     *
     * @return An array with the costs per decade.
     */
    public int[] getCostPerResidentPerYearPerDecade() {
        return costPerResidentPerYearPerDecade;
    }

    /**
     * Returns the annual emissions per resident.
     *
     * PRECONDITION: emissionsPerResidentPerYear is initialized and represents a non-negative value.
     * POSTCONDITION: Returns an integer representing the annual emissions per resident.
     *
     * @return The annual emissions per resident.
     */
    public int getEmissionsPerResidentPerYear() {
        return emissionsPerResidentPerYear;
    }

    /**
     * Returns the annual waste per resident.
     *
     * PRECONDITION: wastePerResidentPerYear is initialized and represents a non-negative value.
     * POSTCONDITION: Returns an integer representing the annual waste per resident.
     *
     * @return The annual waste per resident.
     */
    public int getWastePerResidentPerYear() {
        return wastePerResidentPerYear;
    }

    /**
     * Returns the satisfaction levels over multiple decades.
     *
     * PRECONDITION: decadeSatisfaction array is initialized and contains valid satisfaction scores (between 0-100) per decade.
     * POSTCONDITION: Returns an array representing the satisfaction levels for each decade in the scenario.
     *
     * @return An array with the satisfaction values per decade.
     */
    public int[] getDecadeSatisfaction() {
        return decadeSatisfaction;
    }

    /**
     * Returns the catastrophe timestamp.
     * PRECONDITION: catastropheTimeStamp is initialized and represents a valid timestamp or null if no catastrophe occurred.
     * POSTCONDITION: Returns an integer representing the timestamp of a catastrophe in the simulation.
     *
     * @return The catastrophe timestamp in the simulation.
     */
    public int getCatastropheTimeStamp() {
        return catastropheTimeStamp;
    }

    /**
     * Returns the lifetime of the scenario.
     * PRECONDITION: lifetime is initialized and represents a positive integer value.
     * POSTCONDITION: Returns an integer representing the lifetime of the scenario in years.
     *
     * @return The lifetime in years.
     */
    public int getLifetime() {
        return lifetime;
    }


    /**
     * Returns the architectural quality of the scenario.
     *
     * PRECONDITION: architecturalQuality is initialized and represents a non-negative integer value between 0 - 100.
     * POSTCONDITION: Returns an integer representing the architectural quality rating of the scenario.
     *
     * @return The architectural quality rating.
     */
    public int getArchitecturalQuality() {
        return architecturalQuality;
    }
}