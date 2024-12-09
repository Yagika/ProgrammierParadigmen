package test.java.scenarios;

import org.junit.Before;
import org.junit.Test;
import src.main.java.material.model.Material;
import src.main.java.material.model.MaterialClass;
import src.main.java.material.repository.MaterialRepository;
import src.main.java.scenarios.DynamicScenario;
import src.main.java.scenarios.Parameters;

import java.util.HashMap;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

public class DynamicScenarioTest {

    private DynamicScenario dynamicScenario;
    private Parameters parameters;
    private Map<Material, Double> buildPlan;

    /**
     * Sets up the test environment before each test method is executed.
     * Initializes the parameters map with predefined values and creates a DynamicScenario instance.
     */
    @Before
    public void setUp() {
        // Initializing parameters with test values
        parameters = new Parameters(
                5,
                2000,
                100,
                1500,
                50,
                200,
                300,
                150,
                1000,
                200,
                300
        );

       parameters.setLifetime(50);
       parameters.setInitialResidentSatisfaction(75);
       parameters.setAverageSatisfactionDeclinePerYear(2);
       parameters.setSatisfactionIncrease(5);
       parameters.setRenovationCycle(10);
       parameters.setRenovationStdDev(2);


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
     * Tests if the renovation emissions are calculated correctly based on buildPlan and parameters.
     */
    @Test
    public void testRenovationEmissionsCalculation() {
        int expectedRenovationEmissions = (int) (parameters.getRenovationEmissions());
        assertEquals(expectedRenovationEmissions, dynamicScenario.getRenovationEmissions());
    }
}
