package src.main.java.scenarios;

import src.main.java.material.model.Material;
import src.main.java.material.model.MaterialClass;
import src.main.java.material.repository.MaterialRepository;
import src.main.java.statistics.Statistics;

import java.util.HashMap;
import java.util.Map;

/**
 * Builds different types of scenarios based on the given name.
 */
public class BuildScenario {
    // Object to generate random numbers with deviation.
    private static final Statistics statistics = new Statistics();
    private static final MaterialRepository materialRepository = new MaterialRepository();

    /**
     * Creates a scenario with parameters based on the scenario name.
     *
     * @param name The name of the scenario.
     * @return A Scenario object with calculated parameters.
     */
    public Scenario createScenario(String name) {
        Map<String, Integer> parameters = new HashMap<>();
        Map<Material, Double> buildPlan = new HashMap<>();
        switch (name) {
            //Build Ecological-Scenario
            case "Ecological-Scenario":
                buildPlan = computeMaterialListForEcological();
                parameters = computeKeyNumbers(buildPlan);
                parameters.put("lifetime", statistics.calculateRandomNumberWithDeviation(50, 5));
                parameters.put("renovationCycle", 20);
                parameters.put("renovationStdDev", 5);
                parameters.put("satisfactionIncrease", statistics.calculateRandomNumberWithDeviation(20, 4));
                parameters.put("initialResidentSatisfaction", statistics.calculateRandomNumberWithDeviation(75, 5));
                parameters.put("averageSatisfactionDeclinePerYear", statistics.calculateRandomNumberWithDeviation(2, 1));
                //parameters.put("constructionCosts", statistics.calculateRandomNumberWithDeviation(125000, 650));
                //parameters.put("constructionEmissions", statistics.calculateRandomNumberWithDeviation(120, 10));
                //parameters.put("renovationCosts", statistics.calculateRandomNumberWithDeviation(22500, 2000));
                //parameters.put("renovationEmissions", statistics.calculateRandomNumberWithDeviation(2000, 200));
                //parameters.put("renovationWaste", statistics.calculateRandomNumberWithDeviation(80, 15));
                //parameters.put("operatingEmissions", statistics.calculateRandomNumberWithDeviation(600, 50));
                //parameters.put("operatingCosts", statistics.calculateRandomNumberWithDeviation(1500, 150));
                //parameters.put("demolitionCosts", statistics.calculateRandomNumberWithDeviation(12000, 1200));
                //parameters.put("demolitionEmissions", statistics.calculateRandomNumberWithDeviation(1200, 150));
                //parameters.put("demolitionWaste", statistics.calculateRandomNumberWithDeviation(2500, 250));
                //parameters.put("satisfactionIncrease", statistics.calculateRandomNumberWithDeviation(20, 4));
                //parameters.put("initialResidentSatisfaction", statistics.calculateRandomNumberWithDeviation(75, 5));
                //parameters.put("averageSatisfactionDeclinePerYear", statistics.calculateRandomNumberWithDeviation(2, 1));
                //parameters.put("lifetime", statistics.calculateRandomNumberWithDeviation(50, 5));
                //parameters.put("renovationCycle", 20);
                //parameters.put("renovationStdDev", 5);
                break;

            //Build High-Quality-Scenario
            case "High-Quality-Scenario":
                buildPlan = computeMaterialListForHighQuality();
                parameters = computeKeyNumbers(buildPlan);
                parameters.put("satisfactionIncrease", statistics.calculateRandomNumberWithDeviation(25, 5));
                parameters.put("initialResidentSatisfaction", statistics.calculateRandomNumberWithDeviation(85, 5));
                parameters.put("averageSatisfactionDeclinePerYear", statistics.calculateRandomNumberWithDeviation(2, 1));
                parameters.put("lifetime", statistics.calculateRandomNumberWithDeviation(100, 10));
                parameters.put("renovationCycle", 25);
                parameters.put("renovationStdDev", 8);

                //parameters.put("constructionCosts", statistics.calculateRandomNumberWithDeviation(150000, 650));
                //parameters.put("constructionEmissions", statistics.calculateRandomNumberWithDeviation(100, 10));
                //parameters.put("renovationCosts", statistics.calculateRandomNumberWithDeviation(30000, 3000));
                //parameters.put("renovationEmissions", statistics.calculateRandomNumberWithDeviation(1500, 150));
                //parameters.put("renovationWaste", statistics.calculateRandomNumberWithDeviation(100, 15));
                //parameters.put("operatingEmissions", statistics.calculateRandomNumberWithDeviation(700, 50));
                //parameters.put("operatingCosts", statistics.calculateRandomNumberWithDeviation(1800, 200));
                //parameters.put("demolitionCosts", statistics.calculateRandomNumberWithDeviation(15000, 1500));
                //parameters.put("demolitionEmissions", statistics.calculateRandomNumberWithDeviation(1000, 120));
                //parameters.put("demolitionWaste", statistics.calculateRandomNumberWithDeviation(2000, 200));
                break;

            //Build Minimal-Scenario
            case "Minimal-Scenario":
                buildPlan = computeMaterialListForMinimal();
                parameters = computeKeyNumbers(buildPlan);
                parameters.put("satisfactionIncrease", statistics.calculateRandomNumberWithDeviation(15, 3));
                parameters.put("initialResidentSatisfaction", statistics.calculateRandomNumberWithDeviation(65, 5));
                parameters.put("averageSatisfactionDeclinePerYear", statistics.calculateRandomNumberWithDeviation(3, 1));
                parameters.put("lifetime", statistics.calculateRandomNumberWithDeviation(50, 5));
                parameters.put("renovationCycle", 20);
                parameters.put("renovationStdDev", 5);

                //parameters.put("constructionCosts", statistics.calculateRandomNumberWithDeviation(100000, 650));
                //parameters.put("constructionEmissions", statistics.calculateRandomNumberWithDeviation(200, 15));
                //parameters.put("renovationCosts", statistics.calculateRandomNumberWithDeviation(17500, 1500));
                //parameters.put("renovationEmissions", statistics.calculateRandomNumberWithDeviation(3000, 250));
                //parameters.put("renovationWaste", statistics.calculateRandomNumberWithDeviation(150, 20));
                //parameters.put("operatingEmissions", statistics.calculateRandomNumberWithDeviation(1200, 100));
                //parameters.put("operatingCosts", statistics.calculateRandomNumberWithDeviation(2500, 200));
                //parameters.put("demolitionCosts", statistics.calculateRandomNumberWithDeviation(10000, 1000));
                //parameters.put("demolitionEmissions", statistics.calculateRandomNumberWithDeviation(2000, 200));
                //parameters.put("demolitionWaste", statistics.calculateRandomNumberWithDeviation(4000, 300));

                break;
            // Throw an error for unknown scenarios.
            default:
                throw new IllegalArgumentException("Unknown scenario type: " + name);
        }

        return new DynamicScenario(name, parameters, buildPlan);
    }

