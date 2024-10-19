package src.main.java.statistics;

import java.util.Random;

public class Statistics {

    private Random random;
    public void calculate() {
        System.out.println("Statistiken werden berechnet...");
    }

    public int calculateRandomNumberWithDeviation(int mean, double stdDev){
        double randomValue = random.nextGaussian();
        double result = mean + (randomValue * stdDev);
        return (int) Math.round(result);
    }
}
