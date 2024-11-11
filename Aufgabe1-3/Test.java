import org.junit.runner.JUnitCore;
import org.junit.runner.Result;
import org.junit.runner.notification.Failure;
import src.main.java.scenarios.BuildScenario;

import src.main.java.scenarios.Scenario;
import src.main.java.simulation.Simulation;
import src.main.java.statistics.Statistics;
import test.java.architecture.ArchitecturalQualityTest;
import test.java.scenarios.BuildScenarioTest;
import test.java.scenarios.DynamicScenarioTest;
import test.java.simulation.SimulationThreadTest;
import test.java.statistics.StatisticsTest;
import test.java.unforeseenEvents.UnforeseenEventTest;
import test.java.unforeseenEvents.UnforeseenEventsStoreTest;


/**
 * ### Aufgabe1 ###
 * Arbeitsteilung
 * Je Arbeitspaket ist der Hauptverantwortliche genannt. Die anderen Gruppenmitglieder haben den Hauptverantwortlichen unterstützt.
 *  Grundstruktur: Moritz, Yana und Larissa
 *  Scenarios:
 *      HighQuality: Larissa
 *      Minimal: Larissa
 *      Ecological: Larissa
 *  ScenarioTests:
 *      HighQuality: Yana
 *      Minimal: Larissa
 *      Ecological: Yana
 *  Simulation: Moritz
 *  SimulationTest: Moritz
 *  Statistics: Moritz und Larissa
 *  statisticsTest: Larissa
 *  Kommentare: Yana
 *
 * ### Aufgabe2 ###
 * Arbeitsteilung
 * Je Arbeitspaket ist der Hauptverantwortliche genannt. Die anderen Gruppenmitglieder haben den Hauptverantwortlichen unterstützt.
 *  Konzept: Moritz, Yana und Larissa
 *  Erweiterung und Parametrisierung der Szenarien:
 *      Scenarios:
 *          BuildScenario: Yana
 *          DynamicScenario: Yana
 *      Architecture:
 *          ArchitecturalQuality: Larissa
 *      UnforeseenEvents:
 *          UnforeseenEventsStoreTest: Larissa
 *          UnforeseenEventsTest: Larissa
 *  Einbindung einer Materialdatenbank und Materialberechnung:
 *      Material: Moritz
 *  Tests:
 *      Architecture:
 *          ArchitecturalQualityTest: Larissa
 *      Scenarios:
 *          BuildScenarioTest: Yana, Moritz
 *          DynamicScenarioTest: Yana
 *      UnforeseenEvents:
 *          UnforeseenEventsStoreTest: Larissa
 *          UnforeseenEventsTest: Larissa
 *
 *
 *
 * ### Aufgabe3 ###
 * Arbeitsteilung
 * Je Arbeitspaket ist der Hauptverantwortliche genannt. Die anderen Gruppenmitglieder haben den Hauptverantwortlichen unterstützt.
 *  Verschiedene Programmierstile umsetzen:
 *      Prozedural (Reusable Material): Larissa
 *      Parallel (SimulationThread): Moritz
 *      Funktional (ScenerioCalculation): Yana
 *
 *  Kommentare und Umsetzung von Design-by-Contract:
 *      ArchitectureQuality: Moritz
 *      Material: Yana
 *      Scenarios: Larissa
 *      Simulation:
 *          ScenerioResults: Larissa
 *          Simulation: Moritz
 *          SimulationThread: Moritz
 *      Statistics: Larissa
 *      UnforeseenEvents: Moritz
 */

/**
 * The Test class runs simulations for different building scenarios:
 * Minimal, Ecological, and High Quality, initializing the necessary
 * components and executing each scenario a specified number of times.
 */
public class Test {
    public static void main(String[] args) {
        //Startet die Simulationen.
        int simulationen = 15;
        Statistics statistics = new Statistics();
        Simulation simulation = new Simulation(statistics);
        BuildScenario scenarioBuilder = new BuildScenario();
            //Simulating Minimal Scenario
        Scenario MinimalScenario = scenarioBuilder.createScenario("Minimal-Scenario");
        simulation.runSimulation(MinimalScenario, simulationen);

            //Simulating Ecological Scenario
        Scenario EcologicalScenario = scenarioBuilder.createScenario("Ecological-Scenario");
        simulation.runSimulation(EcologicalScenario, simulationen);

            //Simulating High Quality Scenario
        Scenario HighQualityScenario = scenarioBuilder.createScenario("High-Quality-Scenario");
        simulation.runSimulation(HighQualityScenario, simulationen);


        System.out.println("Tests werden ausgeführt...");

        runTests(ArchitecturalQualityTest.class);
        runTests(BuildScenarioTest.class);
        runTests(DynamicScenarioTest.class);
        runTests(StatisticsTest.class);
        runTests(SimulationThreadTest.class);
        runTests(UnforeseenEventsStoreTest.class);
        runTests(UnforeseenEventTest.class);
    }
    /**
     * Führt die JUnit-Tests für die angegebene Testklasse aus und gibt die Ergebnisse aus.
     *
     * @param testClass Die Testklasse, deren Tests ausgeführt werden sollen.
     *                  Diese Klasse sollte Testmethoden enthalten, die mit JUnit-Anmerkungen wie @Test markiert sind.
     */
    private static void runTests(Class<?> testClass) {
        Result result = JUnitCore.runClasses(testClass);

        for (Failure failure : result.getFailures()) {
            System.out.println(failure.toString());
        }

        System.out.println("Alle Tests erfolgreich für " + testClass.getSimpleName() + ": " + result.wasSuccessful());
    }
}


