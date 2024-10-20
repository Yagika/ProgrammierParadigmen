import src.main.java.scenarios.HighQualityScenario;
import src.main.java.scenarios.MinimalScenario;
import src.main.java.scenarios.EcologicalScenario;
import src.main.java.scenarios.Scenario;
import src.main.java.simulation.Simulation;


/**
 * Arbeitsteilung
 *  Grundstruktur: Moritz, Yana und Larissa
 *  Scenarios:
 *      HighQuality: Larissa
 *      Minimal: Larissa
 *      Ecological: Larissa
 *  ScenarioTests:
 *      HighQuality: Yana
 *      Minimal: Larissa
 *      Ecological: Yana
 *  Simulation: Moritz
 *  SimulationTest: Moritz
 *  Statistics: Moritz und Larissa
 *  statisticsTest: Larissa
 *  Kommentare: Yana
 */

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
