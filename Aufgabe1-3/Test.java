import src.main.java.scenarios.HighQualityScenario;
import src.main.java.simulation.Simulation;

public class Test {
    public static void main(String[] args) {
        Simulation simulation = new Simulation();
        HighQualityScenario highQualityScenario = new HighQualityScenario();

        simulation.run(highQualityScenario);
    }
}
