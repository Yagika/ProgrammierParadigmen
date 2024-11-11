package src.main.java.simulation;

import src.main.java.material.model.Material;
import src.main.java.material.model.ReusableMaterial;
import src.main.java.scenarios.Scenario;
import src.main.java.statistics.Statistics;
import src.main.java.unforeseenEvents.UnforeseenEvent;
import src.main.java.unforeseenEvents.UnforeseenEventsStore;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

/**
 * Simulation is the main class that performs all calculations for a building scenario.
 * This class simulates the lifecycle of a building scenario by calculating and evaluating costs,
 * emissions, waste, and resident satisfaction.
 * OBJECT-ORIENTED, because it encapsulates the simulation logic in a class and provides a method to run the simulation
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
     * PRECONDITION: given a valid scenario and a positive number of simulation runs.
     * POSTCONDITION: all scenario runs are simulated and a sustainability score is printed.
     *                       The simulation with the average sustainability score is computed and printed with details.
     *
     * STYLE: PARALLEL PROGRAMMING, because it uses parallel streams to run multiple simulation threads concurrently.
     */
    public void runSimulation(Scenario scenario, int simulationRuns) {
        scenario.initiate();
        System.out.println("----------------------------");
        System.out.println("Simulating " + scenario.getName());
        //ScenarioResults[] results = new ScenarioResults[simulationRuns]; TODO remove
        UnforeseenEventsStore unforeseenEventsStore = new UnforeseenEventsStore(simulationRuns);
        Map<Integer,UnforeseenEvent> unforeseenEvents = unforeseenEventsStore.getUnforeseenEvents();
        List<SimulationThread> threads = new ArrayList<>();

        for (int i = 0; i < simulationRuns; i++) {
            UnforeseenEvent unforeseenEvent = unforeseenEvents.get(i);
            threads.add(new SimulationThread(scenario, unforeseenEvent));
        }

        // STYLE: Parallel
        threads.parallelStream().forEach(Thread::start);

        // wait for all threads to finish
        threads.forEach(thread -> {
            try {
                thread.join();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        });

        // collect results from all threads
        ScenarioResults[] results = threads.stream()
                .map(SimulationThread::getResult)
                .toArray(ScenarioResults[]::new);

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

        int sustainabilityScore = result.getSustainabilityScore();
        System.out.println("Over all sustainability score: " + sustainabilityScore);
        System.out.println("----------------------------\n----------------------------");
    }
}
