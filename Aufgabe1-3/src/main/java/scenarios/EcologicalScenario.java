package src.main.java.scenarios;

/**
 * This class models an ecological scenario.
 * It extends the abstract class Scenario, which acts as a foundation for different types of scenarios.
 * The class offers specific implementations of methods that pertain to ecological construction and renovation.
 */
public class EcologicalScenario extends Scenario {

    //Name of the scenario
    String name = "Ecological-Scenario";

    //Returns the name of the scenario.
    @Override
    public String getName() {
        return null;
    }

    // Returns the construction costs.
    @Override
    public int getConstructionCosts() {
        return 0;
    }

    // Calculates the costs for the shell structure.
    @Override
    int calculateShellConstructionCosts() {
        return 0;
    }

    // Calculates the costs for the finishing work.
    @Override
    int calculateFinishingConstructionCosts() {
        return 0;
    }

    //Returns the construction emissions.
    @Override
    public int getConstructionEmissions() {
        return 0;
    }

    // Calculates the emissions for the shell structure.
    @Override
    int calculateShellConstructionEmissions() {
        return 0;
    }

    // Calculates the emissions for the finishing work.
    @Override
    int calculateFinishingConstructionEmissions() {
        return 0;
    }

    //Returns the renovation costs
    @Override
    public int getRenovationCosts() {
        return 0;
    }

    //Returns the renovation emissions
    @Override
    public int getRenovationEmissions() {
        return 0;
    }

    // Returns the negative CO2 emissions from reuse
    @Override
    public int getNegativeCO2EmissionsFromReuse() {
        return 0;
    }

    //Returns the increase in satisfaction
    @Override
    public int getSatisfactionIncrease() {
        return 0;
    }

    //Returns the operating energy consumption
    @Override
    public int getOperatingEnergyConsumption() {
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

    //Returns the negative emissions from demolition reuse
    @Override
    public int getNegativeEmissionsFromDemolitionReuse() {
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
