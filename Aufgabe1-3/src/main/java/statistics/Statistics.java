package src.main.java.statistics;

import src.main.java.scenarios.EcologicalScenario;
import src.main.java.scenarios.HighQualityScenario;
import src.main.java.scenarios.MinimalScenario;
import src.main.java.scenarios.Scenario;

import java.util.*;

public class Statistics {

    private Random random = new Random();
    public void calculate() {
        System.out.println("Statistiken werden berechnet...");
    }

    public int calculateRandomNumberWithDeviation(int mean, double stdDev){
        double randomValue = random.nextGaussian();
        double result = mean + (randomValue * stdDev);
        return (int) Math.round(result);
    }

    public int returnCatastropheTimestamp(){
        //catastrophe in the first 50 or 100 years: likelihood 50/300 bzw. 100/300
        return calculateRandom(300);
    }

    private int[] computeRenovationTimeStamps(int cycle, int standardDev, int lifetime) {
        //every 20 years, a renovation is due
        List<Integer> renovationTimeStampsList = new ArrayList<>();
        renovationTimeStampsList.add(calculateRandomNumberWithDeviation(cycle, standardDev));

        while(renovationTimeStampsList.get((renovationTimeStampsList.size())-1) < lifetime+20) {
            //calculate next renovation cycle
            int renovationCycle =  calculateRandomNumberWithDeviation(cycle, standardDev);
            renovationTimeStampsList.add(renovationTimeStampsList.get((renovationTimeStampsList.size())-1) + renovationCycle);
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

    public int[] returnMinimalScenarioRenovationTimeStamps(){
        //every 20 years, a renovation is due
        List<Integer> renovationTimeStampsList = new ArrayList<>();
        renovationTimeStampsList.add(calculateRandomNumberWithDeviation(20, 5));

        while(renovationTimeStampsList.get((renovationTimeStampsList.size())-1) < 70) {
            //calculate next renovation cycle
            int renovationCycle =  calculateRandomNumberWithDeviation(20, 5);
            renovationTimeStampsList.add(renovationTimeStampsList.get((renovationTimeStampsList.size())-1) + renovationCycle);
        }
        //convert list to array
        int[] renovationTimeStamps = new int[renovationTimeStampsList.size()];
        for (int i = 0; i < renovationTimeStampsList.size(); i++) {
            renovationTimeStamps[i] = renovationTimeStampsList.get(i);
        }
        return renovationTimeStamps;
    }

    public int[] returnHighQualityScenarioRenovationTimeStamps(){
        //every 25 years, a renovation is due
        List<Integer> renovationTimeStampsList = new ArrayList<>();
        renovationTimeStampsList.add(calculateRandomNumberWithDeviation(25, 8));

        while(renovationTimeStampsList.get((renovationTimeStampsList.size())-1) < 120) {
            //calculate next renovation cycle
            int renovationCycle =  calculateRandomNumberWithDeviation(25, 8);
            renovationTimeStampsList.add(renovationTimeStampsList.get((renovationTimeStampsList.size())-1) + renovationCycle);
        }
        //convert list to array
        int[] renovationTimeStamps = new int[renovationTimeStampsList.size()];
        for (int i = 0; i < renovationTimeStampsList.size(); i++) {
            renovationTimeStamps[i] = renovationTimeStampsList.get(i);
        }
        return renovationTimeStamps;
    }


    private int calculateRandom(int max){
        return random.nextInt(max + 1);
    }
}
