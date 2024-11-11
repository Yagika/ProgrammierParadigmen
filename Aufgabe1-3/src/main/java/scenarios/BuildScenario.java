package src.main.java.scenarios;

import src.main.java.material.model.Material;
import src.main.java.material.model.MaterialClass;
import src.main.java.material.repository.MaterialRepository;
import src.main.java.statistics.Statistics;

import java.util.HashMap;
import java.util.Map;

import static src.main.java.ScenarioCalculation.ScenarioCalculation.*;

/**
 * MAIN CLASS Author: Yana.
 * <p>
 * JAVA DOC Author: Larissa.
 * <p>
 * Builds different types of scenarios based on the given name.
 * <p>
 * STYLE: OBJECT-ORIENTED, because the data and the methods are encapsulated within the class. The class allows for the reuse of scenario logic, as the entire scenario creation process is organized within a single class.
 * <p>
 * BAD: Low class cohesion (,because the class is responsible for a variety of tasks.)
 * BAD: high object coupling (the class directly depends on other classes like MaterialRepository, Statistics, and Material, making it tightly bound to these components.)
 * BAD: relies on hard-coded scenario names and many methods rely on hard coded keys or quantities
 * ERROR: relies on correct scenario names if a false name is provided, the system could become inconsistent.
 * SOLUTION: this class should be removed instead there should be a class Scenario with multiple subtypes which inherit methods like computeConstructionEmissions,
 *          but implements constructor and methods like computeMaterialListForHighQuality() themselves.
 */
public class BuildScenario {
    // Object to generate random numbers with deviation.
    private static final Statistics statistics = new Statistics();
    private static final MaterialRepository materialRepository = new MaterialRepository();

    /**
     * Creates a scenario with parameters based on the scenario name.
     * PRECONDITION: The 'name' parameter must be a valid and known scenario type ("Ecological-Scenario",
     *               "High-Quality-Scenario", or "Minimal-Scenario") and statistics must not be null.
     * POSTCONDITION: Returns a valid Scenario object initialized with calculated parameters and material plans.
     *
     * BAD: The method may throw an exception if an unsupported scenario name is provided, requiring the user to
     *      know exact names (switch case), which reduces flexibility. For new scenario types the method must be adapted -> subtyping should be used instead.
     * BAD: Uses multiple hardcoded strings as map keys; could lead to errors if key names are mistyped and might benefit from constants. -> Instead of giving parameters in Map, the constructor could be adapted to have multiple parameters.
     *
     * @param name The name of the scenario.
     * @return A Scenario object with calculated parameters.
     * @throws IllegalArgumentException if an unknown scenario type is provided.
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
                break;
            // Throw an error for unknown scenarios.
            default:
                // BAD: Hard-coded scenario names; makes it harder to extend for additional scenarios.
                throw new IllegalArgumentException("Unknown scenario type: " + name);
        }

        return new DynamicScenario(name, parameters, buildPlan);
    }

    /**
     * Computes the material map for the Ecological scenario.
     * PRECONDITION: MaterialRepository must contain valid entries for each MaterialClass used in this method.
     * POSTCONDITION: Returns a map with the required materials and their quantities for the ecological build plan.
     *
     * @return A map containing materials and their quantities for the ecological scenario.
     */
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



    /**
     * Computes the material map for the High-Quality scenario.
     * PRECONDITION: MaterialRepository must contain valid entries for each MaterialClass used in this method.
     * POSTCONDITION: Returns a map with the required materials and their quantities for the high-quality build plan.
     *
     * @return A map containing materials and their quantities for the high-quality scenario.
     */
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

    /**
     * Computes the material map for the Minimal scenario.
     * PRECONDITION: MaterialRepository must contain valid entries for each MaterialClass used in this method.
     * POSTCONDITION: Returns a map with the required materials and their quantities for the minimal build plan.
     *
     * @return A map containing materials and their quantities for the minimal scenario.
     */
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


