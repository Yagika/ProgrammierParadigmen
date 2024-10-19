package src.main.java.scenarios;

import src.main.java.scenarios.Scenario;

public class MinimalScenario extends Scenario {

    String name = "Minimal-Scenario";
    int numberOfResidents = 50;
    @Override
    public String getName() {
        return null;
    }

    @Override
    public void initiate() {

    }

    @Override
    public int getConstructionCosts() {
        return 0;
    }

    @Override
    public int getConstructionEmissions() {
        return 0;
    }


    @Override
    public int getRenovationCosts() {
        return 0;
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
        return 0;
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