    private Map<Material, Double> computeMaterialListForEcological() {
        Map<Material, Double> buildPlan = new HashMap<>();
        buildPlan.put(materialRepository.getMaterialByClass(MaterialClass.BETON), 2.0);
        buildPlan.put(materialRepository.getMaterialByClass(MaterialClass.ZIEGEL), 2.5);
        buildPlan.put(materialRepository.getMaterialByClass(MaterialClass.DAEMMUNG), 2.0);
        buildPlan.put(materialRepository.getMaterialByClass(MaterialClass.FENSTERRAHMEN), 0.8);
        buildPlan.put(materialRepository.getMaterialByClass(MaterialClass.DREIFACHGLAS), 0.8); // Energiesparendes Glas
        buildPlan.put(materialRepository.getMaterialByClass(MaterialClass.GIPSKARTONPLATTEN), 1.5);
        buildPlan.put(materialRepository.getMaterialByClass(MaterialClass.FLIESEN), 0.5);
        buildPlan.put(materialRepository.getMaterialByClass(MaterialClass.DACHZIEGEL), 0.6);
        buildPlan.put(materialRepository.getMaterialByClass(MaterialClass.SANITAERANLAGEN), 0.15);
        buildPlan.put(materialRepository.getMaterialByClass(MaterialClass.HOLZ), 1.0);
        buildPlan.put(materialRepository.getMaterialByClass(MaterialClass.HOLZBODEN), 6.0); //Wenig Fläche, aber recyclbares Holz
        buildPlan.put(materialRepository.getMaterialByClass(MaterialClass.VERKABELUNG), 10.0);
        return buildPlan;
    }

