package test.java.scenarios;


import src.main.java.scenarios.EcologicalScenario;

//import org.junit.Assert;
//import org.junit.Test;
import src.main.java.scenarios.Scenario;

public class EcologicalScenarioTest {
    //@Test
    public void testEcologicalScenario(EcologicalScenario scenario) {
        scenario.initiate();
        //assertTrue(scenario.getNumberOfResidents() >= 40 && scenario.getNumberOfResidents() <= 60);
        int constructionCosts = scenario.getConstructionCosts();
        //assertTrue(constructionCosts >= 124350 && constructionCosts <= 125650);


    }
}
