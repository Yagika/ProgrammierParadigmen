package test.java.scenarios;

import org.junit.Test;
import org.junit.jupiter.api.BeforeEach;
import src.main.java.scenarios.EcologicalScenario;
import src.main.java.scenarios.MinimalScenario;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

/**
 * This class is designed to test the functionality of the EcologicalScenario class.
 */
public class EcologicalScenarioTest {

    EcologicalScenario scenario = new EcologicalScenario();

    @BeforeEach()
    public void setUp() {
        scenario.initiate();
    }

    @Test
    public void testGetName() {
        assertEquals("The scenario name should be 'Ecological-Scenario'.", "Ecological-Scenario", scenario.getName());
    }

    @Test
    public void testGetNumberOfResidents() {

        int residents = scenario.getNumberOfResidents();
        assertTrue("The number of residents should be between 40 and 60. " + residents, residents >= 40 && residents <= 60);
    }

    @Test
    public void testGetConstructionCosts() {
        double sum = 0;
        for (int i = 0; i < 1500; i++) {
            sum = sum + scenario.getConstructionCosts();
        }
        int costs = (int) (sum / 1500) / 50;
        assertTrue("The construction costs per inhabitant were to be between 124.350 and 125.650. " + costs, costs >= 124350 && costs <= 125650);
    }

    @Test
    public void testGetConstructionEmissions() {

        double sum = 0;
        for (int i = 0; i < 1500; i++) {
            sum = sum + scenario.getConstructionEmissions();
        }
        int emissions = (int) (sum / 1500) / 50;
        assertTrue("The construction emissions per inhabitant should be between 20 and 220. " + emissions, emissions >= 20 && emissions <= 220);
    }

    @Test
    public void testGetRenovationCosts() {
        double sum = 0;
        for (int i = 0; i < 1500; i++) {
            sum = sum + scenario.getRenovationCosts();
        }
        int renovationCosts = (int) (sum / 1500) / 50;
        assertTrue("The renovation costs per inhabitant should be between 20.500 and 24.500. " + renovationCosts, renovationCosts >= 20500 && renovationCosts <= 24500);
    }

    @Test
    public void testGetRenovationEmissions() {
        double sum = 0;
        for (int i = 0; i < 1500; i++) {
            sum = sum + scenario.getRenovationEmissions();
        }
        int renovationEmissions = (int) (sum / 1500) / 50;
        assertTrue("Renovation emissions per inhabitant should be between 1.800 and 2.200. " + renovationEmissions, renovationEmissions >= 1800 && renovationEmissions <= 2200);
    }

    @Test
    public void testGetSatisfactionIncrease() {
        double sum = 0;
        for (int i = 0; i < 1500; i++) {
            sum = sum + scenario.getSatisfactionIncrease();
        }
        int satisfactionIncrease = (int) (sum / 1500);
        assertTrue("The increase in satisfaction should be between 16 and 24. " + satisfactionIncrease, satisfactionIncrease >= 16 && satisfactionIncrease <= 24);
    }


    @Test
    public void testGetRenovationWaste() {
        double sum = 0;
        for (int i = 0; i < 1500; i++) {
            sum = sum + scenario.getRenovationWaste();
        }
        int renovationWaste = (int) (sum / 1500) / 50;
        assertTrue("The renovation waste per resident should be between 65 and 95. " + renovationWaste, renovationWaste >= 65 && renovationWaste <= 95);
    }

    @Test
    public void testGetOperatingEmissions() {
        double sum = 0;
        for (int i = 0; i < 1500; i++) {
            sum = sum + scenario.getOperatingEmissions();
        }
        int operatingEmissions = (int) (sum / 1500) / 50;
        assertTrue("Operating emissions per inhabitant should be between 550 and 650. " + operatingEmissions, operatingEmissions >= 550 && operatingEmissions <= 650);
    }

    @Test
    public void testGetOperatingCosts() {
        double sum = 0;
        for (int i = 0; i < 1500; i++) {
            sum = sum + scenario.getOperatingCosts();
        }
        int operatingCosts = (int) (sum / 1500) / 50;
        assertTrue("The operating costs per inhabitant should be between 1.350 and 1.650. " + operatingCosts, operatingCosts >= 1350 && operatingCosts <= 1650);
    }

    @Test
    public void testGetLifetime() {
        double sum = 0;
        for (int i = 0; i < 1500; i++) {
            sum = sum + scenario.getLifetime();
        }
        int lifetime = (int) sum / 1500;
        assertTrue("The lifespan of the building should be between 45 and 55 years. " + lifetime, lifetime >= 45 && lifetime <= 55);
    }

    @Test
    public void testGetDemolitionCosts() {
        double sum = 0;
        for (int i = 0; i < 1500; i++) {
            sum = sum + scenario.getDemolitionCosts();
        }
        int demolitionCosts = (int) (sum / 1500) / 50;
        assertTrue("The demolition costs per resident should be between 10.800 and 13.200. " + demolitionCosts, demolitionCosts >= 10.800 && demolitionCosts <= 13200);
    }

    @Test
    public void testGetDemolitionEmissions() {
        double sum = 0;
        for (int i = 0; i < 1500; i++) {
            sum = sum + scenario.getDemolitionEmissions();
        }
        int demolitionEmissions = (int) (sum / 1500) / 50;
        assertTrue("Demolition emissions per resident should be between 1.050 and 1.350. " + demolitionEmissions, demolitionEmissions >= 1050 && demolitionEmissions <= 1350);
    }

    @Test
    public void testGetDemolitionWaste() {
        double sum = 0;
        for (int i = 0; i < 1500; i++) {
            sum = sum + scenario.getDemolitionWaste();
        }
        int demolitionWaste = (int) (sum / 1500) / 50;
        assertTrue("The demolition waste per resident should be between 2.250 and 2.750. " + demolitionWaste, demolitionWaste >= 2250 && demolitionWaste <= 2750);
    }

    @Test
    public void testGetInitialResidentSatisfaction() {
        double sum = 0;
        for (int i = 0; i < 1500; i++) {
            sum = sum + scenario.getInitialResidentSatisfaction();
        }
        int initialSatisfaction = (int) (sum / 1500);
        assertTrue("The initial resident satisfaction should be between 70 and 80." + initialSatisfaction, initialSatisfaction >= 70 && initialSatisfaction <= 80);
    }

    @Test
    public void testGetAverageSatisfactionDeclinePerYear() {
        double sum = 0;
        for (int i = 0; i < 1500; i++) {
            sum = sum + scenario.getAverageSatisfactionDeclinePerYear();
        }
        int satisfactionDecline = (int) (sum / 1500);
        assertTrue("The average decrease in satisfaction per year should be between 1 and 3. " + satisfactionDecline, satisfactionDecline >= 1 && satisfactionDecline <= 3);
    }
}