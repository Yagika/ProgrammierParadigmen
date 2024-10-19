package src.main.java.scenarios;

import src.main.java.scenarios.Scenario;

/**
 * Represents a minimal construction scenario.
 * This class extends the abstract class Scenario and provides basic attributes
 * and methods relevant to a minimal construction context.
 */
public class MinimalScenario extends Scenario {

    // Name of the scenario
    String name = "Minimal-Scenario";

    // Number of residents associated with this scenario
    int numberOfResidents = 50;

    //Returns the name of the scenario.
    @Override
    public String getName() {
        return null;
    }

    /**
     * Initiates the scenario setup.
     * This method will contain logic to initialize scenario-specific parameters.
     */
    @Override
    public void initiate() {

    }

    //Returns the construction costs associated with this scenario.
    @Override
    public int getConstructionCosts() {
        return 0;
    }


    //Returns the construction emissions.
    @Override
    public int getConstructionEmissions() {
        return 0;
    }

    //Returns the renovation costs for this scenario.
    @Override
    public int getRenovationCosts() {
        return 0;
    }

    // Calculates the emissions for the finishing work.
    @Override
    public int getRenovationEmissions() {
        return 0;
    }

    //Returns the increase in resident satisfaction due to the scenario.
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
        return numberOfResidents;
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

    // Returns the amount of waste produced during demolition.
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
