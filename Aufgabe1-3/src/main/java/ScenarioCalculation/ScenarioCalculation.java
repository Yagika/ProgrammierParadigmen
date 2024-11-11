package src.main.java.ScenarioCalculation;

import src.main.java.material.model.Material;

import java.util.Map;

/**
 * MAIN CLASS Author: Yana.
 * <p>
 * JAVA DOC Author: Yana.
 * <p>
 * STYLE: FUNKTIONAL
 * <p>
 * ScenarioCalculation class handles calculations related to construction, including costs, emissions, and insulation factors.
 * <p>
 * GOOD: Modular and readable code, with each method focused on a specific calculation.
 * BAD: Hardcoded constants reduce flexibility.
 * ERROR: Null or invalid input may lead to runtime exceptions or incorrect results.
 * SOLUTION: Add input validation to handle null and invalid data. Refactor constants into configurable parameters.
 */
public class ScenarioCalculation {
    /**
     * Computes the total construction cost based on the materials in the build plan.
     * <p>
     * PRECONDITION: buildPlan is not null and contains valid entries with positive quantities for each material and Materials with positive key and value.
     * POSTCONDITION: Returns the calculated total construction cost as an integer.
     *
     * @param buildPlan The map containing materials and their quantities for construction.
     * @return The total construction cost in euro.
     */
    public static int computeConstructionCost(Map<Material, Double> buildPlan) {
        return buildPlan.entrySet().stream()
                .mapToInt(entry -> (int) (entry.getKey().getPrice() * entry.getValue()))
                .sum();
    }

    /**
     * Computes the total construction emissions based on the materials in the build plan.
     * <p>
     * PRECONDITION: buildPlan is not null and contains valid entries with positive quantities for each material and Materials with positive key and value.
     * POSTCONDITION: Returns the calculated total construction emissions as an integer.
     *
     * @param buildPlan The map containing materials and their quantities for construction.
     * @return The total construction emissions in kg.
     */
    public static int computeConstructionEmissions(Map<Material, Double> buildPlan) {
        return buildPlan.entrySet().stream()
                .mapToInt(entry -> (int) (entry.getKey().getProductionEmissions() * entry.getValue()))
                .sum();
    }

    /**
     * Computes the insulation factor based on the materials in the build plan.
     * <p>
     * PRECONDITION: buildPlan is not null and contains valid entries with positive quantities for each material and Materials with positive key and value and materialRepository must not be null.
     * POSTCONDITION: Returns the insulation factor, which is a double value calculated based on the materials in the build plan and must be between 0 and 100.
     *
     * @param buildPlan The map of materials and their quantities used for construction.
     * @return The insulation factor as a double.
     */
    public static double computeInsulationFactor(Map<Material, Double> buildPlan) {
        return buildPlan.keySet().stream()
                .mapToDouble(m -> switch (m.getMaterialClass()) {
                    case DREIFACHGLAS -> 0.7;
                    case DOPPELGLAS -> 0.85;
                    case DAEMMUNG -> 0.9;
                    default -> 1.0;
                })
                .reduce(1.0, (a, b) -> a * b);
    }

    /**
     * Computes the demolition emissions based on the materials in the build plan.
     * <p>
     * PRECONDITION: buildPlan is not null and contains valid entries with positive quantities for each material and Materials with positive key and value and statistics must not be null.
     * POSTCONDITION: Returns the calculated demolition emissions with random deviation applied.
     *
     * @param buildPlan The map of materials and their quantities used for construction.
     * @return The demolition emissions kg as an integer.
     */
    public static int computeDemolitionEmissions(Map<Material, Double> buildPlan) {
        return buildPlan.entrySet().stream()
                .mapToInt(entry -> (int) (entry.getKey().getDemolitionEmissions() * entry.getValue()))
                .sum();
    }

    /**
     * Computes the demolition waste based on the materials in the build plan.
     * <p>
     * PRECONDITION: buildPlan is not null and contains valid entries with positive quantities for each material and Materials with positive key and value and statistics must not be null.
     * POSTCONDITION: Returns the calculated demolition waste with random deviation applied.
     *
     * @param buildPlan The map of materials and their quantities used for construction.
     * @return The demolition waste in kg as an integer.
     */
    public static int computeDemolitionWaste(Map<Material, Double> buildPlan) {
        return buildPlan.entrySet().stream()
                .mapToInt(entry -> (int) (entry.getKey().getProductionEmissions() * entry.getValue() * 0.1))
                .sum();
    }
}
