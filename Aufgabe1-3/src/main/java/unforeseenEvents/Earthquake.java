package src.main.java.unforeseenEvents;

/**
 * MAIN CLASS Author: Yana.
 * <p>
 * JAVA DOC Author: Yana.
 * <p>
 * STYLE: OBJECT-ORIENTED
 * <p>
 * The Earthquake class represents an earthquake event, extending the UnforeseenEvent class.It calculates the impact
 * of an earthquake on key metrics: waste increase, cost increase, satisfaction decrease, and emissions.
 */
public class Earthquake extends UnforeseenEvent {
    /**
     * Constructor to create an Earthquake event.
     *
     * @param eventStrength the strength of the earthquake, which affects calculations.
     */
    public Earthquake(int eventStrength) {
        super(eventStrength);
    }

    /**
     * The calculateImpact method computes the earthquake's impact on waste increase, cost, satisfaction decrease,
     * and emissions using random deviations based on the event strength.
     */
    @Override
    protected void calculateImpact() {
        int baseWaste = 500;
        int baseCost = 10000;
        int baseSatisfactionDecrease = 30;
        int baseEmission = 600;

        double wasteDeviation = baseWaste * 0.4 * (eventStrength + 1);
        double costDeviation = baseCost * 0.3 * (eventStrength + 1);
        double satisfactionDeviation = baseSatisfactionDecrease * 0.3 * (eventStrength + 1);
        double emissionDeviation = baseEmission * 0.2 * (eventStrength + 1);


        this.wasteIncrease = statistics.calculateRandomNumberWithDeviation(baseWaste * (eventStrength + 1), wasteDeviation);
        this.costIncrease = statistics.calculateRandomNumberWithDeviation(baseCost * (eventStrength + 1), costDeviation);
        this.satisfactionDecrease = statistics.calculateRandomNumberWithDeviation(baseSatisfactionDecrease * (eventStrength + 1), satisfactionDeviation);
        this.emissionIncrease = statistics.calculateRandomNumberWithDeviation(baseEmission * (eventStrength + 1), emissionDeviation);
    }
}
