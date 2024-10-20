package src.main.java.simulation;

import src.main.java.scenarios.Scenario;
import src.main.java.statistics.Statistics;

public class Simulation {
    public void run(Scenario scenario) {
        System.out.println("\n----------------------------");
        System.out.println("Simulating a " + scenario.getName());
        scenario.initiate();
        Statistics statistics = new Statistics();

        int catastropheTimeStamp = statistics.returnCatastropheTimestamp();

        int[] renovationTimeStamps = statistics.returnRenovationTimeStamps(scenario);

        int lifetime = computeLifetime(scenario, catastropheTimeStamp);

        //Compute cost per resident per year
        int costPerResidentPerYear = totalCostPerResidentPerYear(scenario, renovationTimeStamps, lifetime);

        //Compute emissions per resident per year
        int emissionsPerResidentPerYear = totalEmissionsPerResidentPerYear(scenario, renovationTimeStamps, lifetime);
        //Compute waste per resident per year
        int totalWaste = totalWastePerYearPerResident(scenario, lifetime, renovationTimeStamps);

        //Compute cost per resident per year each decade
        int decades = (lifetime + 9) / 10;  // Calculate the number of decades
        int[] costPerResidentPerYearPerDecade = yearlyCostPerResidentPerDecade(scenario, renovationTimeStamps, lifetime, decades);

        //Compute Satisfaction
        int startSatisfaction = scenario.getInitialResidentSatisfaction();
        int satisfactionDeclinePerYear = scenario.getAverageSatisfactionDeclinePerYear();
        int satisfactionIncrease = scenario.getSatisfactionIncrease();
        int[] decadeSatisfaction = satisfactionPerDecade(startSatisfaction, satisfactionDeclinePerYear, renovationTimeStamps, lifetime, satisfactionIncrease);

        printResults(costPerResidentPerYear, costPerResidentPerYearPerDecade, emissionsPerResidentPerYear, totalWaste, decadeSatisfaction, catastropheTimeStamp, lifetime);
    }

    private int computeLifetime(Scenario scenario, int catastropheTimeStamp) {
        return Math.min(scenario.getLifetime(), catastropheTimeStamp);
    }

    private int totalWastePerYearPerResident(Scenario scenario, int lifetime, int[] renovationTimeStamps) {
        int waste = totalWaste(scenario, lifetime, renovationTimeStamps);
        return waste / (scenario.getNumberOfResidents() * lifetime);
    }

    private int totalWaste(Scenario scenario, int lifetime, int[] renovationTimeStamps) {
        int waste = 0;
        for (int i = 0; i < renovationTimeStamps.length; i++) {     //Nur die Renovierungen, die innerhalb der Lebenszeit stattfinden, werden berücksichtigt
            if (renovationTimeStamps[i] < lifetime) {
                waste += scenario.getRenovationWaste();
            }
        }
        waste += scenario.getDemolitionWaste();
        return waste;

    }

    private int totalCostPerResidentPerYear(Scenario scenario, int[] renovationTimeStamps, int lifetime) {
        int cost = 0;
        for (int i = 0; i < renovationTimeStamps.length; i++) {     //Nur die Renovierungen, die innerhalb der Lebenszeit stattfinden, werden berücksichtigt
            if (renovationTimeStamps[i] < lifetime) {
                cost += scenario.getRenovationCosts();
            }
        }
        cost += lifetime * scenario.getOperatingCosts() + scenario.getConstructionCosts() + scenario.getDemolitionCosts();
        return cost / (scenario.getNumberOfResidents() * lifetime);
    }

    private int[] yearlyCostPerResidentPerDecade(Scenario scenario, int[] renovationTimeStamps, int lifetime, int decades) {
        int[] totalCostPerDecade = new int[decades];
        //Match construction cost to each decade
        for (int i = 0; i < renovationTimeStamps.length; i++) {     //Nur die Renovierungen, die innerhalb der Lebenszeit stattfinden, werden berücksichtigt
            if (renovationTimeStamps[i] < lifetime) {
                int decade = (renovationTimeStamps[i]) / 10;
                totalCostPerDecade[decade] += scenario.getRenovationCosts();
            }
        }
        //Construction cost in first and demolition cost in last decade
        totalCostPerDecade[0] += scenario.getConstructionCosts();
        totalCostPerDecade[decades - 1] += scenario.getDemolitionCosts();
        //Compute cost per year per decade
        int[] costPerDecadePerYear = new int[decades];
        for (int j = 0; j < decades; j++) {
            //Operating costs per year
            if (lifetime - j * 10 >= 10) {
                costPerDecadePerYear[j] = (totalCostPerDecade[j] / 10 + scenario.getOperatingCosts()) / scenario.getNumberOfResidents();
            } else {
                costPerDecadePerYear[j] = (totalCostPerDecade[j] / (lifetime % 10) + scenario.getOperatingCosts()) / scenario.getNumberOfResidents();
            }
        }
        return costPerDecadePerYear;
    }

