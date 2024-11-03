package test.java.architecture;

import org.junit.Test;

import src.main.java.architecture.ArchitecturalQuality;
import src.main.java.scenarios.BuildScenario;
import src.main.java.scenarios.DynamicScenario;

import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Unit test for the {@link ArchitecturalQuality} class.
 *
 * This test verifies that the architectural quality score is calculated correctly,
 * based on the weighted values of design, historical, and community significance,
 * and that it falls within the expected range of 0 to 100.
 */
public class ArchitecturalQualityTest {
    private DynamicScenario scenario = (DynamicScenario) BuildScenario.createScenario("Minimal-Scenario");
    private ArchitecturalQuality architecturalQuality = new ArchitecturalQuality(scenario);


    /**
     * Tests the {@link ArchitecturalQuality} score calculation over multiple iterations.
     *
     * This method invokes the score calculation for a given scenario 1500 times and verifies
     * that each resulting score is within the valid range of 0 to 100.
     */
    @Test
    public void testArchitecturalQualityScore() {
        for (int i = 0; i < 1500; i++) {
            architecturalQuality.calculateArchitecturalQuality(this.scenario);
            int qualityScore = architecturalQuality.getArchitecturalQuality();
            assertTrue(qualityScore >= 0 && qualityScore <= 100,
                    "The architectural quality score should be between 0 and 100, but was " + qualityScore);
        }

    }
}
