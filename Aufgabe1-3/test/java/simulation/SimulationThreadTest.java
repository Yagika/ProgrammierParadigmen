package test.java.simulation;

import org.junit.Before;
import org.junit.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import src.main.java.material.model.Material;
import src.main.java.material.model.MaterialClass;
import src.main.java.scenarios.Scenario;
import src.main.java.simulation.ScenarioResults;
import src.main.java.simulation.SimulationThread;
import src.main.java.statistics.Statistics;

import java.util.HashMap;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

public class SimulationThreadTest {
    @Mock
    private Scenario scenario; // Mocking Scenario class

    @Mock
    private Statistics statistics; // Mocking Statistics class

    @InjectMocks
    private SimulationThread simulationThread; // Inject mocks into Simulation class

    /**
     * Initializes mock objects before each test
     */
    @Before
    public void setUp() {
        MockitoAnnotations.openMocks(this); // Initialize mocks
        }

    /**
     * Tests whether the simulation runs correctly with basic scenario parameters.
     */
    @Test
    public void testRunSimulationBasic() {
        // Arrange
        Map<Material, Double> materials = new HashMap<>();
        Material material = new Material();
        material.setDemolitionEmissions(300);
        material.setProductionEmissions(500);
        material.setPrice(100);
        material.setMaterialClass(MaterialClass.BETON);
        materials.put(material, 2.0);
        when(scenario.getMaterials()).thenReturn(materials);
        when(scenario.getName()).thenReturn("Test Scenario");
        when(scenario.getInitialResidentSatisfaction()).thenReturn(80);
        when(scenario.getAverageSatisfactionDeclinePerYear()).thenReturn(5);
        when(scenario.getSatisfactionIncrease()).thenReturn(10);
        when(scenario.getLifetime()).thenReturn(40); // Lifetime of 40 years
        when(scenario.getNumberOfResidents()).thenReturn(100);
        when(scenario.getRenovationCosts()).thenReturn(5000);
        when(scenario.getRenovationCycle()).thenReturn(10);
        when(scenario.getRenovationEmissions()).thenReturn(300);
        when(scenario.getRenovationWaste()).thenReturn(200);
        when(scenario.getOperatingCosts()).thenReturn(200);
        when(scenario.getConstructionCosts()).thenReturn(10000);
        when(scenario.getDemolitionCosts()).thenReturn(5000);
        when(scenario.getOperatingEmissions()).thenReturn(100);
        when(scenario.getConstructionEmissions()).thenReturn(500);
        when(scenario.getDemolitionEmissions()).thenReturn(300);
        when(scenario.getDemolitionWaste()).thenReturn(400);
        when(scenario.getArchitecturalQuality()).thenReturn(10);

        // Mocking Statistics behavior
        when(statistics.returnCatastropheTimestamp()).thenReturn(30); // Catastrophe at year 30
        when(statistics.returnRenovationTimeStamps(any(Scenario.class))).thenReturn(new int[]{10, 20});

        simulationThread = new SimulationThread(scenario, null);
        // Act
        simulationThread.run();
        ScenarioResults  results = simulationThread.getResult();

        // Assert
        verify(scenario).getMaterials(); // Ensure materials were retrieved
        assertEquals(results.getClass(), ScenarioResults.class); // Ensure results were retrieved
        assertNotEquals(results.getCostPerResidentPerYear(),0);
    }

    /**
     * Tests whether the lifetime computation is correct.
     */
    @Test
    public void testComputeLifetime() {
        // Arrange
        when(scenario.getLifetime()).thenReturn(40); // Lifetime of 40 years
        int catastropheTimeStamp = 30;

        // Act
        int lifetime = simulationThread.computeLifetime(scenario, catastropheTimeStamp);

        // Assert
        assertEquals(30, lifetime); // Lifetime should be limited by catastrophe
    }

    /**
     * Tests if cost per resident per year is calculated correctly.
     */
    @Test
    public void testTotalCostPerResidentPerYear() {
        // Arrange
        when(scenario.getNumberOfResidents()).thenReturn(100);
        when(scenario.getRenovationCosts()).thenReturn(5000);
        when(scenario.getOperatingCosts()).thenReturn(200);
        when(scenario.getConstructionCosts()).thenReturn(10000);
        when(scenario.getDemolitionCosts()).thenReturn(5000);

        int lifetime = 30;
        int[] renovationTimeStamps = {10, 20};
        boolean fatalCatastrophe = false;
        int catastropheTimeStamp = 30;
        // Act
        int costPerResidentPerYear = simulationThread.totalCostPerResidentPerYear(scenario, renovationTimeStamps, lifetime, fatalCatastrophe, catastropheTimeStamp, 10 , 0);

        // Assert
        int expectedCostPerResidentPerYear = ((2 * 5000 + 30 * 200 + 10000 + 5000 + 10) / (100 * 30)) ;
        assertEquals(expectedCostPerResidentPerYear, costPerResidentPerYear);
    }

    /**
     * Tests if emissions per resident per year is calculated correctly.
     */
    @Test
    public void testTotalEmissionsPerResidentPerYear() {
        // Arrange
        when(scenario.getNumberOfResidents()).thenReturn(100);
        when(scenario.getRenovationEmissions()).thenReturn(300);
        when(scenario.getOperatingEmissions()).thenReturn(100);
        when(scenario.getConstructionEmissions()).thenReturn(500);
        when(scenario.getDemolitionEmissions()).thenReturn(300);

        int lifetime = 30;
        int[] renovationTimeStamps = {10, 20};

        // Act
        int emissionsPerResidentPerYear = simulationThread.totalEmissionsPerResidentPerYear(scenario, renovationTimeStamps, lifetime, false, 30, 10, 0);

        // Assert
        int expectedEmissionsPerResidentPerYear = (2 * 300 + 30 * 100 + 500 + 300 + 10) / (100 * 30);
        assertEquals(expectedEmissionsPerResidentPerYear, emissionsPerResidentPerYear);
    }

    /**
     * Tests if waste per resident per year is calculated correctly.
     */
    @Test
    public void testTotalWastePerYearPerResident() {
        // Arrange
        when(scenario.getNumberOfResidents()).thenReturn(100);
        when(scenario.getRenovationWaste()).thenReturn(200);
        when(scenario.getDemolitionWaste()).thenReturn(400);

        int lifetime = 30;
        int[] renovationTimeStamps = {10, 20};

        // Act
        int totalWaste = simulationThread.totalWastePerYearPerResident(scenario, renovationTimeStamps, lifetime, false, 30, 10);

        // Assert
        int expectedWastePerResidentPerYear = ((2 * 200 + 400 + 10) / (100 * 30));
        assertEquals(expectedWastePerResidentPerYear, totalWaste);
    }
}
