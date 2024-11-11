package src.main.java.material.model;

import java.util.*;

/**
 * MAIN CLASS Author: Moritz.
 * <p>
 * JAVA DOC Author: Yana.
 * <p>
 * STYLE: PROCEDURAL (because it directly manipulates data using functions and global variables, following a step-by-step approach).
 * <p>
 * This class simulates the reuse of construction materials based on probabilities.
 * Reuse is determined randomly for each material class.
 * <p>
 * GOOD: Random reuse adds variety and simulates real-world scenarios.
 * BAD: The procedural approach, while straightforward, does not scale well for more complex scenarios where multiple rules or conditions might apply for material reuse.
 * BAD: Using random chance to determine reuse can lead to unrealistic results, as it does not consider factors like material condition, age, or wear.
 * ERROR: The code assumes that all materials are equally likely to be reused, which does not reflect the actual complexity and variability in real-world construction material reuse.
 * SOLUTION: Implement a validation step to ensure that reuse probabilities are applied realistically and consistently across material types.
 */
public class ReusableMaterial {

    private static final Random random = new Random();

    /**
     * Simulates the reusable amount for each material.
     * <p>
     * PRECONDITION: The materials map must not be null and should contain valid `Material` objects with their corresponding quantities.
     * POSTCONDITION: A map is returned containing the materials that are reused and their respective quantities, if any.
     *
     * @param materials Map of materials and their quantities.
     * @return A map of reusable materials and the calculated amounts.
     */
    public static Map<Material, Double> simulateReusableMaterials(Map<Material, Double> materials) {
        Map<Material, Double> reusableMaterials = new HashMap<>();
        Set<Map.Entry<Material, Double>> entries = materials.entrySet();


        for (Map.Entry<Material, Double> entry : entries) {
            Material material = entry.getKey();
            double quantity = entry.getValue();

            boolean reuse = random.nextBoolean();

            if (reuse) {
                double reusePercentage = getReusePercentageForClass(material.getMaterialClass());
                double reusedAmount = quantity * reusePercentage;
                reusableMaterials.put(material, reusedAmount);
            }
        }
        return reusableMaterials;
    }

    /**
     * Calculates reuse percentage based on material class.
     * <p>
     * PRECONDITION: A valid material class must be provided; it must not be null.
     * POSTCONDITION: The reuse percentage is calculated and returned for the given material class.
     *
     * @param materialClass The material class.
     * @return Reuse percentage (0.0 to 1.0).
     */
    private static double getReusePercentageForClass(MaterialClass materialClass) {
        double reusePercentage;
        switch (materialClass) {
            case ZIEGEL:
                reusePercentage = 0.7 + (0.3 * random.nextDouble());
                break;
            case HOLZ:
                reusePercentage = 0.3 + (0.5 * random.nextDouble());
                break;
            case STAHL:
                reusePercentage = 0.6 + (0.4 * random.nextDouble());
                break;
            case DAEMMUNG:
                reusePercentage = 0.2 + (0.3 * random.nextDouble());
                break;
            default:
                reusePercentage = 0.5;
                break;
        }

        return reusePercentage;
    }
}
