package src.main.java.statistics;

import src.main.java.scenarios.EcologicalScenario;
import src.main.java.scenarios.HighQualityScenario;
import src.main.java.scenarios.MinimalScenario;
import src.main.java.scenarios.Scenario;

import java.util.*;

public class Statistics {

    private Random random = new Random();


    public int calculateRandomNumberWithDeviation(int mean, double stdDev){
        double randomValue = random.nextGaussian();
        double result = mean + (randomValue * stdDev);
        return (int) Math.round(result);
    }

    public int returnCatastropheTimestamp(){
        //catastrophe in the first 50 or 100 years: likelihood 50/300 bzw. 100/300
        return random.nextInt(300 + 1);
    }

    private int[] computeRenovationTimeStamps(int cycle, int standardDev, int lifetime) {
        //every 20 years, a renovation is due
        List<Integer> renovationTimeStampsList = new ArrayList<>();
        renovationTimeStampsList.add(calculateRandomNumberWithDeviation(cycle, standardDev));

        while(renovationTimeStampsList.getLast() < lifetime+20) {
            //calculate next renovation cycle
            int renovationCycle =  calculateRandomNumberWithDeviation(cycle, standardDev);
            renovationTimeStampsList.add(renovationTimeStampsList.getLast() + renovationCycle);
        }
        //convert list to array
        int[] renovationTimeStamps = new int[renovationTimeStampsList.size()];
        for (int i = 0; i < renovationTimeStampsList.size(); i++) {
            renovationTimeStamps[i] = renovationTimeStampsList.get(i);
        }
        return renovationTimeStamps;
    }

    public int[] returnRenovationTimeStamps(Scenario scenario){
        if(scenario instanceof HighQualityScenario) {
            return computeRenovationTimeStamps(25, 8, 100);
        } else if(scenario instanceof MinimalScenario){
            return computeRenovationTimeStamps(20, 5, 50);
        } else if(scenario instanceof EcologicalScenario){
            return computeRenovationTimeStamps(20, 5, 50);
        }
        return null;
    }


}
