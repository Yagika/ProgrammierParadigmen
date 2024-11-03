package test.java.scenarios;

import org.junit.Test;
import org.junit.jupiter.api.BeforeEach;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import src.main.java.scenarios.BuildScenario;
import src.main.java.scenarios.DynamicScenario;



/**
 * This class is designed to test the functionality of the MinimalScenario class.
 * It includes various test cases to verify the correctness of scenario properties.
 */
public class MinimalScenarioTest {

    DynamicScenario scenario = (DynamicScenario) BuildScenario.createScenario("Minimal-Scenario");

    /**
     * Initializes the scenario before each test.
     * This method is executed before each test case to set up the environment.
     */
    @BeforeEach()
    public void setUp() {
        scenario.initiate();
    }

    /**
     * Tests the name of the scenario.
     * Asserts that the name returned by the scenario is "Minimal-Scenario".
     */
    @Test
    public void testGetName() {
        assertEquals("The scenario name should be 'Minimal-Scenario'.", "Minimal-Scenario", scenario.getName());
    }

    /**
     * Tests the number of residents in the scenario.
     * Calculates the average number of residents over 1500 iterations
     * and asserts that the average is between 40 and 60 inclusive.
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
     * Tests the construction costs per inhabitant.
     * Calculates the average construction costs over 1500 iterations
     * and asserts that the average is between 99,350 and 100,650 inclusive.
     */
    @Test
    public void testComputeConstructionCosts() {
        double sum = 0;
        for (int i = 0; i < 1500; i++) {
            sum = sum + scenario.computeConstructionCosts();
        }
        int costs = (int) (sum / 1500) / 50;
        assertTrue("The construction costs per inhabitant were to be between 99,350 and 100,650. " + costs, costs >= 99350 && costs <= 100650);
    }

    /**
     * Tests the construction emissions per inhabitant.
     * Calculates the average emissions over 1500 iterations and asserts that
     * it is between 185 and 215 inclusive.
     */
    @Test
    public void testComputeConstructionEmissions() {

        double sum = 0;
        for (int i = 0; i < 1500; i++) {
            sum = sum + scenario.computeConstructionEmissions();
        }
        int emissions = (int) (sum / 1500) / 50;
        assertTrue("The construction emissions per inhabitant should be between 185 and 215. " + emissions, emissions >= 185 && emissions <= 215);
    }

    /**
     * Tests the renovation costs per inhabitant.
     * Calculates the average renovation costs over 1500 iterations and asserts that
     * it is between 16,000 and 19,000 inclusive.
     */
    @Test
    public void testComputeRenovationCosts() {
        double sum = 0;
        for (int i = 0; i < 1500; i++) {
            sum = sum + scenario.computeRenovationCosts();
        }
        int renovationCosts = (int) (sum / 1500) / 50;
        assertTrue("The renovation costs per inhabitant should be between 16.000 and 19.000. " + renovationCosts, renovationCosts >= 16000 && renovationCosts <= 19000);
    }

    /**
     * Tests the renovation emissions per inhabitant.
     * Calculates the average renovation emissions over 1500 iterations and asserts that
     * it is between 2,750 and 3,250 inclusive.
     */
    @Test
    public void testComputeRenovationEmissions() {
        double sum = 0;
        for (int i = 0; i < 1500; i++) {
            sum = sum + scenario.computeRenovationEmissions();
        }
        int renovationEmissions = (int) (sum / 1500) / 50;
        assertTrue("Renovation emissions per inhabitant should be between 2,750 and 3,250. " + renovationEmissions, renovationEmissions >= 2750 && renovationEmissions <= 3250);
    }

    /**
     * Tests the increase in resident satisfaction.
     * Calculates the average satisfaction increase over 1500 iterations and asserts that
     * it is between 12 and 18 inclusive.
     */
    @Test
    public void testComputeSatisfactionIncrease() {
        double sum = 0;
        for (int i = 0; i < 1500; i++) {
            sum = sum + scenario.computeSatisfactionIncrease();
        }
        int satisfactionIncrease = (int) (sum / 1500);
        assertTrue("The increase in satisfaction should be between 12 and 18. " + satisfactionIncrease, satisfactionIncrease >= 12 && satisfactionIncrease <= 18);
    }


    /**
     * Tests the renovation waste per inhabitant.
     * Calculates the average renovation waste over 1500 iterations and asserts that
     * it is between 130 and 170 inclusive.
     */
    @Test
    public void testComputeRenovationWaste() {
        double sum = 0;
        for (int i = 0; i < 1500; i++) {
            sum = sum + scenario.computeRenovationWaste();
        }
        int renovationWaste = (int) (sum / 1500) / 50;
        assertTrue("The renovation waste per resident should be between 130 and 170. " + renovationWaste, renovationWaste >= 130 && renovationWaste <= 170);
    }

