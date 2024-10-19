package src.main.java.scenarios;

import src.main.java.scenarios.Scenario;
import src.main.java.statistics.Statistics;

public class MinimalScenario extends Scenario {

    Statistics statistics = new Statistics();
    String name = "Minimal-Scenario";
    int numberOfResidents = 50;
    @Override
    public String getName() {
        return name;
    }

    @Override
    public void initiate() {


    }

    @Override
    public int getConstructionCosts() {
        return statistics.calculateRandomNumberWithDeviation(100000, 650) * numberOfResidents;// ö: 125000 h: 150000
    }

    @Override
    public int getConstructionEmissions() {
        return statistics.calculateRandomNumberWithDeviation(200, 15) * numberOfResidents; // ö: 120/10 h: 100/5
    }


    @Override
    public int getRenovationCosts() {
        return statistics.calculateRandomNumberWithDeviation(17500 , 1500) * numberOfResidents;//ö: 22500/2000 h:30000/3000
    }

    @Override
    public int getRenovationEmissions() {
        return 0;
    }


    @Override
    public int getSatisfactionIncrease() {
        return 0;
    }

    @Override
    public int getRenovationWaste() {
        return 0;
    }

    @Override
    public int getOperatingEmissions() {
        return 0;
    }

    @Override
    public int getOperatingCosts() {
        return 0;
    }

    @Override
    public int getNumberOfResidents() {
        return numberOfResidents;
    }

    @Override
    public int getLifetime() {
        return 50;
    }


    @Override
    public int getDemolitionCosts() {
        return 0;
    }

    @Override
    public int getDemolitionEmissions() {
        return 0;
    }

    @Override
    public int getDemolitionWaste() {
        return 0;
    }

    @Override
    public int getInitialResidentSatisfaction() {
        return 0;
    }

    @Override
    public int getAverageSatisfactionDeclinePerYear() {
        return 0;
    }


}