    private int totalEmissionsPerResidentPerYear(Scenario scenario, int[] renovationTimeStamps, int lifetime) {
        int emissions = 0;
        for (int i = 0; i < renovationTimeStamps.length; i++) {     //Nur die Renovierungen, die innerhalb der Lebenszeit stattfinden, werden berücksichtigt
            if (renovationTimeStamps[i] < lifetime) {
                emissions += scenario.getRenovationEmissions();
            }
        }
        emissions = lifetime * scenario.getOperatingEmissions() + scenario.getConstructionEmissions() + scenario.getDemolitionEmissions();
        return emissions / (scenario.getNumberOfResidents() * lifetime);
    }


    private void printResults(int costPerResidentPerYear, int[] costPerResidentPerYearPerDecade, int emissionsPerResidentPerYear, int wastePerResidentPerYear, int[] satisfactionPerResidentPerDecade, int catastropheTimeStamp, int lifetime) {
        System.out.println("Cost per resident per year: " + costPerResidentPerYear);
        if (catastropheTimeStamp == lifetime) {
            System.out.println("Catastrophe after " + catastropheTimeStamp + " years");
        }
        System.out.println("Lifetime of the building: " + lifetime + " years");

        for (int i = 0; i < costPerResidentPerYearPerDecade.length; i++) {
            System.out.println("Cost per resident per year in decade " + (i + 1) + ": " + costPerResidentPerYearPerDecade[i]);

        }
        System.out.println("CO2 emissions per year per resident: " + String.format("%.3f", emissionsPerResidentPerYear / 1000.0) + " in t");

        System.out.println("Waste per year per resident: " + wastePerResidentPerYear);

        for (int i = 0; i < satisfactionPerResidentPerDecade.length; i++) {
            System.out.println("Satisfaction of residents in decade " + (i + 1) + ": " + satisfactionPerResidentPerDecade[i]);
        }
        int sustainabilityScore = sustainabilityScore(costPerResidentPerYear, emissionsPerResidentPerYear, wastePerResidentPerYear, satisfactionPerResidentPerDecade);
        System.out.println("Over all sustainability score: " + sustainabilityScore);
    }

    private boolean contains(int[] array, int value) {
        for (int i : array) {
            if (i == value) {
                return true;
            }
        }
        return false;
    }

    private int[] satisfactionPerDecade(int startSatisfaction, int satisfactionDeclinePerYear, int[] renovationTimeStamps, int lifetime, int renovationSatisfactionIncrease) {
        double[] yearlySatisfaction = new double[lifetime];
        yearlySatisfaction[0] = startSatisfaction;
        // Berechnung der jährlichen Zufriedenheit
        for (int i = 1; i < lifetime; i++) {
            if (contains(renovationTimeStamps, i)) {
                yearlySatisfaction[i] = Math.max(yearlySatisfaction[i - 1] + renovationSatisfactionIncrease, startSatisfaction - 1);
            } else {
                yearlySatisfaction[i] = (yearlySatisfaction[i - 1] * ((double) (100 - satisfactionDeclinePerYear) / 100));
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
        return (int) (sum / length);
    }

    private int sustainabilityScore(int costPerResidentPerYear, int emissionsPerResidentPerYear, int wastePerResidentPerYear, int[] satisfactionPerResidentPerDecade) {
        // Gewichtungsfaktoren
        double w1 = 0.3;  // Gewichtung für Kosten
        double w2 = 0.4;  // Gewichtung für CO2-Emissionen
        double w3 = 0.2;  // Gewichtung für Abfall
        double w4 = 0.1;  // Gewichtung für Zufriedenheit

        // Maximalwerte für Normierung
        double maxCost = 20000;        // Angenommener maximaler Wert für Kosten pro Bewohner pro Jahr
        double maxEmissions = 2000;    // Maximalwert für CO2-Emissionen (in kg)
        double maxWaste = 500;         // Maximaler Abfall pro Jahr pro Bewohner (in kg)
        double maxSatisfaction = 100;  // Maximale Zufriedenheit

        // Normierung der Faktoren
        double normalizedCost = Math.min(costPerResidentPerYear / maxCost, 1.0);
        double normalizedEmissions = Math.min(emissionsPerResidentPerYear / maxEmissions, 1.0);
        double normalizedWaste = Math.min(wastePerResidentPerYear / maxWaste, 1.0);

        // Durchschnittliche Zufriedenheit berechnen (über Jahrzehnte)
        int averageSatisfaction = 0;
        for (int satisfaction : satisfactionPerResidentPerDecade) {
            averageSatisfaction += satisfaction;
        }
        averageSatisfaction /= satisfactionPerResidentPerDecade.length;
        double normalizedSatisfaction = Math.min(averageSatisfaction / maxSatisfaction, 1.0);

        // Berechnung des Nachhaltigkeits-Scores (umgekehrt für die negativen Faktoren)
        double score = w1 * (1.0 - normalizedCost)
                + w2 * (1.0 - normalizedEmissions)
                + w3 * (1.0 - normalizedWaste)
                + w4 * normalizedSatisfaction;

        // Skalierung des Scores in den Bereich 1 bis 100
        score = score * 99 + 1;  // Wertebereich [1, 100]

        // Der Score ist typischerweise eine Ganzzahl, daher runden wir ihn
        return (int) Math.round(score);
    }
}
