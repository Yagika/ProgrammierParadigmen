package src.main.java.scenarios;

import src.main.java.scenarios.Scenario;

public class MinimalScenario extends Scenario {

    String name = "Minimal-Scenario";
    @Override
    public String getName() {
        return null;
    }

    @Override
    public int getConstructionCosts() {
        return 0;
    }

    @Override
    int calculateShellConstructionCosts() {
        return 0;
    }

    @Override
    int calculateFinishingConstructionCosts() {
        return 0;
    }

    @Override
    public int getConstructionEmissions() {
        return 0;
    }

    @Override
    int calculateShellConstructionEmissions() {
        return 0;
    }

    @Override
    int calculateFinishingConstructionEmissions() {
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
    public int getNegativeCO2EmissionsFromReuse() {
        return 0;
    }

    @Override
    public int getSatisfactionIncrease() {
        return 0;
    }

    @Override
    public int getOperatingEnergyConsumption() {
        return 0;
    }

    @Override
    public int getNumberOfResidents() {
        return 0;
    }

    @Override
    public int getLifetime() {
        return 0;
    }

    @Override
    public int getNegativeEmissionsFromDemolitionReuse() {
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
    public int getInitialResidentSatisfaction() {
        return 0;
    }

    @Override
    public int getAverageSatisfactionDeclinePerYear() {
        return 0;
    }


}