    /**
     * Computes the key performance indicators for the given build plan.
     * PRECONDITION: buildPlan is not null and contains valid entries with positive quantities for each material and Materials with positive key and value.
     * POSTCONDITION: Returns a map containing calculated parameters for construction, renovation, and operational phases,
     *                including costs, emissions, and waste.
     *
     * @param buildPlan The build plan map containing materials and their quantities.
     * @return A map containing calculated parameters such as costs in euro, emissions in kg, and waste in kg.
     */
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

//    /**
//     * Computes the total construction cost based on the materials in the build plan.
//     * PRECONDITION: buildPlan is not null and contains valid entries with positive quantities for each material and Materials with positive key and value.
//     * POSTCONDITION: Returns the calculated total construction cost as an integer.
//     *
//     * @param buildPlan The map containing materials and their quantities for construction.
//     * @return The total construction cost in euro.
//     */
//    private static int computeConstructionCost(Map<Material, Double> buildPlan) {
//        int constructionCost = 0;
//        for (Map.Entry<Material, Double> entry : buildPlan.entrySet()) {
//            constructionCost += (int) (entry.getKey().getPrice() * entry.getValue()); //Construction Cost per resident
//        }
//        return constructionCost;
//    }
//
//    /**
//     * Computes the total construction emissions based on the materials in the build plan.
//     * PRECONDITION: buildPlan is not null and contains valid entries with positive quantities for each material and Materials with positive key and value.
//     * POSTCONDITION: Returns the calculated total construction emissions as an integer.
//     *
//     *
//     * @param buildPlan The map containing materials and their quantities for construction.
//     * @return The total construction emissions in kg.
//     */
//    private static int computeConstructionEmissions(Map<Material, Double> buildPlan) {
//        int constructionEmissions = 0;
//        for (Map.Entry<Material, Double> entry : buildPlan.entrySet()) {
//            constructionEmissions += (int) (entry.getKey().getProductionEmissions() * entry.getValue()); //Construction Cost per resident
//        }
//        return constructionEmissions;
//    }

    /**
     * Computes the renovation costs based on the construction costs.
     *
     * PRECONDITION: buildPlan is not null and contains valid entries with positive quantities for each material and Materials with positive key and value and statistics must not be null.
     * POSTCONDITION: Returns renovation costs as 20% of the construction cost with a random deviation.
     *
     * @param buildPlan The map of materials and their quantities used for construction.
     * @return The renovation costs in euro as an integer.
     */
    private static int computeRenovationCosts(Map<Material, Double> buildPlan) {
        return statistics.calculateRandomNumberWithDeviation((int)(computeConstructionCost(buildPlan) * 0.2), 2000);
    }


    /**
     * Computes the renovation emissions based on the materials in the build plan.
     *
     * PRECONDITION: buildPlan is not null and contains valid entries with positive quantities for each material and Materials with positive key and value  and statistics must not be null.
     * POSTCONDITION: Returns the calculated renovation emissions with a random deviation applied.
     *
     * @param buildPlan The map of materials and their quantities used for construction.
     * @return The renovation emissions in kg as an integer.
     */
    private static int computeRenovationEmissions(Map<Material, Double> buildPlan) {
        int renovationEmissions = 0;
        for (Map.Entry<Material, Double> entry : buildPlan.entrySet()) {
            renovationEmissions += (int) (entry.getKey().getProductionEmissions() * entry.getValue() * 0.05); // 5 % der Produktionsemissionen
        }
        return statistics.calculateRandomNumberWithDeviation(renovationEmissions, 200);
    }

