package src.main.java.unforeseenEvents;

import src.main.java.statistics.Statistics;

public class UnforeseenEvent {
    private int emissionIncrease;
    private int costIncrease;
    private int wasteIncrease;
    private int satisfactionDecrease;



    public UnforeseenEvent(int eventStrength) {
        Statistics statistics = new Statistics();

        double baseWaste = 200;
        double baseCost = 1000;
        double baseSatisfactionDecrease = 5;
        double baseEmission = 150;

        double wasteDeviation = baseWaste * (1 + eventStrength * 0.25);
        double costDeviation = baseCost * (1 + eventStrength * 0.2);
        double satisfactionDeviation = baseSatisfactionDecrease * (1 + eventStrength * 0.5);
        double emissionDeviation = baseEmission * (1 + eventStrength * 0.3);

        this.wasteIncrease = statistics.calculateRandomNumberWithDeviation((int)(baseWaste * eventStrength), wasteDeviation);
        this.costIncrease = statistics.calculateRandomNumberWithDeviation((int)(baseCost * eventStrength), costDeviation);
        this.satisfactionDecrease = statistics.calculateRandomNumberWithDeviation((int)(baseSatisfactionDecrease * eventStrength), satisfactionDeviation);
        this.emissionIncrease = statistics.calculateRandomNumberWithDeviation((int)(baseEmission * eventStrength), emissionDeviation);
    }

    public int getSatisfactionDecrease() {
        return satisfactionDecrease;
    }


    public int getEmissionIncrease() {
        return emissionIncrease;
    }

    public int getCostIncrease() {
        return costIncrease;
    }

    public int getWasteIncrease() {
        return wasteIncrease;
    }


}
