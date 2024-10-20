package test.java.scenarios;



import org.junit.Test;
import src.main.java.scenarios.EcologicalScenario;
import src.main.java.scenarios.HighQualityScenario;
import src.main.java.scenarios.MinimalScenario;
import src.main.java.scenarios.Scenario;

public class ScenarioTest {
    @Test
    public void testExecuteForEachScenario() {
        EcologicalScenarioTest ecologicalScenarioTest = new EcologicalScenarioTest();
        ecologicalScenarioTest.testEcologicalScenario();

        MinimalScenarioTest minimalScenarioTest = new MinimalScenarioTest();
        minimalScenarioTest.testMinimalScenario();

        HighQualityScenarioTest highQualityScenarioTest = new HighQualityScenarioTest();
        highQualityScenarioTest.testHighQualityScenario();


    }


}
