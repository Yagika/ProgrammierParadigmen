package test.java.scenarios;

import org.junit.Test;
import org.junit.jupiter.api.BeforeEach;
import src.main.java.scenarios.MinimalScenario;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;


/**
 * Test class for the MinimalScenario class.
 */
public class MinimalScenarioTest {

    MinimalScenario scenario = new MinimalScenario();

    @BeforeEach()
    public void setUp() {
        scenario.initiate();
    }

    @Test
    public void testGetName() {
        assertEquals("Der Szenarioname sollte 'Minimal-Scenario' sein.", "Minimal-Scenario", scenario.getName());
    }

    @Test
    public void testGetNumberOfResidents() {
        int residents = scenario.getNumberOfResidents();
        assertTrue("Die Anzahl der Bewohner sollte zwischen 40 und 60 liegen. "+ residents, residents >= 40 && residents <= 60);
    }

    @Test
    public void testGetConstructionCosts() {
        int costs = scenario.getConstructionCosts();
        assertTrue("Die Baukosten sollten zwischen 4.500.000 und 5.500.000 liegen. "+costs, costs >= 4500000 && costs <= 5500000);
    }

    @Test
    public void testGetConstructionEmissions() {
        int emissions = scenario.getConstructionEmissions();
        assertTrue("Die Bauemissionen sollten zwischen 8.000 und 12.000 liegen. "+ emissions, emissions >= 8000 && emissions <= 12000);
    }

    @Test
    public void testGetRenovationCosts() {
        int renovationCosts = scenario.getRenovationCosts();
        assertTrue("Die Renovierungskosten sollten zwischen 825.000 und 975.000 liegen. " + renovationCosts, renovationCosts >= 825000 && renovationCosts <= 975000);
    }

    @Test
    public void testGetRenovationEmissions() {
        int renovationEmissions = scenario.getRenovationEmissions();
        assertTrue("Die Renovierungsemissionen sollten zwischen 100.000 und 140.000 liegen. " + renovationEmissions, renovationEmissions >= 100000 && renovationEmissions <= 140000);
    }

    @Test
    public void testGetSatisfactionIncrease() {
        int satisfactionIncrease = scenario.getSatisfactionIncrease();
        assertTrue("Die Zufriedenheitssteigerung sollte zwischen 12 und 18 liegen. " + satisfactionIncrease, satisfactionIncrease >= 12 && satisfactionIncrease <= 18);
    }


    @Test
    public void testGetRenovationWaste() {
        int renovationWaste = scenario.getRenovationWaste();
        assertTrue( "Der Renovierungsabfall sollte zwischen 1.300.000 und 1.700.000 liegen. " + renovationWaste, renovationWaste >= 1300000 && renovationWaste <= 1700000);
    }

    @Test
    public void testGetOperatingEmissions() {
        int operatingEmissions = scenario.getOperatingEmissions();
        assertTrue( "Die Betriebsemissionen sollten zwischen 60.000 und 80.000 liegen. "+ operatingEmissions,operatingEmissions >= 60000 && operatingEmissions <= 80000);
    }

    @Test
    public void testGetOperatingCosts() {
        int operatingCosts = scenario.getOperatingCosts();
        assertTrue("Die Betriebskosten sollten zwischen 100.000 und 130.000 liegen. "+ operatingCosts, operatingCosts >= 100000 && operatingCosts <= 130000);
    }

    @Test
    public void testGetLifetime() {
        int lifetime = scenario.getLifetime();
        assertTrue( "Die Lebensdauer des Gebäudes sollte zwischen 45 und 55 Jahren liegen. "+ lifetime, lifetime >= 45 && lifetime <= 55);
    }

    @Test
    public void testGetDemolitionCosts() {
        int demolitionCosts = scenario.getDemolitionCosts();
        assertTrue( "Die Abrisskosten sollten zwischen 900.000 und 1.100.000 liegen. "+ demolitionCosts, demolitionCosts >= 900000 && demolitionCosts <= 1100000);
    }

    @Test
    public void testGetDemolitionEmissions() {
        int demolitionEmissions = scenario.getDemolitionEmissions();
        assertTrue( "Die Abrissemissionen sollten zwischen 180.000 und 220.000 liegen. " +demolitionEmissions, demolitionEmissions >= 180000 && demolitionEmissions <= 220000);
    }

    @Test
    public void testGetDemolitionWaste() {
        int demolitionWaste = scenario.getDemolitionWaste();
        assertTrue( "Der Abrissabfall sollte zwischen 3.700.000 und 4.300.000 liegen. " +demolitionWaste, demolitionWaste >= 3700000 && demolitionWaste <= 4300000);
    }

    @Test
    public void testGetInitialResidentSatisfaction() {
        int initialSatisfaction = scenario.getInitialResidentSatisfaction();
        assertTrue( "Die anfängliche Bewohnerzufriedenheit sollte zwischen 60 und 70 liegen. "+ initialSatisfaction, initialSatisfaction >= 60 && initialSatisfaction <= 70);
    }

    @Test
    public void testGetAverageSatisfactionDeclinePerYear() {
        int satisfactionDecline = scenario.getAverageSatisfactionDeclinePerYear();
        assertTrue( "Der durchschnittliche Zufriedenheitsrückgang pro Jahr sollte zwischen 2 und 4 liegen. "+satisfactionDecline, satisfactionDecline >= 2 && satisfactionDecline <= 4);
    }
}
