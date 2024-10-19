package src.main.java.simulation;

import src.main.java.scenarios.Scenario;

public class Simulation {
    public void run(Scenario scenario) {
        System.out.println("Simulation läuft..." + scenario.getName());

        int totalCost = scenario.getConstructionCosts() + scenario.getRenovationCosts();
        int totalEmissions = scenario.getConstructionEmissions() + scenario.getRenovationEmissions();
        int startSatisfaction = scenario.getInitialResidentSatisfaction();
        int satisfactionDeclinePerYear = scenario.getAverageSatisfactionDeclinePerYear();
        int satisfactionIncrease = scenario.getSatisfactionIncrease();

        int lifetime = computeLifetime(scenario);

        //TODO renovation time stamp
        int renovationTimeStamp = 25;

        //TODO catastrophy timestamp from statistics
        int catastrophyTimeStamp = 70;

        int[] decadeSatisfaction = satisfactionPerDecade(startSatisfaction, satisfactionDeclinePerYear, renovationTimeStamp, lifetime, satisfactionIncrease);
    }

    public int computeLifetime(Scenario scenario) {
        //TODO: Katastrophe einbauen
        return scenario.getLifetime();
    }

    private int[] satisfactionPerDecade(int startSatisfaction, int satisfactionDeclinePerYear, int renovationTime, int lifetime, int renovationSatisfactionIncrease) {
        double[] yearlySatisfaction = new double[lifetime];
        yearlySatisfaction[0] = startSatisfaction;
        // Berechnung der jährlichen Zufriedenheit
        for (int i = 1; i < lifetime; i++) {
            if (i == renovationTime) {
                yearlySatisfaction[i] = Math.max(yearlySatisfaction[i-1] + renovationSatisfactionIncrease, startSatisfaction - 1);
            } else {
                yearlySatisfaction[i] = (yearlySatisfaction[i-1] * (1 - satisfactionDeclinePerYear));
            }
        }

        int decades = (lifetime + 9) / 10;  // Calculate the number of decades
        int[] decadeSatisfaction = new int[decades];

        for (int i = 0; i < decades; i++) {
            // Calculate the number of years in the decade
            int yearsInDecade = Math.min(10, lifetime - i * 10);
            double[] satisfactionValuesDecade = new double[yearsInDecade];

            // fill yearly satisfaction values for the decade
            for (int j = 0; j < yearsInDecade; j++) {
                satisfactionValuesDecade[j] = yearlySatisfaction[i * 10 + j];
            }

            decadeSatisfaction[i] = computeDecadeSatisfaction(satisfactionValuesDecade);
        }
        return decadeSatisfaction;
    }

    private int computeDecadeSatisfaction(double[] yearlySatisfaction) {
        double length = yearlySatisfaction.length;
        double sum = 0;
        for (int i = 0; i < length; i++) {
            sum += yearlySatisfaction[i];
        }
        return (int) ( sum/length);
    }

    public void runMultipleTimes(Scenario scenario, int times) {
        for (int i = 0; i < times; i++) {
            run(scenario);
        }
    }
}
