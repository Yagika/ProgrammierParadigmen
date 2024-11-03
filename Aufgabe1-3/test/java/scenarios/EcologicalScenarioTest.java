package test.java.scenarios;

import org.junit.Test;
import org.junit.jupiter.api.BeforeEach;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import src.main.java.scenarios.BuildScenario;
import src.main.java.scenarios.DynamicScenario;


/**
 * This class is designed to test the functionality of the EcologicalScenario class.
 */
public class EcologicalScenarioTest {

    DynamicScenario ecologicalScenario=(DynamicScenario) BuildScenario.createScenario("Ecological-Scenario");

    /**
     * Sets up the test environment by initializing the HighQualityScenario instance.
     */
    @BeforeEach()
    public void setUp() {
        ecologicalScenario.initiate();
    }

    /**
     * Tests the name of the ecological scenario.
     * Asserts that the scenario name is 'Ecological-Scenario'.
     */
    @Test
    public void testGetName() {
        assertEquals("The scenario name should be 'Ecological-Scenario'.", "Ecological-Scenario", ecologicalScenario.getName());
    }

    /**
     * Tests the number of residents in the scenario.
     * Calculates the average number of residents over 1500 iterations
     * and asserts that it is between 40 and 60 inclusive.
     */
    @Test
    public void testComputeNumberOfResidents() {

        double sum = 0;
        for (int i = 0; i < 1500; i++) {
            sum = sum + ecologicalScenario.computeNumberOfResidents();
        }
        int residents = (int) (sum / 1500);
        assertTrue("The number of residents should be between 40 and 60. " + residents, residents >= 40 && residents <= 60);
    }

    /**
     * Tests the construction costs for the ecological scenario.
     * Calculates the average construction costs over 1500 iterations
     * and asserts that they are between 124,350 and 125,650 inclusive.
     */
    @Test
    public void testComputeConstructionCosts() {
        double sum = 0;
        for (int i = 0; i < 1500; i++) {
            sum = sum + ecologicalScenario.computeConstructionCosts();
        }
        int costs = (int) (sum / 1500) / 50;
        assertTrue("The construction costs per inhabitant were to be between 124.350 and 125.650. " + costs, costs >= 124350 && costs <= 125650);
    }

    /**
     * Tests the construction emissions for the ecological scenario.
     * Calculates the average construction emissions over 1500 iterations
     * and asserts that they are between 110 and 130 inclusive.
     */
    @Test
    public void testComputeConstructionEmissions() {

        double sum = 0;
        for (int i = 0; i < 1500; i++) {
            sum = sum + ecologicalScenario.computeConstructionEmissions();
        }
        int emissions = (int) (sum / 1500) / 50;
        assertTrue("The construction emissions per inhabitant should be between 110 and 130. " + emissions, emissions >= 110 && emissions <= 130);
    }

    /**
     * Tests the renovation costs for the ecological scenario.
     * Calculates the average renovation costs over 1500 iterations
     * and asserts that they are between 20,500 and 24,500 inclusive.
     */
    @Test
    public void testComputeRenovationCosts() {
        double sum = 0;
        for (int i = 0; i < 1500; i++) {
            sum = sum + ecologicalScenario.computeRenovationCosts();
        }
        int renovationCosts = (int) (sum / 1500) / 50;
        assertTrue("The renovation costs per inhabitant should be between 20.500 and 24.500. " + renovationCosts, renovationCosts >= 20500 && renovationCosts <= 24500);
    }

    /**
     * Tests the renovation emissions for the ecological scenario.
     * Calculates the average renovation emissions over 1500 iterations
     * and asserts that they are between 1,800 and 2,200 inclusive.
     */
    @Test
    public void testComputeRenovationEmissions() {
        double sum = 0;
        for (int i = 0; i < 1500; i++) {
            sum = sum + ecologicalScenario.computeRenovationEmissions();
        }
        int renovationEmissions = (int) (sum / 1500) / 50;
        assertTrue("Renovation emissions per inhabitant should be between 1.800 and 2.200. " + renovationEmissions, renovationEmissions >= 1800 && renovationEmissions <= 2200);
    }

    /**
     * Tests the increase in resident satisfaction for the ecological scenario.
     * Calculates the average increase in satisfaction over 1500 iterations
     * and asserts that it is between 16 and 24 inclusive.
     */
    @Test
    public void testComputeSatisfactionIncrease() {
        double sum = 0;
        for (int i = 0; i < 1500; i++) {
            sum = sum + ecologicalScenario.computeSatisfactionIncrease();
        }
        int satisfactionIncrease = (int) (sum / 1500);
        assertTrue("The increase in satisfaction should be between 16 and 24. " + satisfactionIncrease, satisfactionIncrease >= 16 && satisfactionIncrease <= 24);
    }


    /**
     * Tests the renovation waste for the ecological scenario.
     * Calculates the average renovation waste over 1500 iterations
     * and asserts that it is between 65 and 95 inclusive.
     */
    @Test
    public void testComputeRenovationWaste() {
        double sum = 0;
        for (int i = 0; i < 1500; i++) {
            sum = sum + ecologicalScenario.computeRenovationWaste();
        }
        int renovationWaste = (int) (sum / 1500) / 50;
        assertTrue("The renovation waste per resident should be between 65 and 95. " + renovationWaste, renovationWaste >= 65 && renovationWaste <= 95);
    }

