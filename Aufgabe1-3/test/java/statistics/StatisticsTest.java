package test.java.statistics;


import org.junit.Test;
import src.main.java.scenarios.EcologicalScenario;
import src.main.java.scenarios.HighQualityScenario;
import src.main.java.scenarios.MinimalScenario;
import src.main.java.statistics.Statistics;


import static org.junit.Assert.assertTrue;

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
        int mean = (int)sum/1500;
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
     * Tests the computation of renovation time stamps for a HighQualityScenario.
     * It calculates the intervals between renovation timestamps over 1500 iterations
     * and asserts that the mean interval falls within the range of 17 to 33.
     */
    @Test
    public void testComputeRenovationTimeStampsOfHighQualityScenario(){
        int entries = 0;
        int sum = 0;
        for (int i = 0; i < 1500; i++) {
            int[] random = statistics.returnRenovationTimeStamps(new HighQualityScenario());
            for (int j = 0; j < random.length; j++) {
                if(j == 0){
                    sum = sum + random[j];
                    entries ++;
                }else{
                    sum = sum + (random[j] - random[j-1]);
                    entries ++;
                }
            }
        }

        int mean = sum / (entries == 0 ? 1 : entries);
        assertTrue("The mean of the renovation intervals from HighQualityScenario should be between 17 and 33.",mean >= 17 && mean <= 33 );
    }

    /**
     * Tests the computation of renovation time stamps for a MinimalScenario.
     * It calculates the intervals between renovation timestamps over 1500 iterations
     * and asserts that the mean interval falls within the range of 15 to 25.
     */
    @Test
    public void testComputeRenovationTimeStampsOfMinimalScenario(){
        int entries = 0;
        int sum = 0;
        for (int i = 0; i < 1500; i++) {
            int[] random = statistics.returnRenovationTimeStamps(new MinimalScenario());
            for (int j = 0; j < random.length; j++) {
                if(j == 0){
                    sum = sum + random[j];
                    entries ++;
                }else{
                    sum = sum + (random[j] - random[j-1]);
                    entries ++;
                }
            }
        }

        int mean = sum / (entries == 0 ? 1 : entries);
        assertTrue("The mean of the renovation intervals from HighQualityScenario should be between 15 and 35.",mean >= 15 && mean <= 25 );
    }

    /**
     * Tests the computation of renovation time stamps for an EcologicalScenario.
     * It calculates the intervals between renovation timestamps over 1500 iterations
     * and asserts that the mean interval falls within the range of 15 to 25.
     */
    @Test
    public void testComputeRenovationTimeStampsOfEcologicalScenario(){
        int entries = 0;
        int sum = 0;
        for (int i = 0; i < 1500; i++) {
            int[] random = statistics.returnRenovationTimeStamps(new EcologicalScenario());
            for (int j = 0; j < random.length; j++) {
                if(j == 0){
                    sum = sum + random[j];
                    entries ++;
                }else{
                    sum = sum + (random[j] - random[j-1]);
                    entries ++;
                }
            }
        }

        int mean = sum / (entries == 0 ? 1 : entries);
        assertTrue("The mean of the renovation intervals from HighQualityScenario should be between 15 and 35.",mean >= 15 && mean <= 25 );
    }


}
