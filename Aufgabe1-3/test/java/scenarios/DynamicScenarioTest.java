package test.java.scenarios;

import org.junit.Before;
import org.junit.Test;
import src.main.java.material.model.Material;
import src.main.java.material.model.MaterialClass;
import src.main.java.material.repository.MaterialRepository;
import src.main.java.scenarios.DynamicScenario;

import java.util.HashMap;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

public class DynamicScenarioTest {

    private DynamicScenario dynamicScenario;
    private Map<String, Integer> parameters;
    private Map<Material, Double> buildPlan;

    /**
     * Sets up the test environment before each test method is executed.
     * Initializes the parameters map with predefined values and creates a DynamicScenario instance.
     */
    @Before
    public void setUp() {
        // Initializing parameters with test values
        parameters = new HashMap<>();
        parameters.put("constructionCosts", 2000);
        parameters.put("constructionEmissions", 100);
        parameters.put("renovationCosts", 1500);
        parameters.put("renovationEmissions", 50);
        parameters.put("renovationWaste", 200);
        parameters.put("operatingEmissions", 300);
        parameters.put("operatingCosts", 150);
        parameters.put("lifetime", 50);
        parameters.put("demolitionCosts", 1000);
        parameters.put("demolitionEmissions", 200);
        parameters.put("demolitionWaste", 300);
        parameters.put("initialResidentSatisfaction", 75);
        parameters.put("averageSatisfactionDeclinePerYear", 2);
        parameters.put("satisfactionIncrease", 5);
        parameters.put("renovationCycle", 10);
        parameters.put("renovationStdDev", 2);
        parameters.put("numberOfResidents", 5);

        // Initializing buildPlan with materials and quantities
        MaterialRepository materialRepository = new MaterialRepository();
        buildPlan = new HashMap<>();
        buildPlan.put(materialRepository.getMaterialByClass(MaterialClass.BETON), 2.0);
        buildPlan.put(materialRepository.getMaterialByClass(MaterialClass.ZIEGEL), 3.0);
        buildPlan.put(materialRepository.getMaterialByClass(MaterialClass.FENSTERRAHMEN), 1.0);
        buildPlan.put(materialRepository.getMaterialByClass(MaterialClass.DAEMMUNG), 1.5);

        // Creating DynamicScenario instance with new constructor
        dynamicScenario = new DynamicScenario("Test Scenario", parameters, buildPlan);
    }

    /**
     * Tests if the constructor initializes the scenario correctly with the given parameters and buildPlan.
     */
    @Test
    public void testConstructor() {
        assertEquals("Test Scenario", dynamicScenario.getName());
        assertEquals(parameters, dynamicScenario.getParameters());
        assertEquals(buildPlan, dynamicScenario.getMaterials());
    }

    /**
     * Tests if the initiate method computes values correctly from parameters and buildPlan.
     */
    @Test
    public void testInitiate() {
        dynamicScenario.initiate();
        assertEquals(10000, dynamicScenario.getConstructionCosts());
        assertEquals(500, dynamicScenario.getConstructionEmissions());
        assertEquals(7500, dynamicScenario.getRenovationCosts());
        assertEquals(250, dynamicScenario.getRenovationEmissions());
        assertEquals(1000, dynamicScenario.getRenovationWaste());
        assertEquals(1500, dynamicScenario.getOperatingEmissions());
        assertEquals(750, dynamicScenario.getOperatingCosts());
        assertEquals(50, dynamicScenario.getLifetime());
        assertEquals(5000, dynamicScenario.getDemolitionCosts());
        assertEquals(1000, dynamicScenario.getDemolitionEmissions());
        assertEquals(1500, dynamicScenario.getDemolitionWaste());
        assertEquals(75, dynamicScenario.getInitialResidentSatisfaction());
        assertEquals(2, dynamicScenario.getAverageSatisfactionDeclinePerYear());
        assertEquals(5, dynamicScenario.getSatisfactionIncrease());
        assertEquals(10, dynamicScenario.getRenovationCycle());
        assertEquals(2, dynamicScenario.getRenovationStandardDeviation());
        assertEquals(5, dynamicScenario.getNumberOfResidents());
    }

    /**
     * Tests if the scenario correctly uses default values for missing parameters.
     */
    @Test
    public void testInitiateWithDefaultValues() {
        parameters.remove("numberOfResidents");
        dynamicScenario = new DynamicScenario("Default Scenario", parameters, buildPlan);
        dynamicScenario.initiate();
        assertEquals(50, dynamicScenario.getNumberOfResidents()); // Default value when numberOfResidents is missing
    }

    /**
     * Tests if the renovation emissions are calculated correctly based on buildPlan and parameters.
     */
    @Test
    public void testRenovationEmissionsCalculation() {
        dynamicScenario.initiate();
        int expectedRenovationEmissions = (int) (parameters.get("renovationEmissions") * parameters.get("numberOfResidents"));
        assertEquals(expectedRenovationEmissions, dynamicScenario.getRenovationEmissions());
    }
}
