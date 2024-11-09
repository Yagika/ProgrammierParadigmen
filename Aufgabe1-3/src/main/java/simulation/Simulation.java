package src.main.java.simulation;

import src.main.java.material.model.Material;
import src.main.java.material.model.ReusableMaterial;
import src.main.java.scenarios.Scenario;
import src.main.java.statistics.Statistics;
import src.main.java.unforeseenEvents.UnforeseenEvent;
import src.main.java.unforeseenEvents.UnforeseenEventsStore;

import java.util.Arrays;
import java.util.Map;

/**
 * Simulation is the main class that performs all calculations for a building scenario.
 * This class simulates the lifecycle of a building scenario by calculating and evaluating costs,
 * emissions, waste, and resident satisfaction.
 */
public class Simulation {
    private Statistics statistics;

    /**
     * Constructor for the Simulation class.
     *
     * @param statistics the statistics object that provides data for catastrophe, renovation events, and other metrics.
     */
    public Simulation(Statistics statistics) {
        this.statistics = statistics;
    }

    /**
     * Runs the simulation for the provided scenario and computes the average results over multiple runs.
     *
     * @param scenario       the building scenario to simulate.
     * @param simulationRuns the number of simulation iterations to run.
     */
    public void runSimulation(Scenario scenario, int simulationRuns) {
        scenario.initiate();
        System.out.println("----------------------------");
        System.out.println("Simulating " + scenario.getName());
        ScenarioResults[] results = new ScenarioResults[simulationRuns];
        UnforeseenEventsStore unforeseenEventsStore = new UnforeseenEventsStore(simulationRuns);
        Map<Integer, UnforeseenEvent> unforeseenEvents = unforeseenEventsStore.getUnforeseenEvents();
        for (int i = 0; i < simulationRuns; i++) {
            UnforeseenEvent unforeseenEvent = unforeseenEvents.get(i);
            results[i] = runScenario(scenario, unforeseenEvent);
        }
        ScenarioResults average = computeAverageScenario(results);
        printScenario(average, unforeseenEvents.size(), simulationRuns);
    }

    /**
     * Computes the average result from multiple simulation runs.
     *
     * @param results array of scenario results from multiple simulations.
     * @return the scenario result corresponding to the median sustainability score.
     */
    private ScenarioResults computeAverageScenario(ScenarioResults[] results) {
        int[] overallScores = new int[results.length];
        for (int i = 0; i < overallScores.length; i++) {
            overallScores[i] = results[i].getSustainabilityScore();
        }
        int medianIndex = computeMedianIndex(overallScores);
        return results[medianIndex];
    }

    /**
     * Computes the index of the median sustainability score from an array of scores.
     *
     * @param overallScores array of sustainability scores.
     * @return the index of the median score.
     */
    private int computeMedianIndex(int[] overallScores) {
        int[] sortedScores = overallScores.clone();
        Arrays.sort(sortedScores);
        int medianValue = sortedScores[sortedScores.length / 2];

        for (int i = 0; i < overallScores.length; i++) {
            if (overallScores[i] == medianValue) {
                return i;
            }
        }
        return overallScores.length + 1;
    }

