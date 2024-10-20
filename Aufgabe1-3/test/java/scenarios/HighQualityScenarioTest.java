package test.java.scenarios;

import org.junit.Test;
import org.junit.jupiter.api.BeforeEach;
import src.main.java.scenarios.HighQualityScenario;


import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

/**
 * This class is designed to test the functionality of the HighQualityScenario class.
 */
public class HighQualityScenarioTest {
    HighQualityScenario scenario = new HighQualityScenario();

    @BeforeEach()
    public void setUp() {
        scenario.initiate();
    }

    @Test
    public void testGetName() {
        assertEquals("The scenario name should be 'High-Quality-Scenario'.", "High-Quality-Scenario", scenario.getName());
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
        assertTrue("The construction costs per inhabitant were to be between 149,350 and 150,650. " + costs, costs >= 149350 && costs <= 150650);
    }

    @Test
    public void testGetConstructionEmissions() {

        double sum = 0;
        for (int i = 0; i < 1500; i++) {
            sum = sum + scenario.getConstructionEmissions();
        }
        int emissions = (int) (sum / 1500) / 50;
        assertTrue("The construction emissions per inhabitant should be between 95 and 105. " + emissions, emissions >= 95 && emissions <= 105);
    }

    @Test
    public void testGetRenovationCosts() {
        double sum = 0;
        for (int i = 0; i < 1500; i++) {
            sum = sum + scenario.getRenovationCosts();
        }
        int renovationCosts = (int) (sum / 1500) / 50;
        assertTrue("The renovation costs per inhabitant should be between 27.000 and 33.000. " + renovationCosts, renovationCosts >= 27000 && renovationCosts <= 33000);
    }

    @Test
    public void testGetRenovationEmissions() {
        double sum = 0;
        for (int i = 0; i < 1500; i++) {
            sum = sum + scenario.getRenovationEmissions();
        }
        int renovationEmissions = (int) (sum / 1500) / 50;
        assertTrue("Renovation emissions per inhabitant should be between 1.350 and 1.650. " + renovationEmissions, renovationEmissions >= 1350 && renovationEmissions <= 1650);
    }

    @Test
    public void testGetSatisfactionIncrease() {
        double sum = 0;
        for (int i = 0; i < 1500; i++) {
            sum = sum + scenario.getSatisfactionIncrease();
        }
        int satisfactionIncrease = (int) (sum / 1500);
        assertTrue("The increase in satisfaction should be between 20 and 25. " + satisfactionIncrease, satisfactionIncrease >= 20 && satisfactionIncrease <= 25);
    }


    @Test
    public void testGetRenovationWaste() {
        double sum = 0;
        for (int i = 0; i < 1500; i++) {
            sum = sum + scenario.getRenovationWaste();
        }
        int renovationWaste = (int) (sum / 1500) / 50;
        assertTrue("The renovation waste per resident should be between 85 and 115. " + renovationWaste, renovationWaste >= 85 && renovationWaste <= 115);
    }

    @Test
    public void testGetOperatingEmissions() {
        double sum = 0;
        for (int i = 0; i < 1500; i++) {
            sum = sum + scenario.getOperatingEmissions();
        }
        int operatingEmissions = (int) (sum / 1500) / 50;
        assertTrue("Operating emissions per inhabitant should be between 650 and 750. " + operatingEmissions, operatingEmissions >= 650 && operatingEmissions <= 750);
    }

    @Test
    public void testGetOperatingCosts() {
        double sum = 0;
        for (int i = 0; i < 1500; i++) {
            sum = sum + scenario.getOperatingCosts();
        }
        int operatingCosts = (int) (sum / 1500) / 50;
        assertTrue("The operating costs per inhabitant should be between 1.600 and 2.000. " + operatingCosts, operatingCosts >= 1600 && operatingCosts <= 2000);
    }

    @Test
    public void testGetLifetime() {
        double sum = 0;
        for (int i = 0; i < 1500; i++) {
            sum = sum + scenario.getLifetime();
        }
        int lifetime = (int) sum / 1500;
        assertTrue("The lifespan of the building should be between 90 and 110 years. " + lifetime, lifetime >= 90 && lifetime <= 110);
    }

    @Test
    public void testGetDemolitionCosts() {
        double sum = 0;
        for (int i = 0; i < 1500; i++) {
            sum = sum + scenario.getDemolitionCosts();
        }
        int demolitionCosts = (int) (sum / 1500) / 50;
        assertTrue("The demolition costs per resident should be between 13.500 and 16.500. " + demolitionCosts, demolitionCosts >= 13500 && demolitionCosts <= 16500);
    }

    @Test
    public void testGetDemolitionEmissions() {
        double sum = 0;
        for (int i = 0; i < 1500; i++) {
            sum = sum + scenario.getDemolitionEmissions();
        }
        int demolitionEmissions = (int) (sum / 1500) / 50;
        assertTrue("Demolition emissions per resident should be between 880 and 1.120. " + demolitionEmissions, demolitionEmissions >= 880 && demolitionEmissions <= 1120);
    }

    @Test
    public void testGetDemolitionWaste() {
        double sum = 0;
        for (int i = 0; i < 1500; i++) {
            sum = sum + scenario.getDemolitionWaste();
        }
        int demolitionWaste = (int) (sum / 1500) / 50;
        assertTrue("The demolition waste per resident should be between 1.800 and 2.200. " + demolitionWaste, demolitionWaste >= 1800 && demolitionWaste <= 2200);
    }

    @Test
    public void testGetInitialResidentSatisfaction() {
        double sum = 0;
        for (int i = 0; i < 1500; i++) {
            sum = sum + scenario.getInitialResidentSatisfaction();
        }
        int initialSatisfaction = (int) (sum / 1500);
        assertTrue("The initial resident satisfaction should be between 80 and 90." + initialSatisfaction, initialSatisfaction >= 80 && initialSatisfaction <= 90);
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
