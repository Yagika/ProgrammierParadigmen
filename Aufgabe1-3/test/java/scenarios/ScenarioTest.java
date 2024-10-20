package test.java.scenarios;

//import org.junit.jupiter.api.Test;
//import static org.junit.jupiter.api.Assertions.*;

import src.main.java.scenarios.EcologicalScenario;
import src.main.java.scenarios.HighQualityScenario;
import src.main.java.scenarios.MinimalScenario;
import src.main.java.scenarios.Scenario;

public class ScenarioTest {
    //@Test
    public void testExecuteForEachScenario() {
        HighQualityScenario highQualityScenario = new HighQualityScenario();
        EcologicalScenario ecologicalScenario = new EcologicalScenario();
        MinimalScenario minimalScenario = new MinimalScenario();



        EcologicalScenarioTest ecologicalScenarioTest = new EcologicalScenarioTest();
        ecologicalScenarioTest.testEcologicalScenario(ecologicalScenario);

        MinimalScenarioTest minimalScenarioTest = new MinimalScenarioTest();
        minimalScenarioTest.testMinimalScenario(minimalScenario);

        HighQualityScenarioTest highQualityScenarioTest = new HighQualityScenarioTest();
        highQualityScenarioTest.testHighQualityScenario(highQualityScenario);


    }


}
