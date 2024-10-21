import src.main.java.scenarios.HighQualityScenario;
import src.main.java.scenarios.MinimalScenario;
import src.main.java.scenarios.EcologicalScenario;
import src.main.java.scenarios.Scenario;
import src.main.java.simulation.Simulation;
import src.main.java.statistics.Statistics;


/**
 * Arbeitsteilung
 * Je Arbeitspaket ist der Hauptverantwortliche genannt. Die anderen Gruppenmitglieder haben den Hauptverantwortlichen unterstützt.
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
        int simulationen = 15;
        Statistics statistics = new Statistics();
        Simulation simulation = new Simulation(statistics);
        Scenario MinimalScenario = new MinimalScenario();
            //Simulating Minimal Scenario
        simulation.runSimulation(MinimalScenario, simulationen);

            //Simulating Ecological Scenario
        Scenario EcologicalScenario = new EcologicalScenario();
        simulation.runSimulation(EcologicalScenario, simulationen);

            //Simulating High Quality Scenario
        Scenario HighQualityScenario = new HighQualityScenario();
        simulation.runSimulation(HighQualityScenario, simulationen);

    }
}
