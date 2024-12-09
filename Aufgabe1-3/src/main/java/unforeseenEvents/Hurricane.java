package src.main.java.unforeseenEvents;

/**
 * MAIN CLASS Author: Yana.
 * <p>
 * JAVA DOC Author: Yana.
 * <p>
 * STYLE: OBJECT-ORIENTED
 * <p>
 * The Hurricane class represents a hurricane event, extending the UnforeseenEvent class.
 * It calculates the impact of a hurricane on key metrics: waste increase, cost increase, satisfaction decrease, and emissions.
 */
public class Hurricane extends UnforeseenEvent {
    /**
     * Constructor to create a Hurricane event.
     *
     * @param eventStrength the strength of the hurricane, which affects the impact calculations.
     */
    public Hurricane(int eventStrength) {
        super(eventStrength);
    }

    /**
     * The calculateImpact method computes the hurricane's impact on waste increase, cost increase, satisfaction
     * decrease, and emissions using random deviations based on the event strength.
     */
    @Override
    protected void calculateImpact() {
        int baseWaste = 100;
        int baseCost = 2000;
        int baseSatisfactionDecrease = 15;
        int baseEmission = 100;

        double wasteDeviation = baseWaste * 0.25 * (eventStrength + 1);
        double costDeviation = baseCost * 0.2 * (eventStrength + 1);
        double satisfactionDeviation = baseSatisfactionDecrease * 0.3 * (eventStrength + 1);
        double emissionDeviation = baseEmission * 0.3 * (eventStrength + 1);

        this.wasteIncrease = statistics.calculateRandomNumberWithDeviation(baseWaste * (eventStrength + 1), wasteDeviation);
        this.costIncrease = statistics.calculateRandomNumberWithDeviation(baseCost * (eventStrength + 1), costDeviation);
        this.satisfactionDecrease = statistics.calculateRandomNumberWithDeviation(baseSatisfactionDecrease * (eventStrength + 1), satisfactionDeviation);
        this.emissionIncrease = statistics.calculateRandomNumberWithDeviation(baseEmission * (eventStrength + 1), emissionDeviation);
    }
}