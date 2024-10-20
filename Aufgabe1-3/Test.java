import src.main.java.scenarios.HighQualityScenario;
import src.main.java.simulation.Simulation;
import test.java.scenarios.ScenarioTest;
import test.java.simulation.SimulationTest;

public class Test {
    public static void main(String[] args) {
        ScenarioTest scenarioTest = new ScenarioTest();
        scenarioTest.testExecuteForEachScenario();


        SimulationTest simulationTest = new SimulationTest();
        simulationTest.testRun();
    }
}
