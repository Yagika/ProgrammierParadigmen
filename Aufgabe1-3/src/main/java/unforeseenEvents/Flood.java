package src.main.java.unforeseenEvents;

/**
 * MAIN CLASS Author: Yana.
 * <p>
 * JAVA DOC Author: Yana.
 * <p>
 * STYLE: OBJECT-ORIENTED
 * <p>
 * The Flood class represents a flood event, extending the UnforeseenEvent class.
 * It calculates the impact of a flood on key metrics: waste increase,cost increase, satisfaction decrease, and emissions.
 */
public class Flood extends UnforeseenEvent {
    /**
     * Constructor to create a Flood event.
     *
     * @param eventStrength the strength of the flood, which affects the impact calculations.
     */
    public Flood(int eventStrength) {
        super(eventStrength);
    }

    /**
     * The calculateImpact method computes the flood's impact on waste increase, cost increase, satisfaction decrease,
     * and emissions using random deviations based on the event strength.
     */
    @Override
    protected void calculateImpact() {
        int baseWaste = 300;
        int baseCost = 5000;
        int baseSatisfactionDecrease = 20;
        int baseEmission = 400;

        double wasteDeviation = baseWaste * 0.5 * (eventStrength + 1);
        double costDeviation = baseCost * 0.4 * (eventStrength + 1);
        double satisfactionDeviation = baseSatisfactionDecrease * 0.2 * (eventStrength + 1);
        double emissionDeviation = baseEmission * 0.3 * (eventStrength + 1);


        this.wasteIncrease = statistics.calculateRandomNumberWithDeviation(baseWaste * (eventStrength + 1), wasteDeviation);
        this.costIncrease = statistics.calculateRandomNumberWithDeviation(baseCost * (eventStrength + 1), costDeviation);
        this.satisfactionDecrease = statistics.calculateRandomNumberWithDeviation(baseSatisfactionDecrease * (eventStrength + 1), satisfactionDeviation);
        this.emissionIncrease = statistics.calculateRandomNumberWithDeviation(baseEmission * (eventStrength + 1), emissionDeviation);
    }
}