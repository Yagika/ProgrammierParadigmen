package src.main.java.material.model;

import java.util.*;

/**
 * MAIN CLASS Author: Larissa.
 * <p>
 * JAVA DOC Author: Larissa.
 * <p>
 * STYLE: PROCEDURAL (because it directly manipulates data using functions and global variables, following a step-by-step approach).
 * <p>
 * This class simulates the reuse of construction materials based on probabilities.
 * Reuse is determined randomly for each material class.
 * <p>
 * GOOD: Functions are used to perform specific tasks, such as simulating reusable materials and calculating reuse percentages
 * BAD: The logic in getReusePercentageForClass is hard-coded based on material classes
 */
public class ReusableMaterial {

    private static final Random random = new Random();

    /**
     * NOTE: Simulates the reusable amount for each material.
     *
     * PRECONDITION: The materials map cannot be null or empty. Each Material object must be valid.
     * POSTCONDITION: Returns a map of reusable materials with the calculated reusable amounts based on material classes.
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
     * NOTE: Calculates reuse percentage based on material class.
     *
     * PRECONDITION: The materialClass must be a valid MaterialClass enum.
     * POSTCONDITION: Returns a reuse percentage value between 0.0 and 1.0.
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
