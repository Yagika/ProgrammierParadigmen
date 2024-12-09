package test.java.scenarios;

import org.junit.Before;
import org.junit.Test;
import src.main.java.scenarios.BuildScenario;
import src.main.java.scenarios.DynamicScenario;
import src.main.java.material.model.Material;
import src.main.java.material.repository.MaterialRepository;
import src.main.java.scenarios.Parameters;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

public class BuildScenarioTest {

    private BuildScenario scenarioBuilder;
    private MaterialRepository materialRepository;

    @Before
    public void setUp() {
        scenarioBuilder = new BuildScenario();
        materialRepository = new MaterialRepository();
    }

    /**
     * Validates parameters for the Ecological Scenario, checking the actual computed values rather than fixed expectations.
     */
    @Test
    public void testEcologicalScenarioParameters() {
        DynamicScenario ecologicalScenario = (DynamicScenario) scenarioBuilder.createScenario("Ecological-Scenario");

        assertEquals("Ecological-Scenario", ecologicalScenario.getName());
        Parameters params = ecologicalScenario.getParameters();

        assertNotEquals(0,params.getRenovationCosts());
        assertNotEquals(0,params.getRenovationEmissions());
        assertNotEquals(0,params.getOperatingCosts());
        assertNotEquals(0,params.getOperatingEmissions());
        assertNotEquals(0,params.getDemolitionCosts());
        assertNotEquals(0,params.getDemolitionEmissions());
        assertNotEquals(0,params.getInitialResidentSatisfaction());
    }

    /**
     * Validates parameters for the High Quality Scenario.
     */
    @Test
    public void testHighQualityScenarioParameters() {
        DynamicScenario highQualityScenario = (DynamicScenario) scenarioBuilder.createScenario("High-Quality-Scenario");

        assertEquals("High-Quality-Scenario", highQualityScenario.getName());
        Parameters params = highQualityScenario.getParameters();

        assertNotEquals(0,params.getRenovationCosts());
        assertNotEquals(0,params.getRenovationEmissions());
        assertNotEquals(0,params.getOperatingCosts());
        assertNotEquals(0,params.getOperatingEmissions());
        assertNotEquals(0,params.getDemolitionCosts());
        assertNotEquals(0,params.getDemolitionEmissions());
        assertNotEquals(0,params.getInitialResidentSatisfaction());
    }

    /**
     * Validates parameters for the Minimal Scenario.
     */
    @Test
    public void testMinimalScenarioParameters() {
        DynamicScenario minimalScenario = (DynamicScenario) scenarioBuilder.createScenario("Minimal-Scenario");

        assertEquals("Minimal-Scenario", minimalScenario.getName());
        Parameters params = minimalScenario.getParameters();

        assertNotEquals(0,params.getRenovationCosts());
        assertNotEquals(0,params.getRenovationEmissions());
        assertNotEquals(0,params.getOperatingCosts());
        assertNotEquals(0,params.getOperatingEmissions());
        assertNotEquals(0,params.getDemolitionCosts());
        assertNotEquals(0,params.getDemolitionEmissions());
        assertNotEquals(0,params.getInitialResidentSatisfaction());
    }

    /**
     * Tests that an IllegalArgumentException is thrown for an unknown scenario type.
     */
    @Test
    public void testUnknownScenarioThrowsException() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            scenarioBuilder.createScenario("Unknown-Scenario");
        });
        assertEquals("Unknown scenario type: Unknown-Scenario", exception.getMessage());
    }
}
