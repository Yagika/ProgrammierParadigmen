package test.java.scenarios;

import org.junit.Before;
import org.junit.Test;

import static org.junit.jupiter.api.Assertions.*;

import src.main.java.scenarios.BuildScenario;
import src.main.java.scenarios.DynamicScenario;

/**
 * Unit tests for the BuildScenario class, validating the parameters of
 * different dynamic scenarios: Ecological, High Quality, and Minimal.
 */
public class BuildScenarioTest {

    private DynamicScenario ecologicalScenario;
    private DynamicScenario highQualityScenario;
    private DynamicScenario minimalScenario;

    /**
     * Sets up the test environment by initializing the scenario instances
     * before each test method is executed.
     */
    @Before
    public void setUp() {
        BuildScenario scenarioBuilder = new BuildScenario();
        ecologicalScenario = (DynamicScenario) scenarioBuilder.createScenario("Ecological-Scenario");
        highQualityScenario = (DynamicScenario) scenarioBuilder.createScenario("High-Quality-Scenario");
        minimalScenario = (DynamicScenario) scenarioBuilder.createScenario("Minimal-Scenario");
    }

    /**
     * Tests the parameters of the Ecological Scenario to ensure they
     * fall within expected ranges.
     */
    @Test
    public void testEcologicalScenarioParameters() {
        assertEquals("Ecological-Scenario", ecologicalScenario.getName());
        assertTrue(ecologicalScenario.getParameters().get("constructionCosts") >= 124350 && ecologicalScenario.getParameters().get("constructionCosts") <= 125650);
        assertTrue(ecologicalScenario.getParameters().get("constructionEmissions") >= 110 && ecologicalScenario.getParameters().get("constructionEmissions") <= 130);
        assertTrue(ecologicalScenario.getParameters().get("renovationCosts") >= 20500 && ecologicalScenario.getParameters().get("renovationCosts") <= 24500);
        assertTrue(ecologicalScenario.getParameters().get("renovationEmissions") >= 1800 && ecologicalScenario.getParameters().get("renovationEmissions") <= 2200);
        assertTrue(ecologicalScenario.getParameters().get("satisfactionIncrease") >= 16 && ecologicalScenario.getParameters().get("satisfactionIncrease") <= 24);
        assertTrue(ecologicalScenario.getParameters().get("renovationWaste") >= 65 && ecologicalScenario.getParameters().get("renovationWaste") <= 95);
        assertTrue(ecologicalScenario.getParameters().get("operatingEmissions") >= 550 && ecologicalScenario.getParameters().get("operatingEmissions") <= 650);
        assertTrue(ecologicalScenario.getParameters().get("operatingCosts") >= 1350 && ecologicalScenario.getParameters().get("operatingCosts") <= 1650);
        assertTrue(ecologicalScenario.getParameters().get("lifetime") >= 45 && ecologicalScenario.getParameters().get("lifetime") <= 55);
        assertTrue(ecologicalScenario.getParameters().get("demolitionCosts") >= 10800 && ecologicalScenario.getParameters().get("demolitionCosts") <= 13200);
        assertTrue(ecologicalScenario.getParameters().get("demolitionEmissions") >= 1050 && ecologicalScenario.getParameters().get("demolitionEmissions") <= 1350);
        assertTrue(ecologicalScenario.getParameters().get("demolitionWaste") >= 2250 && ecologicalScenario.getParameters().get("demolitionWaste") <= 2750);
        assertTrue(ecologicalScenario.getParameters().get("initialResidentSatisfaction") >= 70 && ecologicalScenario.getParameters().get("initialResidentSatisfaction") <= 80);
        assertTrue(ecologicalScenario.getParameters().get("averageSatisfactionDeclinePerYear") >= 1 && ecologicalScenario.getParameters().get("averageSatisfactionDeclinePerYear") <= 3);
        assertEquals(20, ecologicalScenario.getParameters().get("renovationCycle").intValue());
        assertEquals(5, ecologicalScenario.getParameters().get("renovationStdDev").intValue());
    }

