package src.main.java.unforeseenEvents;

import src.main.java.statistics.Statistics;

/**
 * MAIN CLASS Author: Larissa.
 * <p>
 * JAVA DOC Author: Yana.
 * <p>
 * STYLE: OBJECT-ORIENTED
 * <p>
 * Represents an unforeseen event that affects various metrics such as waste, cost,
 * emissions, and satisfaction. The impact of the event is determined by its strength,
 * which influences the increase in these metrics.
 * <p>
 * GOOD: The use of statistical deviations ensures that the impact varies for each event.
 * BAD: The eventStrength value could be better validated to prevent extreme cases.
 * ERROR: No check for unreasonable or out-of-bounds `eventStrength` values.
 * SOLUTION: Validate `eventStrength` to ensure it stays within reasonable limits, e.g., ensuring it's not negative or too large.
 */
public abstract class UnforeseenEvent {
    protected Statistics statistics = new Statistics();
    protected int emissionIncrease;
    protected int costIncrease;
    protected int wasteIncrease;
    protected int satisfactionDecrease;
    protected int eventStrength;

    /**
     * Constructs a new UnforeseenEvent with a specified strength.
     * <p>
     * The constructor calculates the increases in waste, cost, emissions, and
     * satisfaction decrease based on the event's strength. The calculations are
     * performed using statistical deviations from base values.
     * <p>
     * PRECONDITION: eventStrength must be an integer between 0 and 10 (inclusive).
     * POSTCONDITION: The object will be initialized with the calculated increases in waste, cost, emissions,
     * and satisfaction decrease based on the event's strength
     *
//     * @param eventStrength an integer representing the strength of the event.
     *                      Higher values indicate more significant impacts on metrics.
     */
//    public UnforeseenEvent(int eventStrength) {
//
//
//        int baseWaste = 200;
//        int baseCost = 1000;
//        int baseSatisfactionDecrease = 5;
//        int baseEmission = 150;
//
//        double wasteDeviation = baseWaste * 0.25 * (eventStrength + 1);
//        double costDeviation = baseCost * 0.2 * (eventStrength + 1);
//        double satisfactionDeviation = baseSatisfactionDecrease * 0.3 * (eventStrength + 1);
//        double emissionDeviation = baseEmission * 0.3 * (eventStrength + 1);
//
//        this.wasteIncrease = statistics.calculateRandomNumberWithDeviation(baseWaste * (eventStrength + 1), wasteDeviation);
//        this.costIncrease = statistics.calculateRandomNumberWithDeviation(baseCost * (eventStrength + 1), costDeviation);
//        this.satisfactionDecrease = statistics.calculateRandomNumberWithDeviation(baseSatisfactionDecrease * (eventStrength + 1), satisfactionDeviation);
//        this.emissionIncrease = statistics.calculateRandomNumberWithDeviation(baseEmission * (eventStrength + 1), emissionDeviation);
//    }

    public UnforeseenEvent(int eventStrength) {
        this.eventStrength = eventStrength;
        calculateImpact();
    }

    protected abstract void calculateImpact();
    /**
     * Returns the decrease in satisfaction caused by the unforeseen event.
     * <p>
     * PRECONDITION: The UnforeseenEvent object must be properly initialized.
     * POSTCONDITION: Returns the calculated satisfaction decrease for the unforeseen event.
     *
     * @return an integer representing the amount by which satisfaction decreases.
     */
    public int getSatisfactionDecrease() {
        return satisfactionDecrease;
    }


    /**
     * Returns the increase in emissions caused by the unforeseen event.
     * <p>
     * PRECONDITION: The UnforeseenEvent object must be properly initialized.
     * POSTCONDITION: Returns the calculated increase in emissions for the unforeseen event.
     *
     * @return an integer representing the increase in emissions.
     */
    public int getEmissionIncrease() {
        return emissionIncrease;
    }

    /**
     * Returns the increase in costs caused by the unforeseen event.
     * <p>
     * PRECONDITION: The UnforeseenEvent object must be properly initialized.
     * POSTCONDITION: Returns the calculated increase in costs for the unforeseen event.
     *
     * @return an integer representing the increase in costs.
     */
    public int getCostIncrease() {
        return costIncrease;
    }

    /**
     * Returns the increase in waste caused by the unforeseen event.
     * <p>
     * PRECONDITION: The UnforeseenEvent object must be properly initialized.
     * POSTCONDITION: Returns the calculated increase in waste for the unforeseen event.
     *
     * @return an integer representing the increase in waste.
     */
    public int getWasteIncrease() {
        return wasteIncrease;
    }


    /**
     * Returns the time of the unforeseen event.
     * <p>
     * PRECONDITION: decades must be a positive integer indicating the number of decades to consider for the event.
     * POSTCONDITION: Returns an integer representing the decade in which the event occurred.
     *
     * @return an integer representing the decade of the event.
     */
    public int getTimeOfUnforeseenEvent(int decades) {
        return statistics.returnRandom(decades - 1);
    }
}
