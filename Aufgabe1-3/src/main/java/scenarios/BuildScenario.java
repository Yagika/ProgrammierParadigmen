package src.main.java.scenarios;

import src.main.java.statistics.Statistics;

import java.util.HashMap;
import java.util.Map;

/**
 * Builds different types of scenarios based on the given name.
 */
public class BuildScenario {
    // Object to generate random numbers with deviation.
    private static Statistics statistics = new Statistics();

    /**
     * Creates a scenario with parameters based on the scenario name.
     *
     * @param name The name of the scenario.
     * @return A Scenario object with calculated parameters.
     */
    public static Scenario createScenario(String name) {
        Map<String, Integer> parameters = new HashMap<>();
        switch (name) {
            //Build Ecological-Scenario
            case "Ecological-Scenario":
                parameters.put("constructionCosts", statistics.calculateRandomNumberWithDeviation(125000, 650));
                parameters.put("constructionEmissions", statistics.calculateRandomNumberWithDeviation(120, 10));
                parameters.put("renovationCosts", statistics.calculateRandomNumberWithDeviation(22500, 2000));
                parameters.put("renovationEmissions", statistics.calculateRandomNumberWithDeviation(2000, 200));
                parameters.put("satisfactionIncrease", statistics.calculateRandomNumberWithDeviation(20, 4));
                parameters.put("renovationWaste", statistics.calculateRandomNumberWithDeviation(80, 15));
                parameters.put("operatingEmissions", statistics.calculateRandomNumberWithDeviation(600, 50));
                parameters.put("operatingCosts", statistics.calculateRandomNumberWithDeviation(1500, 150));
                parameters.put("lifetime", statistics.calculateRandomNumberWithDeviation(50, 5));
                parameters.put("demolitionCosts", statistics.calculateRandomNumberWithDeviation(12000, 1200));
                parameters.put("demolitionEmissions", statistics.calculateRandomNumberWithDeviation(1200, 150));
                parameters.put("demolitionWaste", statistics.calculateRandomNumberWithDeviation(2500, 250));
                parameters.put("initialResidentSatisfaction", statistics.calculateRandomNumberWithDeviation(75, 5));
                parameters.put("averageSatisfactionDeclinePerYear", statistics.calculateRandomNumberWithDeviation(2, 1));
                parameters.put("renovationCycle", 20);
                parameters.put("renovationStdDev", 5);
                break;
            //Build High-Quality-Scenario
            case "High-Quality-Scenario":
                parameters.put("constructionCosts", statistics.calculateRandomNumberWithDeviation(150000, 650));
                parameters.put("constructionEmissions", statistics.calculateRandomNumberWithDeviation(100, 10));
                parameters.put("renovationCosts", statistics.calculateRandomNumberWithDeviation(30000, 3000));
                parameters.put("renovationEmissions", statistics.calculateRandomNumberWithDeviation(1500, 150));
                parameters.put("satisfactionIncrease", statistics.calculateRandomNumberWithDeviation(25, 5));
                parameters.put("renovationWaste", statistics.calculateRandomNumberWithDeviation(100, 15));
                parameters.put("operatingEmissions", statistics.calculateRandomNumberWithDeviation(700, 50));
                parameters.put("operatingCosts", statistics.calculateRandomNumberWithDeviation(1800, 200));
                parameters.put("lifetime", statistics.calculateRandomNumberWithDeviation(100, 10));
                parameters.put("demolitionCosts", statistics.calculateRandomNumberWithDeviation(15000, 1500));
                parameters.put("demolitionEmissions", statistics.calculateRandomNumberWithDeviation(1000, 120));
                parameters.put("demolitionWaste", statistics.calculateRandomNumberWithDeviation(2000, 200));
                parameters.put("initialResidentSatisfaction", statistics.calculateRandomNumberWithDeviation(85, 5));
                parameters.put("averageSatisfactionDeclinePerYear", statistics.calculateRandomNumberWithDeviation(2, 1));
                parameters.put("renovationCycle", 25);
                parameters.put("renovationStdDev", 8);
                break;
            //Build Minimal-Scenario
            case "Minimal-Scenario":
                parameters.put("constructionCosts", statistics.calculateRandomNumberWithDeviation(100000, 650));
                parameters.put("constructionEmissions", statistics.calculateRandomNumberWithDeviation(200, 15));
                parameters.put("renovationCosts", statistics.calculateRandomNumberWithDeviation(17500, 1500));
                parameters.put("renovationEmissions", statistics.calculateRandomNumberWithDeviation(3000, 250));
                parameters.put("satisfactionIncrease", statistics.calculateRandomNumberWithDeviation(15, 3));
                parameters.put("renovationWaste", statistics.calculateRandomNumberWithDeviation(150, 20));
                parameters.put("operatingEmissions", statistics.calculateRandomNumberWithDeviation(1200, 100));
                parameters.put("operatingCosts", statistics.calculateRandomNumberWithDeviation(2500, 200));
                parameters.put("lifetime", statistics.calculateRandomNumberWithDeviation(50, 5));
                parameters.put("demolitionCosts", statistics.calculateRandomNumberWithDeviation(10000, 1000));
                parameters.put("demolitionEmissions", statistics.calculateRandomNumberWithDeviation(2000, 200));
                parameters.put("demolitionWaste", statistics.calculateRandomNumberWithDeviation(4000, 300));
                parameters.put("initialResidentSatisfaction", statistics.calculateRandomNumberWithDeviation(65, 5));
                parameters.put("averageSatisfactionDeclinePerYear", statistics.calculateRandomNumberWithDeviation(3, 1));
                parameters.put("renovationCycle", 20);
                parameters.put("renovationStdDev", 5);
                break;
            // Throw an error for unknown scenarios.
            default:
                throw new IllegalArgumentException("Unknown scenario type: " + name);
        }

        return new DynamicScenario(name, parameters);
    }
}