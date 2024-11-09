package src.main.java.material.model;

import java.util.*;

/*
 STYLE: Prozedural(, because it directly manipulates data using functions (such as simulateReusableMaterials and getReusePercentageForClass)
 to perform specific tasks without encapsulating state in objects. The logic is executed in a linear, step-by-step manner,
 where data (e.g., the materials map) is passed into functions and the results are returned.
 The program makes use of global variables (like random) to handle the control flow.
 */


/**
 * The `ReusableMaterial` class simulates the reuse of construction materials based on predefined probabilities and material classes.
 * It contains a method to calculate how much of a given material can be reused.
 *
 * The reuse is decided randomly, with each material type having a specific probability of being reused.
 * The amount of material that can be reused depends on its material class.
 */
public class ReusableMaterial {

    private static final Random random = new Random();
    /**
     * Simulates the reuse of materials and calculates how much of each material can be reused.
     *
     * @param materials A map of materials (Material as the key) and their available quantities (Double as the value).
     * @return A map of reusable materials and the calculated amounts that can be reused.
     *         If a material cannot be reused, it will not be included in the returned map.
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
     * Determines the percentage of a material that can be reused based on its material class.
     * Each material class has a different reuse probability range.
     *
     * @param materialClass The material class of the current material.
     * @return A double value representing the reuse percentage (from 0.0 to 1.0).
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