    /**
     * Runs the simulation for the given scenario and computes various metrics such as costs, emissions, waste, and satisfaction.
     *
     * @param scenario the scenario to simulate.
     * @return the scenario results including computed metrics and sustainability score.
     */
    public ScenarioResults runScenario(Scenario scenario, UnforeseenEvent unforeseenEvent) {
        System.out.println("\n----------------------------");

        Map<Material, Double> materialMap = scenario.getMaterials();
        Map<Material, Double> reusableMaterial = ReusableMaterial.simulateReusableMaterials(materialMap);
        int reusedEmmission = 0;
        int reusedCosts = 0;
        for(Map.Entry<Material, Double> entry:reusableMaterial.entrySet()) {
            reusedCosts += (int) (entry.getKey().getPrice() * entry.getValue());
            reusedEmmission += (int) (entry.getKey().getDemolitionEmissions() * entry.getValue());
        }

        int unforeseenEmissionIncrease = 0;
        int unforeseenCostIncrease = 0;
        int unforeseenWasteIncrease = 0;
        int unforeseenSatisfactionDecrease = 0;

        if(unforeseenEvent != null){
            unforeseenEmissionIncrease = unforeseenEvent.getEmissionIncrease();
            unforeseenCostIncrease = unforeseenEvent.getCostIncrease();
            unforeseenWasteIncrease = unforeseenEvent.getWasteIncrease();
            unforeseenSatisfactionDecrease = unforeseenEvent.getSatisfactionDecrease();
        }

        //Compute catastrophe timestamp
        int catastropheTimeStamp = statistics.returnCatastropheTimestamp();
        boolean fatalCatastrophe = statistics.isFatalCatastrophe();

        //Compute renovation timestamps
        int[] renovationTimeStamps = statistics.returnRenovationTimeStamps(scenario);

        int lifetime = fatalCatastrophe ? computeLifetime(scenario, catastropheTimeStamp) : scenario.getLifetime();

        //Compute cost per resident per year
        int costPerResidentPerYear = totalCostPerResidentPerYear(scenario, renovationTimeStamps, lifetime, fatalCatastrophe, catastropheTimeStamp, unforeseenCostIncrease, reusedCosts);

        //Compute emissions per resident per year
        int emissionsPerResidentPerYear = totalEmissionsPerResidentPerYear(scenario, renovationTimeStamps, lifetime, fatalCatastrophe, catastropheTimeStamp, unforeseenEmissionIncrease, reusedEmmission);
        //Compute waste per resident per year
        int wastePerResidentPerYear = totalWastePerYearPerResident(scenario, renovationTimeStamps, lifetime, fatalCatastrophe, catastropheTimeStamp, unforeseenWasteIncrease);


        // Calculate the number of decades (round up)
        int decades = (lifetime + 9) / 10;

        // Get random time of unforeseen event
        int decadeOfUnforeseenEvent = unforeseenEvent != null ? unforeseenEvent.getTimeOfUnforeseenEvent(decades) : 0;

        //Compute cost per resident per year each decade
        int[] costPerResidentPerYearPerDecade = yearlyCostPerResidentPerDecade(scenario, renovationTimeStamps, lifetime, decades, fatalCatastrophe, catastropheTimeStamp, unforeseenCostIncrease, decadeOfUnforeseenEvent, reusedCosts);


        //Compute Satisfaction
        int startSatisfaction = scenario.getInitialResidentSatisfaction();
        int satisfactionDeclinePerYear = scenario.getAverageSatisfactionDeclinePerYear();
        int satisfactionIncrease = scenario.getSatisfactionIncrease();
        int[] decadeSatisfaction = satisfactionPerDecade(startSatisfaction, satisfactionDeclinePerYear, renovationTimeStamps, lifetime, satisfactionIncrease, unforeseenSatisfactionDecrease, decadeOfUnforeseenEvent);


        int architecturalQuality = scenario.getArchitecturalQuality();
        int sustainabilityScore = sustainabilityScore(costPerResidentPerYear, emissionsPerResidentPerYear, wastePerResidentPerYear, decadeSatisfaction, architecturalQuality);

        if (catastropheTimeStamp == lifetime && fatalCatastrophe) {
            System.out.println("Fatal catastrophe after " + catastropheTimeStamp + " years");
        } else if (catastropheTimeStamp < lifetime && !fatalCatastrophe) {
            System.out.println("Non-fatal catastrophe after " + catastropheTimeStamp + " years");
        }
        System.out.println("Sustainability score: " + sustainabilityScore);

        return new ScenarioResults(costPerResidentPerYear, costPerResidentPerYearPerDecade, emissionsPerResidentPerYear, wastePerResidentPerYear, decadeSatisfaction, catastropheTimeStamp, lifetime, sustainabilityScore, renovationTimeStamps, fatalCatastrophe, architecturalQuality, reusedEmmission, reusedCosts);
    }


    /**
     * Computes the lifetime of the building based on the scenario and catastrophe timestamp.
     *
     * @param scenario             The scenario being simulated.
     * @param catastropheTimeStamp The year a potential catastrophe occurs.
     * @return The actual lifetime of the building.
     */
    public int computeLifetime(Scenario scenario, int catastropheTimeStamp) {
        return Math.min(scenario.getLifetime(), catastropheTimeStamp);
    }

    /**
     * Computes total waste per resident per year based on renovations, lifetime, and possible catastrophes.
     *
     * @param scenario             the building scenario.
     * @param renovationTimeStamps timestamps of renovations.
     * @param lifetime             the total lifetime of the building.
     * @param fatalCatastrophe     whether the catastrophe is fatal.
     * @param catastropheTimeStamp the year a catastrophe occurs.
     * @return the waste produced per resident per year.
     */
    public int totalWastePerYearPerResident(Scenario scenario, int[] renovationTimeStamps, int lifetime, boolean fatalCatastrophe, int catastropheTimeStamp, int unforeseenWasteIncrease) {
        int waste = totalWaste(scenario, lifetime, renovationTimeStamps, fatalCatastrophe, catastropheTimeStamp, unforeseenWasteIncrease);
        if (lifetime == 0) {
            int lebensdauer = 1;
            return waste / (scenario.getNumberOfResidents() * lebensdauer);
        } else {
            return waste / (scenario.getNumberOfResidents() * lifetime);
        }
    }

