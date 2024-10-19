package src.main.java.scenarios;

public class EcologicalScenario extends Scenario {

    //Name of the scenario
    String name = "Ecological-Scenario";

    //Returns the name of the scenario.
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


    //Returns the construction emissions.
    @Override
    public int getConstructionEmissions() {
        return 0;
    }

    @Override
    public int getRenovationCosts() {
        return 0;
    }

    // Calculates the emissions for the finishing work.
    @Override
    public int getRenovationEmissions() {
        return 0;
    }

    @Override
    public int getSatisfactionIncrease() {
        return 0;
    }

    //Returns the renovation emissions
    @Override
    public int getRenovationWaste() {
        return 0;
    }

    //Returns the increase in satisfaction
    @Override
    public int getOperatingEmissions() {
        return 0;
    }

    //Returns the operating energy consumption
    @Override
    public int getOperatingCosts() {
        return 0;
    }

    //Returns the number of residents
    @Override
    public int getNumberOfResidents() {
        return 0;
    }

    //Returns the lifetime of the building
    @Override
    public int getLifetime() {
        return 0;
    }


    //Returns the demolition costs
    @Override
    public int getDemolitionCosts() {
        return 0;
    }

    //Returns the demolition emissions
    @Override
    public int getDemolitionEmissions() {
        return 0;
    }

    @Override
    public int getDemolitionWaste() {
        return 0;
    }

    //Returns the initial resident satisfaction
    @Override
    public int getInitialResidentSatisfaction() {
        return 0;
    }

    //Returns the average satisfaction decline per year
    @Override
    public int getAverageSatisfactionDeclinePerYear() {
        return 0;
    }


}
