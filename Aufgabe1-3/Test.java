import src.main.java.scenarios.HighQualityScenario;
import src.main.java.scenarios.MinimalScenario;
import src.main.java.scenarios.EcologicalScenario;
import src.main.java.scenarios.Scenario;
import src.main.java.simulation.Simulation;

public class Test {
    public static void main(String[] args) {
        //Startet die Simulationen.
        for (int i = 0; i < 15; i++) {
            Simulation simulation = new Simulation();
            //Simulating a Minimal Scenario
            Scenario MinimalScenario = new MinimalScenario();
            simulation.run(MinimalScenario);

            //Simulating a Ecological Scenario
            Scenario EcologicalScenario = new EcologicalScenario();
            simulation.run(EcologicalScenario);

            //Simulating a High Quality Scenario
            Scenario HighQualityScenario = new HighQualityScenario();
            simulation.run(HighQualityScenario);
        }
    }
}
