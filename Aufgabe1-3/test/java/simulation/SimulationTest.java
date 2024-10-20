package test.java.simulation;

//import org.junit.jupiter.api.Test;
//import static org.junit.jupiter.api.Assertions.*;

import org.junit.Test;
import src.main.java.scenarios.HighQualityScenario;
import src.main.java.scenarios.MinimalScenario;
import src.main.java.scenarios.EcologicalScenario;
import src.main.java.simulation.Simulation;

import static org.junit.Assert.assertTrue;

/**
 * This class is designed to test the functionality of the Simulation class.
 */
public class SimulationTest {
    @Test
    public void testRun() {
        Simulation simulation = new Simulation();
        simulation.run(new HighQualityScenario());
        assertTrue(true); // Platzhalter für echte Assertions
    }
}