    private Map<Material, Double> computeMaterialListForHighQuality() {
        Map<Material, Double> buildPlan = new HashMap<>();
        buildPlan.put(materialRepository.getMaterialByClass(MaterialClass.BETON), 3.0);
        buildPlan.put(materialRepository.getMaterialByClass(MaterialClass.ZIEGEL), 3.0);
        buildPlan.put(materialRepository.getMaterialByClass(MaterialClass.DAEMMUNG), 2.5);
        buildPlan.put(materialRepository.getMaterialByClass(MaterialClass.FENSTERRAHMEN), 1.0);
        buildPlan.put(materialRepository.getMaterialByClass(MaterialClass.DREIFACHGLAS), 1.0); // Hochwertiges Glas
        buildPlan.put(materialRepository.getMaterialByClass(MaterialClass.GIPSKARTONPLATTEN), 2.0);
        buildPlan.put(materialRepository.getMaterialByClass(MaterialClass.FLIESEN), 0.8);
        buildPlan.put(materialRepository.getMaterialByClass(MaterialClass.DACHZIEGEL), 1.0);
        buildPlan.put(materialRepository.getMaterialByClass(MaterialClass.SANITAERANLAGEN), 0.8);   // Fast ein Bad pP
        buildPlan.put(materialRepository.getMaterialByClass(MaterialClass.HOLZ), 1.5);
        buildPlan.put(materialRepository.getMaterialByClass(MaterialClass.HOLZBODEN), 10.0); // Hochwertiger Boden
        buildPlan.put(materialRepository.getMaterialByClass(MaterialClass.VERKABELUNG), 15.0);
        buildPlan.put(materialRepository.getMaterialByClass(MaterialClass.PUTZ), 2.0);
        return buildPlan;
    }

    private Map<Material, Double> computeMaterialListForMinimal() {
        Map<Material, Double> buildPlan = new HashMap<>();
        buildPlan.put(materialRepository.getMaterialByClass(MaterialClass.BETON), 2.0);
        buildPlan.put(materialRepository.getMaterialByClass(MaterialClass.ZIEGEL), 1.5);
        buildPlan.put(materialRepository.getMaterialByClass(MaterialClass.DOPPELGLAS), 0.8); // Einfaches Glas
        buildPlan.put(materialRepository.getMaterialByClass(MaterialClass.FENSTERRAHMEN), 0.8); // Einfacher Rahmen
        buildPlan.put(materialRepository.getMaterialByClass(MaterialClass.GIPSKARTONPLATTEN), 1.0);
        buildPlan.put(materialRepository.getMaterialByClass(MaterialClass.DACHZIEGEL), 0.5);
        buildPlan.put(materialRepository.getMaterialByClass(MaterialClass.SANITAERANLAGEN), 0.1);
        buildPlan.put(materialRepository.getMaterialByClass(MaterialClass.LAMINATBODEN), 6.0);
        buildPlan.put(materialRepository.getMaterialByClass(MaterialClass.VERKABELUNG), 8.0);
        return buildPlan;
    }


    private static Map<String, Integer> computeKeyNumbers(Map<Material, Double> buildPlan) {
        Map<String, Integer> parameters = new HashMap<>();
        parameters.put("constructionCosts", computeConstructionCost(buildPlan));
        parameters.put("constructionEmissions", computeConstructionEmissions(buildPlan));
        parameters.put("renovationCosts", computeRenovationCosts(buildPlan));

        parameters.put("renovationWaste", computeRenovationWaste(buildPlan));
        parameters.put("operatingEmissions", statistics.calculateRandomNumberWithDeviation((int)(600 * computeInsulationFactor(buildPlan)), 50));
        parameters.put("operatingCosts", statistics.calculateRandomNumberWithDeviation((int)(1500 * computeInsulationFactor(buildPlan)), 150));
        //lifetime
        parameters.put("demolitionCosts", computeDemolitionCosts(buildPlan));
        parameters.put("demolitionEmissions", computeDemolitionEmissions(buildPlan));
        parameters.put("demolitionWaste", computeDemolitionWaste(buildPlan));
        parameters.put("renovationEmissions", computeRenovationEmissions(buildPlan));

        return parameters;
    }

