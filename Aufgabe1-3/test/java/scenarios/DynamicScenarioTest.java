package test.java.scenarios;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;
import src.main.java.scenarios.DynamicScenario;
/**
 * This class tests the functionality of the DynamicScenario class, including
 * the constructor and the initiate method, ensuring that the scenario
 * parameters are initialized and computed correctly.
 */
public class DynamicScenarioTest {

    private DynamicScenario dynamicScenario;
    private Map<String, Integer> parameters;
    /**
     * Sets up the test environment before each test method is executed.
     * Initializes the parameters map with predefined values and creates a DynamicScenario instance.
     */
    @BeforeEach
    public void setUp() {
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
        dynamicScenario = new DynamicScenario("Test Scenario", parameters);
    }

    /**
     * Test constructor initializes the scenario correctly.
     */
    @Test
    public void testConstructor() {
        assertEquals("Test Scenario", dynamicScenario.getName());
        assertEquals(parameters, dynamicScenario.getParameters());
    }

    /**
     * Test the initiate method correctly computes values from parameters.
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
     * Test initiate with missing parameters.
     */
    @Test
    public void testInitiateWithDefaultValues() {
        parameters.remove("numberOfResidents");
        dynamicScenario = new DynamicScenario("Default Scenario", parameters);
        dynamicScenario.initiate();
        assertEquals(50, dynamicScenario.getNumberOfResidents());

    }
}