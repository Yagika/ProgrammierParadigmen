package test.java.scenarios;


import org.junit.Test;
import src.main.java.scenarios.EcologicalScenario;

import src.main.java.scenarios.Scenario;

import static org.junit.Assert.*;

public class EcologicalScenarioTest {
    @Test
    public void testEcologicalScenario() {
        EcologicalScenario scenario = new EcologicalScenario();
        scenario.initiate();
        assertTrue(scenario.getNumberOfResidents() >= 40 && scenario.getNumberOfResidents() <= 60);
        int constructionCosts = scenario.getConstructionCosts();
        assertTrue(constructionCosts >= 124350 && constructionCosts <= 125650);



    }
}