    /**
     * Computes the total waste produced by the building during its lifetime.
     *
     * @param scenario             the building scenario.
     * @param lifetime             the total lifetime of the building.
     * @param renovationTimeStamps timestamps of renovations.
     * @param fatalCatastrophe     whether a catastrophe occurs and is fatal.
     * @param catastropheTimeStamp the year of the catastrophe.
     * @return the total waste produced by the building.
     */
    private int totalWaste(Scenario scenario, int lifetime, int[] renovationTimeStamps, boolean fatalCatastrophe, int catastropheTimeStamp, int unforeseenWasteIncrease) {
        int waste = 0;
        for (int renovationTimeStamp : renovationTimeStamps) {     //Nur die Renovierungen, die innerhalb der Lebenszeit stattfinden, werden berücksichtigt
            if (renovationTimeStamp < lifetime) {
                waste += scenario.getRenovationWaste();
            }
        }
        if (!fatalCatastrophe && catastropheTimeStamp < lifetime) {  //In case of a catastrophe, an intensive renovation is due
            waste += scenario.getRenovationWaste() * 2;
        }
        waste += scenario.getDemolitionWaste();
        waste += unforeseenWasteIncrease;
        return waste;

    }

    /**
     * Calculates the total cost per resident per year during the building's lifetime.
     *
     * @param scenario             The scenario being simulated.
     * @param renovationTimeStamps The timestamps of renovations.
     * @param lifetime             The lifetime of the building.
     * @param fatalCatastrophe     Indicates whether a fatal catastrophe has occurred
     * @param catastropheTimeStamp The timestamp of when the catastrophe occurred
     * @return The cost per resident per year.
     */
    public int totalCostPerResidentPerYear(Scenario scenario, int[] renovationTimeStamps, int lifetime, boolean fatalCatastrophe, int catastropheTimeStamp, int unforeseenCostIncrease, int reusedCosts) {
        int cost = 0;
        for (int renovationTimeStamp : renovationTimeStamps) {     //Nur die Renovierungen, die innerhalb der Lebenszeit stattfinden, werden berücksichtigt
            if (renovationTimeStamp < lifetime) {
                cost += scenario.getRenovationCosts();
            }
        }
        if (!fatalCatastrophe && catastropheTimeStamp < lifetime) {  //In case of a catastrophe, an intensive renovation is due
            cost += scenario.getRenovationCosts() * 2;
        }
        cost += (lifetime + 1) * scenario.getOperatingCosts() + scenario.getConstructionCosts() + scenario.getDemolitionCosts() + unforeseenCostIncrease;
        cost -=  reusedCosts;
        if (lifetime == 0) {
            int lebensdauer = 1;
            return cost / (scenario.getNumberOfResidents() * lebensdauer);
        } else {
            return cost / (scenario.getNumberOfResidents() * lifetime);
        }
    }

    /**
     * Calculates the cost per resident per year for each decade of the building's lifetime.
     *
     * @param scenario             The scenario being simulated.
     * @param renovationTimeStamps The timestamps of renovations.
     * @param lifetime             The lifetime of the building.
     * @param decades              The number of decades the building lasts.
     * @return The cost per resident per year for each decade.
     */
    private int[] yearlyCostPerResidentPerDecade(Scenario scenario, int[] renovationTimeStamps, int lifetime, int decades, boolean fatalCatastrophe, int catastropheTimeStamp, int unforeseenCostIncrease, int decadeOfUnforeseenEvent, int reusedCosts) {
        int[] totalCostPerDecade = new int[decades];
        //Match construction cost to each decade
        for (int renovationTimeStamp : renovationTimeStamps) {     //Nur die Renovierungen, die innerhalb der Lebenszeit stattfinden, werden berücksichtigt
            if (renovationTimeStamp < lifetime) {
                int decade = renovationTimeStamp / 10;
                totalCostPerDecade[decade] += scenario.getRenovationCosts();
            }
        }
        if (!fatalCatastrophe && catastropheTimeStamp < lifetime) {  //In case of a catastrophe, an intensive renovation is due
            int decade = (catastropheTimeStamp) / 10;
            totalCostPerDecade[decade] += scenario.getRenovationCosts() * 2;
        }

        //Construction cost in first and demolition cost in last decade
        totalCostPerDecade[0] += scenario.getConstructionCosts();
        totalCostPerDecade[decades - 1] += scenario.getDemolitionCosts();
        totalCostPerDecade[decades - 1] -= reusedCosts;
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

        costPerDecadePerYear[decadeOfUnforeseenEvent] += unforeseenCostIncrease;
        return costPerDecadePerYear;
    }

