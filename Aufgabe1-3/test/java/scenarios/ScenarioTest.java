package test.java.scenarios;

//import org.junit.jupiter.api.Test;
//import static org.junit.jupiter.api.Assertions.*;

import src.main.java.scenarios.HighQualityScenario;
import src.main.java.scenarios.Scenario;

public class ScenarioTest {
    //@Test
    public void testExecute() {
        Scenario scenario = new HighQualityScenario();
        scenario.execute();
        //assertTrue(true); // Platzhalter für echte Assertions
    }
}