    /**
     * Computes the renovation waste based on the materials in the build plan.
     *
     * PRECONDITION: buildPlan is not null and contains valid entries with positive quantities for each material and Materials with positive key and value and statistics must not be null and statistics must not be null.
     * POSTCONDITION: Returns the calculated renovation waste with a random deviation applied.
     *
     * @param buildPlan The map of materials and their quantities used for construction.
     * @return The renovation waste in kg as an integer.
     */
    private static int computeRenovationWaste(Map<Material, Double> buildPlan) {
        int renovationWaste = 0;
        for (Map.Entry<Material, Double> entry : buildPlan.entrySet()) {
            renovationWaste += (int) (entry.getKey().getDemolitionEmissions() * entry.getValue() * 0.05);
        }
        return statistics.calculateRandomNumberWithDeviation(renovationWaste, 15);
    }


//    /**
//     * Computes the insulation factor based on the materials in the build plan.
//     *
//     * PRECONDITION: buildPlan is not null and contains valid entries with positive quantities for each material and Materials with positive key and value and materialRepository must not be null.
//     * POSTCONDITION: Returns the insulation factor, which is a double value calculated based on the materials in the build plan and must be between 0 and 100.
//     *
//     * @param buildPlan The map of materials and their quantities used for construction.
//     * @return The insulation factor as a double.
//     */
//    private static double computeInsulationFactor(Map<Material, Double> buildPlan) {
//        double insulationFactor = 1.0;
//        if (buildPlan.containsKey(materialRepository.getMaterialByClass(MaterialClass.DREIFACHGLAS))) {
//            insulationFactor *= 0.7;
//        } else if (buildPlan.containsKey(materialRepository.getMaterialByClass(MaterialClass.DOPPELGLAS))) {
//            insulationFactor *= 0.85;
//        }
//        if (buildPlan.containsKey(materialRepository.getMaterialByClass(MaterialClass.DAEMMUNG))) {
//            insulationFactor *= 0.9;
//        }
//        return insulationFactor;
//    }

    /**
     * Computes the demolition costs based on the materials in the build plan.
     *
     * PRECONDITION: buildPlan is not null and contains valid entries with positive quantities for each material and Materials with positive key and value and statistics must not be null.
     * POSTCONDITION: Returns the calculated demolition costs with random deviation applied.
     *
     * @param buildPlan The map of materials and their quantities used for construction.
     * @return The demolition costs in euro as an integer.
     */
    private static int computeDemolitionCosts(Map<Material, Double> buildPlan) {
        int demolitionCosts = 0;
        for (Map.Entry<Material, Double> entry : buildPlan.entrySet()) {
            demolitionCosts += (int) (entry.getKey().getPrice() * entry.getValue() * 0.1);
        }
        return statistics.calculateRandomNumberWithDeviation(demolitionCosts, 1200);
    }
//    /**
//     * Computes the demolition emissions based on the materials in the build plan.
//     *
//     * PRECONDITION: buildPlan is not null and contains valid entries with positive quantities for each material and Materials with positive key and value and statistics must not be null.
//     * POSTCONDITION: Returns the calculated demolition emissions with random deviation applied.
//     *
//     *
//     * @param buildPlan The map of materials and their quantities used for construction.
//     * @return The demolition emissions kg as an integer.
//     */
//    private static int computeDemolitionEmissions(Map<Material, Double> buildPlan) {
//        int demolitionEmissions = 0;
//        for (Map.Entry<Material, Double> entry : buildPlan.entrySet()) {
//            demolitionEmissions += (int) (entry.getKey().getDemolitionEmissions() * entry.getValue());
//        }
//        return statistics.calculateRandomNumberWithDeviation(demolitionEmissions, 150);
//    }
//
//    /**
//     * Computes the demolition waste based on the materials in the build plan.
//     *
//     * PRECONDITION: buildPlan is not null and contains valid entries with positive quantities for each material and Materials with positive key and value and statistics must not be null.
//     * POSTCONDITION: Returns the calculated demolition waste with random deviation applied.
//     *
//     *
//     * @param buildPlan The map of materials and their quantities used for construction.
//     * @return The demolition waste in kg as an integer.
//     */
//    private static int computeDemolitionWaste(Map<Material, Double> buildPlan) {
//        int demolitionWaste = 0;
//        for (Map.Entry<Material, Double> entry : buildPlan.entrySet()) {
//            demolitionWaste += (int) (entry.getKey().getProductionEmissions() * entry.getValue() * 0.1);
//        }
//        return statistics.calculateRandomNumberWithDeviation(demolitionWaste, 250);
//    }
}