    /**
     * Calculates total emissions per resident per year during the building's lifetime.
     *
     * @param scenario             The scenario being simulated.
     * @param renovationTimeStamps The timestamps of renovations.
     * @param lifetime             The lifetime of the building.
     * @return The emissions per resident per year.
     */
    public int totalEmissionsPerResidentPerYear(Scenario scenario, int[] renovationTimeStamps, int lifetime, boolean fatalCatastrophe, int catastropheTimeStamp, int unforeseenEmissionIncrease, int reusedEmission) {
        int emissions = 0;
        for (int renovationTimeStamp : renovationTimeStamps) {     //Nur die Renovierungen, die innerhalb der Lebenszeit stattfinden, werden berücksichtigt
            if (renovationTimeStamp < lifetime) {
                emissions += scenario.getRenovationEmissions();
            }
        }
        if (!fatalCatastrophe && catastropheTimeStamp < lifetime) {  //In case of a catastrophe, an intensive renovation is due
            emissions += scenario.getRenovationEmissions() * 2;
        }
        emissions += (lifetime + 1) * scenario.getOperatingEmissions() + scenario.getConstructionEmissions() + scenario.getDemolitionEmissions() + unforeseenEmissionIncrease;
        emissions -=  - reusedEmission;
        if (lifetime == 0) {
            int lebensdauer = 1;
            return emissions / (scenario.getNumberOfResidents() * lebensdauer);
        } else {
            return emissions / (scenario.getNumberOfResidents() * lifetime);
        }
    }

    /**
     * Prints the results of the simulation including costs, emissions, waste, and satisfaction metrics.
     *
     * @param result The results of the simulation containing cost per Resident per year,
     *               cost per Resident per year per decade,emissions per Resident per year,
     *               waste per Resident per year, satisfaction per Resident per decade,
     *               catastrophe timestamp and lifetime.
     */
    private void printScenario(ScenarioResults result, int sumOfUnforeseenEvents, int simulationruns) {
        System.out.println("----------------------------\n----------------------------");
        System.out.println("Average scenario results:");
        System.out.println("Cost per resident per year: " + result.getCostPerResidentPerYear());
        if (result.getCatastropheTimeStamp() == result.getLifetime() && result.isFatalCatastrophe()) {
            System.out.println("Fatal catastrophe after " + result.getCatastropheTimeStamp() + " years");
        } else if (result.getCatastropheTimeStamp() < result.getLifetime() && !result.isFatalCatastrophe()) {
            System.out.println("Non-fatal catastrophe after " + result.getCatastropheTimeStamp() + " years");
        } else {
            System.out.println("No catastrophe during the lifetime of the building");
        }
        if (result.getCatastropheTimeStamp() == result.getLifetime()) {
            System.out.println("Catastrophe after " + result.getCatastropheTimeStamp() + " years");
        }
        for (int i = 0; i < result.getRenovationTimeStamps().length; i++) {
            if (result.getRenovationTimeStamps()[i] < result.getLifetime()) {
                System.out.println("Renovation " + (i + 1) + " in year: " + result.getRenovationTimeStamps()[i]);
            }
        }
        System.out.println("Lifetime of the building: " + result.getLifetime() + " years");

        int[] costPerResidentPerYearPerDecade = result.getCostPerResidentPerYearPerDecade();
        for (int i = 0; i < costPerResidentPerYearPerDecade.length; i++) {
            System.out.println("Cost per resident per year in decade " + (i + 1) + ": " + costPerResidentPerYearPerDecade[i]);

        }
        System.out.println("CO2 emissions per year per resident: " + String.format("%.3f", result.getEmissionsPerResidentPerYear() / 1000.0) + " in t");

        System.out.println("Waste per year per resident: " + result.getWastePerResidentPerYear());
        int[] satisfactionPerResidentPerDecade = result.getDecadeSatisfaction();
        for (int i = 0; i < satisfactionPerResidentPerDecade.length; i++) {
            System.out.println("Satisfaction of residents in decade " + (i + 1) + ": " + satisfactionPerResidentPerDecade[i]);
        }
        System.out.println(sumOfUnforeseenEvents +" unforeseen events, in "+ simulationruns + " simulation runs.");

        System.out.println("Architectural Quality: " + result.getArchitecturalQuality());

        int sustainabilityScore = sustainabilityScore(result.getCostPerResidentPerYear(), result.getEmissionsPerResidentPerYear(), result.getWastePerResidentPerYear(), satisfactionPerResidentPerDecade, result.getArchitecturalQuality());
        System.out.println("Over all sustainability score: " + sustainabilityScore);
        System.out.println("----------------------------\n----------------------------");
    }

