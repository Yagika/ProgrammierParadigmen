package test.java.scenarios;

import org.junit.Test;
import org.junit.jupiter.api.BeforeEach;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import src.main.java.scenarios.BuildScenario;
import src.main.java.scenarios.DynamicScenario;


/**
 * This class is designed to test the functionality of the HighQualityScenario class.
 */
public class HighQualityScenarioTest {

    DynamicScenario scenario=(DynamicScenario) BuildScenario.createScenario("High-Quality-Scenario");
    /**
     * Sets up the test environment by initializing the HighQualityScenario instance.
     */
    @BeforeEach()
    public void setUp() {
        scenario.initiate();
    }

    /**
     * Tests the name of the scenario.
     * Asserts that the scenario name is 'High-Quality-Scenario'.
     */
    @Test
    public void testGetName() {
        assertEquals("The scenario name should be 'High-Quality-Scenario'.", "High-Quality-Scenario", scenario.getName());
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
            sum = sum + scenario.computeNumberOfResidents();
        }
        int residents = (int) (sum / 1500);
        assertTrue("The number of residents should be between 40 and 60. " + residents, residents >= 40 && residents <= 60);
    }

    /**
     * Tests the construction costs for the scenario.
     * Calculates the average construction costs over 1500 iterations
     * and asserts that it is between 149,350 and 150,650 inclusive.
     */
    @Test
    public void testComputeConstructionCosts() {
        double sum = 0;
        for (int i = 0; i < 1500; i++) {
            sum = sum + scenario.computeConstructionCosts();
        }
        int costs = (int) (sum / 1500) / 50;
        assertTrue("The construction costs per inhabitant were to be between 149,350 and 150,650. " + costs, costs >= 149350 && costs <= 150650);
    }

    /**
     * Tests the construction emissions for the scenario.
     * Calculates the average construction emissions over 1500 iterations
     * and asserts that it is between 95 and 105 inclusive.
     */
    @Test
    public void testComputeConstructionEmissions() {

        double sum = 0;
        for (int i = 0; i < 1500; i++) {
            sum = sum + scenario.computeConstructionEmissions();
        }
        int emissions = (int) (sum / 1500) / 50;
        assertTrue("The construction emissions per inhabitant should be between 90 and 110. " + emissions, emissions >= 90 && emissions <= 110);
    }

    /**
     * Tests the renovation costs for the scenario.
     * Calculates the average renovation costs over 1500 iterations
     * and asserts that it is between 27,000 and 33,000 inclusive.
     */
    @Test
    public void testComputeRenovationCosts() {
        double sum = 0;
        for (int i = 0; i < 1500; i++) {
            sum = sum + scenario.computeRenovationCosts();
        }
        int renovationCosts = (int) (sum / 1500) / 50;
        assertTrue("The renovation costs per inhabitant should be between 27.000 and 33.000. " + renovationCosts, renovationCosts >= 27000 && renovationCosts <= 33000);
    }

    /**
     * Tests the renovation emissions for the scenario.
     * Calculates the average renovation emissions over 1500 iterations
     * and asserts that it is between 1,350 and 1,650 inclusive.
     */
    @Test
    public void testComputeRenovationEmissions() {
        double sum = 0;
        for (int i = 0; i < 1500; i++) {
            sum = sum + scenario.computeRenovationEmissions();
        }
        int renovationEmissions = (int) (sum / 1500) / 50;
        assertTrue("Renovation emissions per inhabitant should be between 1.350 and 1.650. " + renovationEmissions, renovationEmissions >= 1350 && renovationEmissions <= 1650);
    }

    /**
     * Tests the satisfaction increase for the scenario.
     * Calculates the average satisfaction increase over 1500 iterations
     * and asserts that it is between 20 and 25 inclusive.
     */
    @Test
    public void testComputeSatisfactionIncrease() {
        double sum = 0;
        for (int i = 0; i < 1500; i++) {
            sum = sum + scenario.computeSatisfactionIncrease();
        }
        int satisfactionIncrease = (int) (sum / 1500);
        assertTrue("The increase in satisfaction should be between 20 and 30. " + satisfactionIncrease, satisfactionIncrease >= 20 && satisfactionIncrease <= 30);
    }


    /**
     * Tests the renovation waste for the scenario.
     * Calculates the average renovation waste over 1500 iterations
     * and asserts that it is between 85 and 115 inclusive.
     */
    @Test
    public void testComputeRenovationWaste() {
        double sum = 0;
        for (int i = 0; i < 1500; i++) {
            sum = sum + scenario.computeRenovationWaste();
        }
        int renovationWaste = (int) (sum / 1500) / 50;
        assertTrue("The renovation waste per resident should be between 85 and 115. " + renovationWaste, renovationWaste >= 85 && renovationWaste <= 115);
    }

    /**
     * Tests the operating emissions for the scenario.
     * Calculates the average operating emissions over 1500 iterations
     * and asserts that it is between 650 and 750 inclusive.
     */
    @Test
    public void testComputeOperatingEmissions() {
        double sum = 0;
        for (int i = 0; i < 1500; i++) {
            sum = sum + scenario.computeOperatingEmissions();
        }
        int operatingEmissions = (int) (sum / 1500) / 50;
        assertTrue("Operating emissions per inhabitant should be between 650 and 750. " + operatingEmissions, operatingEmissions >= 650 && operatingEmissions <= 750);
    }

    /**
     * Tests the operating costs for the scenario.
     * Calculates the average operating costs over 1500 iterations
     * and asserts that it is between 1,600 and 2,000 inclusive.
     */
    @Test
    public void testComputeOperatingCosts() {
        double sum = 0;
        for (int i = 0; i < 1500; i++) {
            sum = sum + scenario.computeOperatingCosts();
        }
        int operatingCosts = (int) (sum / 1500) / 50;
        assertTrue("The operating costs per inhabitant should be between 1.600 and 2.000. " + operatingCosts, operatingCosts >= 1600 && operatingCosts <= 2000);
    }

    /**
     * Tests the lifetime of the building in the scenario.
     * Calculates the average lifetime over 1500 iterations
     * and asserts that it is between 90 and 110 years inclusive.
     */
    @Test
    public void testComputeLifetime() {
        double sum = 0;
        for (int i = 0; i < 1500; i++) {
            sum = sum + scenario.computeLifetime();
        }
        int lifetime = (int) sum / 1500;
        assertTrue("The lifespan of the building should be between 90 and 110 years. " + lifetime, lifetime >= 90 && lifetime <= 110);
    }

    /**
     * Tests the demolition costs for the scenario.
     * Calculates the average demolition costs over 1500 iterations
     * and asserts that it is between 13,500 and 16,500 inclusive.
     */
    @Test
    public void testComputeDemolitionCosts() {
        double sum = 0;
        for (int i = 0; i < 1500; i++) {
            sum = sum + scenario.computeDemolitionCosts();
        }
        int demolitionCosts = (int) (sum / 1500) / 50;
        assertTrue("The demolition costs per resident should be between 13.500 and 16.500. " + demolitionCosts, demolitionCosts >= 13500 && demolitionCosts <= 16500);
    }

    /**
     * Tests the demolition emissions for the scenario.
     * Calculates the average demolition emissions over 1500 iterations
     * and asserts that it is between 880 and 1,120 inclusive.
     */
    @Test
    public void testComputeDemolitionEmissions() {
        double sum = 0;
        for (int i = 0; i < 1500; i++) {
            sum = sum + scenario.computeDemolitionEmissions();
        }
        int demolitionEmissions = (int) (sum / 1500) / 50;
        assertTrue("Demolition emissions per resident should be between 880 and 1.120. " + demolitionEmissions, demolitionEmissions >= 880 && demolitionEmissions <= 1120);
    }

    /**
     * Tests the demolition waste for the scenario.
     * Calculates the average demolition waste over 1500 iterations
     * and asserts that it is between 1,800 and 2,200 inclusive.
     */
    @Test
    public void testComputeDemolitionWaste() {
        double sum = 0;
        for (int i = 0; i < 1500; i++) {
            sum = sum + scenario.computeDemolitionWaste();
        }
        int demolitionWaste = (int) (sum / 1500) / 50;
        assertTrue("The demolition waste per resident should be between 1.800 and 2.200. " + demolitionWaste, demolitionWaste >= 1800 && demolitionWaste <= 2200);
    }

    /**
     * Tests the initial resident satisfaction in the scenario.
     * Calculates the average initial resident satisfaction over 1500 iterations
     * and asserts that it is between 80 and 90 inclusive.
     */
    @Test
    public void testComputeInitialResidentSatisfaction() {
        double sum = 0;
        for (int i = 0; i < 1500; i++) {
            sum = sum + scenario.computeInitialResidentSatisfaction();
        }
        int initialSatisfaction = (int) (sum / 1500);
        assertTrue("The initial resident satisfaction should be between 80 and 90." + initialSatisfaction, initialSatisfaction >= 80 && initialSatisfaction <= 90);
    }

    /**
     * Tests the average satisfaction decline per year for the scenario.
     * Calculates the average decline in resident satisfaction over 1500 iterations
     * and asserts that it is between 1 and 3 inclusive.
     */
    @Test
    public void testComputeAverageSatisfactionDeclinePerYear() {
        double sum = 0;
        for (int i = 0; i < 1500; i++) {
            sum = sum + scenario.computeAverageSatisfactionDeclinePerYear();
        }
        int satisfactionDecline = (int) (sum / 1500);
        assertTrue("The average decrease in satisfaction per year should be between 1 and 3. " + satisfactionDecline, satisfactionDecline >= 1 && satisfactionDecline <= 3);
    }
}
