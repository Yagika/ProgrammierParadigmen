package test.java.statistics;

import org.junit.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.Assert.assertTrue;

import src.main.java.scenarios.BuildScenario;
import src.main.java.statistics.Statistics;

/**
 * This class is designed to test the functionality of the Statistic class.
 */
public class StatisticsTest {

    Statistics statistics = new Statistics();

    /**
     * Tests the calculation of a random number with a specified mean and deviation.
     * It runs the calculation 1500 times and asserts that the average of the generated
     * random numbers falls within the expected range of 50 to 150.
     */
    @Test
    public void testCalculateRandomNumberWithDeviation() {
        int sum = 0;
        for (int i = 0; i < 1500; i++) {
           sum = sum + statistics.calculateRandomNumberWithDeviation(100, 50);
        }
        int mean = sum/1500;
        assertTrue("The mean of the random numbers should be between 50 and 150.",mean <= 150 && mean >= 50 );
    }

    /**
     * Tests the generation of a random catastrophe timestamp.
     * It asserts that each generated timestamp falls within the range of 0 to 300
     * over 1500 iterations.
     */
    @Test
    public void testReturnCatastropheTimestamp(){
        for (int i = 0; i < 1500; i++) {
            int random = statistics.returnCatastropheTimestamp();
            assertTrue("Every random number should be between 0 and 300.",random >= 0 && random <= 300 );
        }
    }

    /**
     * Tests the computation of renovation time stamps for three Scenarios.
     * It calculates the intervals between renovation timestamps over 1500 iterations
     * and asserts that the mean interval falls within the range of minMean to maxMean.
     */
    @ParameterizedTest
    @ValueSource(strings = {"High-Quality-Scenario", "Minimal-Scenario", "Ecological-Scenario"})
    public void testComputeRenovationTimeStamps(String scenarioName) {
        int entries = 0;
        int sum = 0;
        int minMean = 0;
        int maxMean = 0;

        // Set the min and max mean values based on scenario
        switch (scenarioName) {
            case "High-Quality-Scenario":
                minMean = 17;
                maxMean = 33;
                break;
            case "Minimal-Scenario", "Ecological-Scenario":
                minMean = 15;
                maxMean = 25;
                break;
        }
        // Run the test 1500 times to compute the renovation time stamps
        for (int i = 0; i < 1500; i++) {
            BuildScenario scenarioBuilder = new BuildScenario();
            int[] random = statistics.returnRenovationTimeStamps(scenarioBuilder.createScenario(scenarioName));
            for (int j = 0; j < random.length; j++) {
                if (j == 0) {
                    sum += random[j];
                } else {
                    sum += (random[j] - random[j - 1]);
                }
                entries++;
            }
        }
        // Calculate the mean interval
        int mean = sum / (entries == 0 ? 1 : entries);
        assertTrue("The mean of the renovation intervals from " + scenarioName + " should be between " + minMean + " and " + maxMean + ".", mean >= minMean && mean <= maxMean);
    }
}

