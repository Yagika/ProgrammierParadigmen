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
        double sum = 0;
        for (int i = 0; i < 1500; i++) {
            sum = sum + scenario.getConstructionCosts();
        }
        int costs = (int) (sum /1500)/ 50;
        assertTrue("Die Baukosten pro Bewohner sollte zwischen 99.350 und 100.650 liegen. "+costs, costs >= 99350 && costs <= 100650);
    }

    @Test
    public void testGetConstructionEmissions() {

        double sum = 0;
        for (int i = 0; i < 1500; i++) {
            sum = sum + scenario.getConstructionEmissions();
        }
        int emissions = (int) (sum /1500)/ 50;
        assertTrue("Die Bauemissionen pro Bewohner sollten zwischen 185 und 215 liegen. "+ emissions, emissions >= 185 && emissions <= 215);
    }

    @Test
    public void testGetRenovationCosts() {
        double sum = 0;
        for (int i = 0; i < 1500; i++) {
            sum = sum + scenario.getRenovationCosts();
        }
        int renovationCosts = (int) (sum /1500)/ 50;
        assertTrue("Die Renovierungskosten pro Einwohner sollten zwischen 16.000 und 19.000 liegen. " + renovationCosts, renovationCosts >= 16000 && renovationCosts <= 19000);
    }

    @Test
    public void testGetRenovationEmissions() {
        double sum = 0;
        for (int i = 0; i < 1500; i++) {
            sum = sum + scenario.getRenovationEmissions();
        }
        int renovationEmissions = (int) (sum /1500)/ 50;
        assertTrue("Die Renovierungsemissionen pro Einwohner sollten zwischen 2.750 und 3.250 liegen. " + renovationEmissions, renovationEmissions >= 2750 && renovationEmissions <= 3250);
    }

    @Test
    public void testGetSatisfactionIncrease() {
        double sum = 0;
        for (int i = 0; i < 1500; i++) {
            sum = sum + scenario.getSatisfactionIncrease();
        }
        int satisfactionIncrease = (int) (sum /1500);
        assertTrue("Die Zufriedenheitssteigerung sollte zwischen 12 und 18 liegen. " + satisfactionIncrease, satisfactionIncrease >= 12 && satisfactionIncrease <= 18);
    }


    @Test
    public void testGetRenovationWaste() {
        double sum = 0;
        for (int i = 0; i < 1500; i++) {
            sum = sum + scenario.getRenovationWaste();
        }
        int renovationWaste = (int) (sum /1500)/ 50;
        assertTrue( "Der Renovierungsabfall pro Bewohner  sollte zwischen 130 und 170 liegen. " + renovationWaste, renovationWaste >= 130 && renovationWaste <= 170);
    }

    @Test
    public void testGetOperatingEmissions() {
        double sum = 0;
        for (int i = 0; i < 1500; i++) {
            sum = sum + scenario.getOperatingEmissions();
        }
        int operatingEmissions = (int) (sum /1500)/ 50;
        assertTrue( "Die Betriebsemissionen pro Bewohner sollten zwischen 1.100 und 1.300 liegen. "+ operatingEmissions,operatingEmissions >= 1100 && operatingEmissions <= 1300);
    }

    @Test
    public void testGetOperatingCosts() {
        double sum = 0;
        for (int i = 0; i < 1500; i++) {
            sum = sum + scenario.getOperatingCosts();
        }
        int operatingCosts = (int) (sum /1500)/ 50;
        assertTrue("Die Betriebskosten pro Bewohner  sollten zwischen 2.300 und 2.700 liegen. "+ operatingCosts, operatingCosts >= 2300 && operatingCosts <= 2700);
    }

    @Test
    public void testGetLifetime() {
        double sum = 0;
        for (int i = 0; i < 1500; i++) {
            sum = sum + scenario.getLifetime();
        }
        int lifetime = (int) sum/1500;
        assertTrue( "Die Lebensdauer des Gebäudes sollte zwischen 45 und 55 Jahren liegen. "+ lifetime, lifetime >= 45 && lifetime <= 55);
    }

    @Test
    public void testGetDemolitionCosts() {
        double sum = 0;
        for (int i = 0; i < 1500; i++) {
            sum = sum + scenario.getDemolitionCosts();
        }
        int demolitionCosts = (int) (sum /1500)/ 50;
        assertTrue( "Die Abrisskosten pro Bewohner sollten zwischen 9.000 und 11.000 liegen. "+ demolitionCosts, demolitionCosts >= 9000 && demolitionCosts <= 11000);
    }

    @Test
    public void testGetDemolitionEmissions() {
        double sum = 0;
        for (int i = 0; i < 1500; i++) {
            sum = sum + scenario.getDemolitionEmissions();
        }
        int demolitionEmissions = (int) (sum /1500)/ 50;
        assertTrue( "Die Abrissemissionen pro Bewohner sollten zwischen 1.800 und 2.200 liegen. " +demolitionEmissions, demolitionEmissions >= 1800 && demolitionEmissions <= 2200);
    }

    @Test
    public void testGetDemolitionWaste() {
        double sum = 0;
        for (int i = 0; i < 1500; i++) {
            sum = sum + scenario.getDemolitionWaste();
        }
        int demolitionWaste = (int) (sum /1500)/ 50;
        assertTrue( "Der Abrissabfall pro Bewohner sollte zwischen 3.700 und 4.300 liegen. " +demolitionWaste, demolitionWaste >= 3700 && demolitionWaste <= 4300);
    }

    @Test
    public void testGetInitialResidentSatisfaction() {
        double sum = 0;
        for (int i = 0; i < 1500; i++) {
            sum = sum + scenario.getInitialResidentSatisfaction();
        }
        int initialSatisfaction = (int) (sum /1500);
        assertTrue( "Die anfängliche Bewohnerzufriedenheit sollte zwischen 60 und 70 liegen. "+ initialSatisfaction, initialSatisfaction >= 60 && initialSatisfaction <= 70);
    }

    @Test
    public void testGetAverageSatisfactionDeclinePerYear() {
        double sum = 0;
        for (int i = 0; i < 1500; i++) {
            sum = sum + scenario.getAverageSatisfactionDeclinePerYear();
        }
        int satisfactionDecline = (int) (sum /1500);
        assertTrue( "Der durchschnittliche Zufriedenheitsrückgang pro Jahr sollte zwischen 2 und 4 liegen. "+satisfactionDecline, satisfactionDecline >= 2 && satisfactionDecline <= 4);
    }
}
