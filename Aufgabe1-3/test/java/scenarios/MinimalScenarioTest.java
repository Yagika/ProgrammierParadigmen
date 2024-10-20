package test.java.scenarios;

import org.junit.Test;
import org.junit.jupiter.api.BeforeEach;
import src.main.java.scenarios.MinimalScenario;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;


/**
 * This class is designed to test the functionality of the MinimalScenario class.
 */
public class MinimalScenarioTest {

    MinimalScenario scenario = new MinimalScenario();

    @BeforeEach()
    public void setUp() {
        scenario.initiate();
    }

    @Test
    public void testGetName() {
        assertEquals("The scenario name should be 'Minimal-Scenario'.", "Minimal-Scenario", scenario.getName());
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
        assertTrue("The construction costs per inhabitant were to be between 99,350 and 100,650. " + costs, costs >= 99350 && costs <= 100650);
    }

    @Test
    public void testGetConstructionEmissions() {

        double sum = 0;
        for (int i = 0; i < 1500; i++) {
            sum = sum + scenario.getConstructionEmissions();
        }
        int emissions = (int) (sum / 1500) / 50;
        assertTrue("The construction emissions per inhabitant should be between 185 and 215. " + emissions, emissions >= 185 && emissions <= 215);
    }

    @Test
    public void testGetRenovationCosts() {
        double sum = 0;
        for (int i = 0; i < 1500; i++) {
            sum = sum + scenario.getRenovationCosts();
        }
        int renovationCosts = (int) (sum / 1500) / 50;
        assertTrue("The renovation costs per inhabitant should be between 16.000 and 19.000. " + renovationCosts, renovationCosts >= 16000 && renovationCosts <= 19000);
    }

    @Test
    public void testGetRenovationEmissions() {
        double sum = 0;
        for (int i = 0; i < 1500; i++) {
            sum = sum + scenario.getRenovationEmissions();
        }
        int renovationEmissions = (int) (sum / 1500) / 50;
        assertTrue("Renovation emissions per inhabitant should be between 2,750 and 3,250. " + renovationEmissions, renovationEmissions >= 2750 && renovationEmissions <= 3250);
    }

    @Test
    public void testGetSatisfactionIncrease() {
        double sum = 0;
        for (int i = 0; i < 1500; i++) {
            sum = sum + scenario.getSatisfactionIncrease();
        }
        int satisfactionIncrease = (int) (sum / 1500);
        assertTrue("The increase in satisfaction should be between 12 and 18. " + satisfactionIncrease, satisfactionIncrease >= 12 && satisfactionIncrease <= 18);
    }


    @Test
    public void testGetRenovationWaste() {
        double sum = 0;
        for (int i = 0; i < 1500; i++) {
            sum = sum + scenario.getRenovationWaste();
        }
        int renovationWaste = (int) (sum / 1500) / 50;
        assertTrue("The renovation waste per resident should be between 130 and 170. " + renovationWaste, renovationWaste >= 130 && renovationWaste <= 170);
    }

    @Test
    public void testGetOperatingEmissions() {
        double sum = 0;
        for (int i = 0; i < 1500; i++) {
            sum = sum + scenario.getOperatingEmissions();
        }
        int operatingEmissions = (int) (sum / 1500) / 50;
        assertTrue("Operating emissions per inhabitant should be between 1,100 and 1,300. " + operatingEmissions, operatingEmissions >= 1100 && operatingEmissions <= 1300);
    }

    @Test
    public void testGetOperatingCosts() {
        double sum = 0;
        for (int i = 0; i < 1500; i++) {
            sum = sum + scenario.getOperatingCosts();
        }
        int operatingCosts = (int) (sum / 1500) / 50;
        assertTrue("The operating costs per inhabitant should be between 2,300 and 2,700. " + operatingCosts, operatingCosts >= 2300 && operatingCosts <= 2700);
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
        assertTrue("The demolition costs per resident should be between 9,000 and 11,000. " + demolitionCosts, demolitionCosts >= 9000 && demolitionCosts <= 11000);
    }

    @Test
    public void testGetDemolitionEmissions() {
        double sum = 0;
        for (int i = 0; i < 1500; i++) {
            sum = sum + scenario.getDemolitionEmissions();
        }
        int demolitionEmissions = (int) (sum / 1500) / 50;
        assertTrue("Demolition emissions per resident should be between 1.800 and 2.200. " + demolitionEmissions, demolitionEmissions >= 1800 && demolitionEmissions <= 2200);
    }

    @Test
    public void testGetDemolitionWaste() {
        double sum = 0;
        for (int i = 0; i < 1500; i++) {
            sum = sum + scenario.getDemolitionWaste();
        }
        int demolitionWaste = (int) (sum / 1500) / 50;
        assertTrue("The demolition waste per resident should be between 3,700 and 4,300. " + demolitionWaste, demolitionWaste >= 3700 && demolitionWaste <= 4300);
    }

    @Test
    public void testGetInitialResidentSatisfaction() {
        double sum = 0;
        for (int i = 0; i < 1500; i++) {
            sum = sum + scenario.getInitialResidentSatisfaction();
        }
        int initialSatisfaction = (int) (sum / 1500);
        assertTrue("The initial resident satisfaction should be between 60 and 70." + initialSatisfaction, initialSatisfaction >= 60 && initialSatisfaction <= 70);
    }

    @Test
    public void testGetAverageSatisfactionDeclinePerYear() {
        double sum = 0;
        for (int i = 0; i < 1500; i++) {
            sum = sum + scenario.getAverageSatisfactionDeclinePerYear();
        }
        int satisfactionDecline = (int) (sum / 1500);
        assertTrue("The average decrease in satisfaction per year should be between 2 and 4. " + satisfactionDecline, satisfactionDecline >= 2 && satisfactionDecline <= 4);
    }
}