    /**
     * Checks if a given value is present in an array.
     *
     * @param array the array to search
     * @param value the value to find
     * @return true if the value is found, otherwise false
     */
    private boolean contains(int[] array, int value) {
        for (int i : array) {
            if (i == value) {
                return true;
            }
        }
        return false;
    }

    /**
     * Calculates resident satisfaction for each decade based on initial satisfaction,
     * annual satisfaction decline, renovation timestamps, lifetime, and satisfaction
     * increase from renovations.
     *
     * @param startSatisfaction              initial satisfaction of residents
     * @param satisfactionDeclinePerYear     percentage of decline in satisfaction each year
     * @param renovationTimeStamps           array of years when renovations occur
     * @param lifetime                       total lifespan of the building
     * @param renovationSatisfactionIncrease increase in satisfaction after a renovation
     * @return an array of average satisfaction values for each decade
     */
    private int[] satisfactionPerDecade(int startSatisfaction, int satisfactionDeclinePerYear, int[] renovationTimeStamps, int lifetime, int renovationSatisfactionIncrease, int unforeseenSatisfactionDecrease, int decadeOfUnforeseenEvent) {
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

        decadeSatisfaction[decadeOfUnforeseenEvent] -= unforeseenSatisfactionDecrease;
        return decadeSatisfaction;
    }

    /**
     * Computes the average satisfaction from an array of yearly satisfaction values.
     *
     * @param yearlySatisfaction array of satisfaction values for the year
     * @return the average satisfaction as an integer
     */
    private int computeDecadeSatisfaction(double[] yearlySatisfaction) {
        double length = yearlySatisfaction.length;
        double sum = 0;
        for (double v : yearlySatisfaction) {
            sum += v;
        }
        return (int) (sum / length);
    }

    /**
     * Calculates the sustainability score based on costs, emissions, waste, and resident satisfaction.
     *
     * @param costPerResidentPerYear           annual cost per resident
     * @param emissionsPerResidentPerYear      annual emissions per resident
     * @param wastePerResidentPerYear          annual waste per resident
     * @param satisfactionPerResidentPerDecade array of average satisfaction per decade
     * @return a sustainability score ranging from 1 to 100
     */
    private int sustainabilityScore(int costPerResidentPerYear, int emissionsPerResidentPerYear, int wastePerResidentPerYear, int[] satisfactionPerResidentPerDecade, int architecturalQuality) {
        // weighting of the factors
        double w1 = 0.3;  // weighting the costs
        double w2 = 0.3;  // weighting the emissions
        double w3 = 0.2;  // weighting the waste
        double w4 = 0.1;  // weighting the satisfaction
        double w5 = 0.1; // weighting the architecturalQuality

        // Max values
        double maxCost = 20000;
        double maxEmissions = 2000;
        double maxWaste = 500;
        double maxSatisfaction = 100;
        double maxArchitecturalQuality = 100;

        // Normalize the factors
        double normalizedCost = Math.min(costPerResidentPerYear / maxCost, 1.0);
        double normalizedEmissions = Math.min(emissionsPerResidentPerYear / maxEmissions, 1.0);
        double normalizedWaste = Math.min(wastePerResidentPerYear / maxWaste, 1.0);
        double normalizedArchitecturalQuality = Math.min(architecturalQuality / maxArchitecturalQuality, 1.0);

        // Compute average satisfaction
        int averageSatisfaction = 0;
        for (int satisfaction : satisfactionPerResidentPerDecade) {
            averageSatisfaction += satisfaction;
        }
        averageSatisfaction /= satisfactionPerResidentPerDecade.length;
        double normalizedSatisfaction = Math.min(averageSatisfaction / maxSatisfaction, 1.0);

        // Calculate score
        double score = w1 * (1.0 - normalizedCost)
                + w2 * (1.0 - normalizedEmissions)
                + w3 * (1.0 - normalizedWaste)
                + w4 * normalizedSatisfaction
                + w5 * normalizedArchitecturalQuality;

        score = score * 99 + 1;  // Scale score [1, 100]
        return (int) Math.round(score);
    }
}
