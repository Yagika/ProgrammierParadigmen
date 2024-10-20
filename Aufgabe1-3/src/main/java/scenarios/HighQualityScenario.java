package src.main.java.scenarios;

import src.main.java.statistics.Statistics;

/**
 * Represents a high-quality construction scenario.
 * This class extends the abstract class Scenario and provides method implementations
 * related to construction, renovation, and operational aspects of a high-quality project.
 */
public class HighQualityScenario extends Scenario {

    Statistics statistics = new Statistics();
    // Name of the scenario
    String name = "High-Quality-Scenario";

    //Returns the name of the scenario.
    @Override
    public String getName() {
        return null;
    }

    // Number of residents associated with this scenario
    int numberOfResidents = 50;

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
        return statistics.calculateRandomNumberWithDeviation(150000, 650) * numberOfResidents;
    }


    //Returns the construction emissions.
    @Override
    public int getConstructionEmissions() {
        return statistics.calculateRandomNumberWithDeviation(100, 5) * numberOfResidents;
    }

    //Returns the renovation costs for this scenario.
    @Override
    public int getRenovationCosts() {
        return statistics.calculateRandomNumberWithDeviation(30000 , 3000) * numberOfResidents;
    }

    // Calculates the emissions of renovations.
    @Override
    public int getRenovationEmissions() {
        return statistics.calculateRandomNumberWithDeviation(1500 , 150) * numberOfResidents;
    }

    //Returns the increase in resident satisfaction after renovations due to the scenario.
    @Override
    public int getSatisfactionIncrease() {
        return statistics.calculateRandomNumberWithDeviation(25, 5);
    }

    //Returns the renovation waste
    @Override
    public int getRenovationWaste() {
        return statistics.calculateRandomNumberWithDeviation(100, 15) * numberOfResidents;
    }

    //Returns the operating emissions
    @Override
    public int getOperatingEmissions() {
        return statistics.calculateRandomNumberWithDeviation(700, 50) * numberOfResidents;
    }

    //Returns the operating energy consumption
    @Override
    public int getOperatingCosts() {
        return statistics.calculateRandomNumberWithDeviation(1800, 200) * numberOfResidents;
    }

    //Returns the number of residents
    @Override
    public int getNumberOfResidents() {
        return numberOfResidents;
    }

    //Returns the lifetime of the building
    @Override
    public int getLifetime() {
        return statistics.calculateRandomNumberWithDeviation(100, 10);
    }


    //Returns the demolition costs
    @Override
    public int getDemolitionCosts() {
        return statistics.calculateRandomNumberWithDeviation(15000, 1500) * numberOfResidents;
    }

    //Returns the demolition emissions
    @Override
    public int getDemolitionEmissions() {
        return statistics.calculateRandomNumberWithDeviation(1000, 120) * numberOfResidents;
    }

    // Returns the amount of waste produced during demolition.
    @Override
    public int getDemolitionWaste() {
        return statistics.calculateRandomNumberWithDeviation(2000, 200) * numberOfResidents;
    }

    //Returns the initial resident satisfaction
    @Override
    public int getInitialResidentSatisfaction() {
        return statistics.calculateRandomNumberWithDeviation(85, 5);
    }

    //Returns the average satisfaction decline per year
    @Override
    public int getAverageSatisfactionDeclinePerYear() {
        return statistics.calculateRandomNumberWithDeviation(2, 1);
    }

}
