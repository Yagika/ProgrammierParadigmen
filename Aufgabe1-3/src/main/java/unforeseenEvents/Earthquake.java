package src.main.java.unforeseenEvents;

public class Earthquake extends UnforeseenEvent {
    public Earthquake(int eventStrength) {
        super(eventStrength);
    }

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