    /**
     * Tests the operating emissions per inhabitant.
     * Calculates the average operating emissions over 1500 iterations and asserts that
     * it is between 1,100 and 1,300 inclusive.
     */
    @Test
    public void testComputeOperatingEmissions() {
        double sum = 0;
        for (int i = 0; i < 1500; i++) {
            sum = sum + scenario.computeOperatingEmissions();
        }
        int operatingEmissions = (int) (sum / 1500) / 50;
        assertTrue("Operating emissions per inhabitant should be between 1,100 and 1,300. " + operatingEmissions, operatingEmissions >= 1100 && operatingEmissions <= 1300);
    }

    /**
     * Tests the operating costs per inhabitant.
     * Calculates the average operating costs over 1500 iterations and asserts that
     * it is between 2,300 and 2,700 inclusive.
     */
    @Test
    public void testComputeOperatingCosts() {
        double sum = 0;
        for (int i = 0; i < 1500; i++) {
            sum = sum + scenario.computeOperatingCosts();
        }
        int operatingCosts = (int) (sum / 1500) / 50;
        assertTrue("The operating costs per inhabitant should be between 2,300 and 2,700. " + operatingCosts, operatingCosts >= 2300 && operatingCosts <= 2700);
    }

    /**
     * Tests the lifetime of the building.
     * Calculates the average lifetime over 1500 iterations and asserts that
     * it is between 45 and 55 years inclusive.
     */
    @Test
    public void testComputeLifetime() {
        double sum = 0;
        for (int i = 0; i < 1500; i++) {
            sum = sum + scenario.computeLifetime();
        }
        int lifetime = (int) sum / 1500;
        assertTrue("The lifespan of the building should be between 45 and 55 years. " + lifetime, lifetime >= 45 && lifetime <= 55);
    }

    /**
     * Tests the demolition costs per resident.
     * Calculates the average demolition costs over 1500 iterations and asserts that
     * it is between 9,000 and 11,000 inclusive.
     */
    @Test
    public void testComputeDemolitionCosts() {
        double sum = 0;
        for (int i = 0; i < 1500; i++) {
            sum = sum + scenario.computeDemolitionCosts();
        }
        int demolitionCosts = (int) (sum / 1500) / 50;
        assertTrue("The demolition costs per resident should be between 9,000 and 11,000. " + demolitionCosts, demolitionCosts >= 9000 && demolitionCosts <= 11000);
    }

    /**
     * Tests the demolition emissions per resident.
     * Calculates the average demolition emissions over 1500 iterations and asserts that
     * it is between 1,800 and 2,200 inclusive.
     */
    @Test
    public void testComputeDemolitionEmissions() {
        double sum = 0;
        for (int i = 0; i < 1500; i++) {
            sum = sum + scenario.computeDemolitionEmissions();
        }
        int demolitionEmissions = (int) (sum / 1500) / 50;
        assertTrue("Demolition emissions per resident should be between 1.800 and 2.200. " + demolitionEmissions, demolitionEmissions >= 1800 && demolitionEmissions <= 2200);
    }

    /**
     * Tests the demolition waste generated per resident.
     * This method calculates the average demolition waste over 1500 iterations
     * and asserts that the average is between 3,700 and 4,300 inclusive.
     */
    @Test
    public void testComputeDemolitionWaste() {
        double sum = 0;
        for (int i = 0; i < 1500; i++) {
            sum = sum + scenario.computeDemolitionWaste();
        }
        int demolitionWaste = (int) (sum / 1500) / 50;
        assertTrue("The demolition waste per resident should be between 3,700 and 4,300. " + demolitionWaste, demolitionWaste >= 3700 && demolitionWaste <= 4300);
    }

    /**
     * Tests the initial resident satisfaction.
     * This method calculates the average initial satisfaction over 1500 iterations
     * and asserts that it is between 60 and 70 inclusive.
     */
    @Test
    public void testComputeInitialResidentSatisfaction() {
        double sum = 0;
        for (int i = 0; i < 1500; i++) {
            sum = sum + scenario.computeInitialResidentSatisfaction();
        }
        int initialSatisfaction = (int) (sum / 1500);
        assertTrue("The initial resident satisfaction should be between 60 and 70." + initialSatisfaction, initialSatisfaction >= 60 && initialSatisfaction <= 70);
    }

    /**
     * Tests the average decline in resident satisfaction per year.
     * This method calculates the average satisfaction decline over 1500 iterations
     * and asserts that it is between 2 and 4 inclusive.
     */
    @Test
    public void testComputeAverageSatisfactionDeclinePerYear() {
        double sum = 0;
        for (int i = 0; i < 1500; i++) {
            sum = sum + scenario.computeAverageSatisfactionDeclinePerYear();
        }
        int satisfactionDecline = (int) (sum / 1500);
        assertTrue("The average decrease in satisfaction per year should be between 2 and 4. " + satisfactionDecline, satisfactionDecline >= 2 && satisfactionDecline <= 4);
    }
}
