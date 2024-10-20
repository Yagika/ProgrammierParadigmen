package src.main.java.scenarios;

import src.main.java.statistics.Statistics;

/**
 * This class models an ecological scenario.
 * It extends the abstract class Scenario, which acts as a foundation for different types of scenarios.
 * The class offers specific implementations of methods that pertain to ecological construction and renovation.
 */
public class EcologicalScenario extends Scenario {

    //Name of the scenario
    String name = "Ecological-Scenario";
    Statistics statistics = new Statistics();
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
        numberOfResidents = statistics.calculateRandomNumberWithDeviation(50, 10);
    }

    //Returns the construction costs associated with this scenario.
    @Override
    public int getConstructionCosts() {
        return statistics.calculateRandomNumberWithDeviation(125000, 650) * numberOfResidents;
    }


    //Returns the construction emissions.
    @Override
    public int getConstructionEmissions() {
        return statistics.calculateRandomNumberWithDeviation(120, 100) * numberOfResidents;
    }

    //Returns the renovation costs for this scenario.
    @Override
    public int getRenovationCosts() {
        return statistics.calculateRandomNumberWithDeviation(22500 , 2000) * numberOfResidents;
    }

    // Calculates the emissions of renovations.
    @Override
    public int getRenovationEmissions() {
        return statistics.calculateRandomNumberWithDeviation(2000 , 200) * numberOfResidents;
    }

    //Returns the increase in resident satisfaction after renovations due to the scenario.
    @Override
    public int getSatisfactionIncrease() {
        return statistics.calculateRandomNumberWithDeviation(20, 4);
    }

    //Returns the renovation waste.
    @Override
    public int getRenovationWaste() {
        return statistics.calculateRandomNumberWithDeviation(80, 15) * numberOfResidents;
    }

    //Returns the increase in satisfaction
    @Override
    public int getOperatingEmissions() {
        return statistics.calculateRandomNumberWithDeviation(600, 50) * numberOfResidents;
    }

    //Returns the operating energy consumption
    @Override
    public int getOperatingCosts() {
        return statistics.calculateRandomNumberWithDeviation(1500, 150) * numberOfResidents;
    }

    //Returns the number of residents
    @Override
    public int getNumberOfResidents() {
        return numberOfResidents;
    }

    //Returns the lifetime of the building
    @Override
    public int getLifetime() {
        return statistics.calculateRandomNumberWithDeviation(50, 5);
    }


    //Returns the demolition costs
    @Override
    public int getDemolitionCosts() {
        return statistics.calculateRandomNumberWithDeviation(12000, 1200) * numberOfResidents;
    }

    //Returns the demolition emissions
    @Override
    public int getDemolitionEmissions() {
        return statistics.calculateRandomNumberWithDeviation(1200, 150) * numberOfResidents;
    }

    // Returns the amount of waste produced during demolition.
    @Override
    public int getDemolitionWaste() {
        return statistics.calculateRandomNumberWithDeviation(2500, 250) * numberOfResidents;
    }

    //Returns the initial resident satisfaction
    @Override
    public int getInitialResidentSatisfaction() {
        return statistics.calculateRandomNumberWithDeviation(75, 5);
    }

    //Returns the average satisfaction decline per year
    @Override
    public int getAverageSatisfactionDeclinePerYear() {
        return statistics.calculateRandomNumberWithDeviation(2, 1);
    }

}