    /**
     * Tests the operating emissions for the ecological scenario.
     * Calculates the average operating emissions over 1500 iterations
     * and asserts that they are between 550 and 650 inclusive.
     */
    @Test
    public void testComputeOperatingEmissions() {
        double sum = 0;
        for (int i = 0; i < 1500; i++) {
            sum = sum + ecologicalScenario.computeOperatingEmissions();
        }
        int operatingEmissions = (int) (sum / 1500) / 50;
        assertTrue("Operating emissions per inhabitant should be between 550 and 650. " + operatingEmissions, operatingEmissions >= 550 && operatingEmissions <= 650);
    }

    /**
     * Tests the operating costs for the ecological scenario.
     * Calculates the average operating costs over 1500 iterations
     * and asserts that they are between 1,350 and 1,650 inclusive.
     */
    @Test
    public void testComputeOperatingCosts() {
        double sum = 0;
        for (int i = 0; i < 1500; i++) {
            sum = sum + ecologicalScenario.computeOperatingCosts();
        }
        int operatingCosts = (int) (sum / 1500) / 50;
        assertTrue("The operating costs per inhabitant should be between 1.350 and 1.650. " + operatingCosts, operatingCosts >= 1350 && operatingCosts <= 1650);
    }

    /**
     * Tests the lifespan of the building in the ecological scenario.
     * Calculates the average lifespan over 1500 iterations
     * and asserts that it is between 45 and 55 years inclusive.
     */
    @Test
    public void testComputeLifetime() {
        double sum = 0;
        for (int i = 0; i < 1500; i++) {
            sum = sum + ecologicalScenario.computeLifetime();
        }
        int lifetime = (int) sum / 1500;
        assertTrue("The lifespan of the building should be between 45 and 55 years. " + lifetime, lifetime >= 45 && lifetime <= 55);
    }

    /**
     * Tests the demolition costs for the ecological scenario.
     * Calculates the average demolition costs over 1500 iterations
     * and asserts that they are between 10,800 and 13,200 inclusive.
     */
    @Test
    public void testComputeDemolitionCosts() {
        double sum = 0;
        for (int i = 0; i < 1500; i++) {
            sum = sum + ecologicalScenario.computeDemolitionCosts();
        }
        int demolitionCosts = (int) (sum / 1500) / 50;
        assertTrue("The demolition costs per resident should be between 10.800 and 13.200. " + demolitionCosts, demolitionCosts >= 10.800 && demolitionCosts <= 13200);
    }

    /**
     * Tests the demolition emissions for the ecological scenario.
     * Calculates the average demolition emissions over 1500 iterations
     * and asserts that they are between 1,050 and 1,350 inclusive.
     */
    @Test
    public void testComputeDemolitionEmissions() {
        double sum = 0;
        for (int i = 0; i < 1500; i++) {
            sum = sum + ecologicalScenario.computeDemolitionEmissions();
        }
        int demolitionEmissions = (int) (sum / 1500) / 50;
        assertTrue("Demolition emissions per resident should be between 1.050 and 1.350. " + demolitionEmissions, demolitionEmissions >= 1050 && demolitionEmissions <= 1350);
    }

    /**
     * Tests the demolition waste generated by the ecological scenario.
     * Calculates the average demolition waste per resident over 1500 iterations
     * and asserts that it falls within the range of 2,250 to 2,750 inclusive.
     */
    @Test
    public void testComputeDemolitionWaste() {
        double sum = 0;
        for (int i = 0; i < 1500; i++) {
            sum = sum + ecologicalScenario.computeDemolitionWaste();
        }
        int demolitionWaste = (int) (sum / 1500) / 50;
        assertTrue("The demolition waste per resident should be between 2.250 and 2.750. " + demolitionWaste, demolitionWaste >= 2250 && demolitionWaste <= 2750);
    }

    /**
     * Tests the initial resident satisfaction in the ecological scenario.
     * Calculates the average initial satisfaction over 1500 iterations
     * and asserts that it is between 70 and 80 inclusive.
     */
    @Test
    public void testComputeInitialResidentSatisfaction() {
        double sum = 0;
        for (int i = 0; i < 1500; i++) {
            sum = sum + ecologicalScenario.computeInitialResidentSatisfaction();
        }
        int initialSatisfaction = (int) (sum / 1500);
        assertTrue("The initial resident satisfaction should be between 70 and 80." + initialSatisfaction, initialSatisfaction >= 70 && initialSatisfaction <= 80);
    }

    /**
     * Tests the average decline in resident satisfaction per year in the ecological scenario.
     * Calculates the average satisfaction decline over 1500 iterations
     * and asserts that it falls within the range of 1 to 3 inclusive.
     */
    @Test
    public void testComputeAverageSatisfactionDeclinePerYear() {
        double sum = 0;
        for (int i = 0; i < 1500; i++) {
            sum = sum + ecologicalScenario.computeAverageSatisfactionDeclinePerYear();
        }
        int satisfactionDecline = (int) (sum / 1500);
        assertTrue("The average decrease in satisfaction per year should be between 1 and 3. " + satisfactionDecline, satisfactionDecline >= 1 && satisfactionDecline <= 3);
    }
}