    /**
     * Tests the parameters of the High Quality Scenario to ensure they
     * fall within expected ranges.
     */
    @Test
    public void testHighQualityScenarioParameters() {
        assertEquals("High-Quality-Scenario", highQualityScenario.getName());
        assertTrue(highQualityScenario.getParameters().get("constructionCosts") >= 149350 && highQualityScenario.getParameters().get("constructionCosts") <= 150650);
        assertTrue(highQualityScenario.getParameters().get("constructionEmissions") >= 90 && highQualityScenario.getParameters().get("constructionEmissions") <= 110);
        assertTrue(highQualityScenario.getParameters().get("renovationCosts") >= 27000 && highQualityScenario.getParameters().get("renovationCosts") <= 33000);
        assertTrue(highQualityScenario.getParameters().get("renovationEmissions") >= 1350 && highQualityScenario.getParameters().get("renovationEmissions") <= 1650);
        assertTrue(highQualityScenario.getParameters().get("satisfactionIncrease") >= 20 && highQualityScenario.getParameters().get("satisfactionIncrease") <= 30);
        assertTrue(highQualityScenario.getParameters().get("renovationWaste") >= 85 && highQualityScenario.getParameters().get("renovationWaste") <= 115);
        assertTrue(highQualityScenario.getParameters().get("operatingEmissions") >= 650 && highQualityScenario.getParameters().get("operatingEmissions") <= 750);
        assertTrue(highQualityScenario.getParameters().get("operatingCosts") >= 1600 && highQualityScenario.getParameters().get("operatingCosts") <= 2000);
        assertTrue(highQualityScenario.getParameters().get("lifetime") >= 90 && highQualityScenario.getParameters().get("lifetime") <= 110);
        assertTrue(highQualityScenario.getParameters().get("demolitionCosts") >= 13500 && highQualityScenario.getParameters().get("demolitionCosts") <= 16500);
        assertTrue(highQualityScenario.getParameters().get("demolitionEmissions") >= 880 && highQualityScenario.getParameters().get("demolitionEmissions") <= 1120);
        assertTrue(highQualityScenario.getParameters().get("demolitionWaste") >= 1800 && highQualityScenario.getParameters().get("demolitionWaste") <= 2200);
        assertTrue(highQualityScenario.getParameters().get("initialResidentSatisfaction") >= 80 && highQualityScenario.getParameters().get("initialResidentSatisfaction") <= 90);
        assertTrue(highQualityScenario.getParameters().get("averageSatisfactionDeclinePerYear") >= 1 && highQualityScenario.getParameters().get("averageSatisfactionDeclinePerYear") <= 3);
        assertEquals(25, highQualityScenario.getParameters().get("renovationCycle").intValue());
        assertEquals(8, highQualityScenario.getParameters().get("renovationStdDev").intValue());
    }

    /**
     * Tests the parameters of the Minimal Scenario to ensure they
     * fall within expected ranges.
     */
    @Test
    public void testMinimalScenarioParameters() {
        assertEquals("Minimal-Scenario", minimalScenario.getName());
        assertTrue(minimalScenario.getParameters().get("constructionCosts") >= 99350 && minimalScenario.getParameters().get("constructionCosts") <= 100650);
        assertTrue(minimalScenario.getParameters().get("constructionEmissions") >= 185 && minimalScenario.getParameters().get("constructionEmissions") <= 215);
        assertTrue(minimalScenario.getParameters().get("renovationCosts") >= 16000 && minimalScenario.getParameters().get("renovationCosts") <= 19000);
        assertTrue(minimalScenario.getParameters().get("renovationEmissions") >= 2750 && minimalScenario.getParameters().get("renovationEmissions") <= 3250);
        assertTrue(minimalScenario.getParameters().get("satisfactionIncrease") >= 12 && minimalScenario.getParameters().get("satisfactionIncrease") <= 18);
        assertTrue(minimalScenario.getParameters().get("renovationWaste") >= 130 && minimalScenario.getParameters().get("renovationWaste") <= 170);
        assertTrue(minimalScenario.getParameters().get("operatingEmissions") >= 1100 && minimalScenario.getParameters().get("operatingEmissions") <= 1300);
        assertTrue(minimalScenario.getParameters().get("operatingCosts") >= 2300 && minimalScenario.getParameters().get("operatingCosts") <= 2700);
        assertTrue(minimalScenario.getParameters().get("lifetime") >= 45 && minimalScenario.getParameters().get("lifetime") <= 55);
        assertTrue(minimalScenario.getParameters().get("demolitionCosts") >= 9000 && minimalScenario.getParameters().get("demolitionCosts") <= 11000);
        assertTrue(minimalScenario.getParameters().get("demolitionEmissions") >= 1800 && minimalScenario.getParameters().get("demolitionEmissions") <= 2200);
        assertTrue(minimalScenario.getParameters().get("demolitionWaste") >= 3700 && minimalScenario.getParameters().get("demolitionWaste") <= 4300);
        assertTrue(minimalScenario.getParameters().get("initialResidentSatisfaction") >= 60 && minimalScenario.getParameters().get("initialResidentSatisfaction") <= 70);
        assertTrue(minimalScenario.getParameters().get("averageSatisfactionDeclinePerYear") >= 2 && minimalScenario.getParameters().get("averageSatisfactionDeclinePerYear") <= 4);
        assertEquals(20, minimalScenario.getParameters().get("renovationCycle").intValue());
        assertEquals(5, minimalScenario.getParameters().get("renovationStdDev").intValue());

    }

    /**
     * Tests that an IllegalArgumentException is thrown for an unknown scenario type.
     */
    @Test
    public void testUnknownScenarioThrowsException() {
        BuildScenario scenarioBuilder = new BuildScenario();
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            scenarioBuilder.createScenario("Unknown-Scenario");
        });
        assertEquals("Unknown scenario type: Unknown-Scenario", exception.getMessage());
    }
}

