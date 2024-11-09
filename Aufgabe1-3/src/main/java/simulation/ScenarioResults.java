package src.main.java.simulation;

/**
 * This class represents the results of a scenario in the simulation.
 * It stores various metrics such as costs, emissions, waste, and satisfaction
 * over multiple decades, as well as information about catastrophic events.
 * STYLE: OBJECT-ORIENTED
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
     * @return true if a fatal catastrophe occurred, otherwise false.
     */
    public boolean isFatalCatastrophe() {
        return fatalCatastrophe;
    }

    /**
     * Returns the sustainability score of the scenario.
     *
     * @return The sustainability score.
     */
    public int getSustainabilityScore() {
        return sustainabilityScore;
    }

    /**
     * Returns the renovation timestamps.
     *
     * @return An array with the renovation timestamps.
     */
    public int[] getRenovationTimeStamps() {
        return renovationTimeStamps;
    }

    /**
     * Returns the annual cost per resident.
     *
     * @return The annual cost per resident.
     */
    public int getCostPerResidentPerYear() {
        return costPerResidentPerYear;
    }

    /**
     * Returns the cost per resident per decade.
     *
     * @return An array with the costs per decade.
     */
    public int[] getCostPerResidentPerYearPerDecade() {
        return costPerResidentPerYearPerDecade;
    }

    /**
     * Returns the annual emissions per resident.
     *
     * @return The annual emissions per resident.
     */
    public int getEmissionsPerResidentPerYear() {
        return emissionsPerResidentPerYear;
    }

    /**
     * Returns the annual waste per resident.
     *
     * @return The annual waste per resident.
     */
    public int getWastePerResidentPerYear() {
        return wastePerResidentPerYear;
    }

    /**
     * Returns the satisfaction levels over multiple decades.
     *
     * @return An array with the satisfaction values per decade.
     */
    public int[] getDecadeSatisfaction() {
        return decadeSatisfaction;
    }

    /**
     * Returns the catastrophe timestamp.
     *
     * @return The catastrophe timestamp in the simulation.
     */
    public int getCatastropheTimeStamp() {
        return catastropheTimeStamp;
    }

    /**
     * Returns the lifetime of the scenario.
     *
     * @return The lifetime in years.
     */
    public int getLifetime() {
        return lifetime;
    }


    /**
     * Returns the architectural Quality of the scenario.
     *
     * @return The architectural Quality in years.
     */
    public int getArchitecturalQuality() {
        return architecturalQuality;
    }
}