    private static int computeConstructionCost(Map<Material, Double> buildPlan) {
        int constructionCost = 0;
        for (Map.Entry<Material, Double> entry : buildPlan.entrySet()) {
            constructionCost += (int) (entry.getKey().getPrice() * entry.getValue()); //Construction Cost per resident
        }
        return constructionCost;
    }

    private static int computeConstructionEmissions(Map<Material, Double> buildPlan) {
        int constructionEmissions = 0;
        for (Map.Entry<Material, Double> entry : buildPlan.entrySet()) {
            constructionEmissions += (int) (entry.getKey().getProductionEmissions() * entry.getValue()); //Construction Cost per resident
        }
        return constructionEmissions;
    }

    private static int computeRenovationCosts(Map<Material, Double> buildPlan) {
        return statistics.calculateRandomNumberWithDeviation((int)(computeConstructionCost(buildPlan) * 0.2), 2000);
    }

    private static int computeRenovationEmissions(Map<Material, Double> buildPlan) {
        int renovationEmissions = 0;
        for (Map.Entry<Material, Double> entry : buildPlan.entrySet()) {
            renovationEmissions += (int) (entry.getKey().getProductionEmissions() * entry.getValue() * 0.05); // 5 % der Produktionsemissionen
        }
        return statistics.calculateRandomNumberWithDeviation(renovationEmissions, 200);
    }

    private static int computeRenovationWaste(Map<Material, Double> buildPlan) {
        int renovationWaste = 0;
        for (Map.Entry<Material, Double> entry : buildPlan.entrySet()) {
            renovationWaste += (int) (entry.getKey().getDemolitionEmissions() * entry.getValue() * 0.05);
        }
        return statistics.calculateRandomNumberWithDeviation(renovationWaste, 15);
    }

    private static double computeInsulationFactor(Map<Material, Double> buildPlan) {
        double insulationFactor = 1.0;
        if (buildPlan.containsKey(materialRepository.getMaterialByClass(MaterialClass.DREIFACHGLAS))) {
            insulationFactor *= 0.7;
        } else if (buildPlan.containsKey(materialRepository.getMaterialByClass(MaterialClass.DOPPELGLAS))) {
            insulationFactor *= 0.85;
        }
        if (buildPlan.containsKey(materialRepository.getMaterialByClass(MaterialClass.DAEMMUNG))) {
            insulationFactor *= 0.9;
        }
        return insulationFactor;
    }

    private static int computeDemolitionCosts(Map<Material, Double> buildPlan) {
        int demolitionCosts = 0;
        for (Map.Entry<Material, Double> entry : buildPlan.entrySet()) {
            demolitionCosts += (int) (entry.getKey().getPrice() * entry.getValue() * 0.1);
        }
        return statistics.calculateRandomNumberWithDeviation(demolitionCosts, 1200);
    }

    private static int computeDemolitionEmissions(Map<Material, Double> buildPlan) {
        int demolitionEmissions = 0;
        for (Map.Entry<Material, Double> entry : buildPlan.entrySet()) {
            demolitionEmissions += (int) (entry.getKey().getDemolitionEmissions() * entry.getValue());
        }
        return statistics.calculateRandomNumberWithDeviation(demolitionEmissions, 150);
    }

    private static int computeDemolitionWaste(Map<Material, Double> buildPlan) {
        int demolitionWaste = 0;
        for (Map.Entry<Material, Double> entry : buildPlan.entrySet()) {
            demolitionWaste += (int) (entry.getKey().getProductionEmissions() * entry.getValue() * 0.1);
        }
        return statistics.calculateRandomNumberWithDeviation(demolitionWaste, 250);
    }
}