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

    @Test
    public void testCalculateRandomNumberWithDeviation() {
        int sum = 0;
        for (int i = 0; i < 1500; i++) {
           sum = sum + statistics.calculateRandomNumberWithDeviation(100, 50);
        }
        int mean = (int)sum/1500;
        assertTrue("The mean of the random numbers should be between 50 and 150.",mean <= 150 && mean >= 50 );
    }

    @Test
    public void testReturnCatastropheTimestamp(){
        for (int i = 0; i < 1500; i++) {
            int random = statistics.returnCatastropheTimestamp();
            assertTrue("Every random number should be between 0 and 300.",random >= 0 && random <= 300 );
        }
    }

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
