package src.main.java.unforeseenEvents;

import src.main.java.statistics.Statistics;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * MAIN CLASS Author: Larissa.
 * <p>
 * JAVA DOC Author: Yana.
 * <p>
 * STYLE: OBJECT-ORIENTED
 * <p>
 * A store for unforeseen events that occur during simulations.
 * This class generates and manages a collection of unforeseen events
 * based on defined intervals for small, medium, and large events.
 * <p>
 * GOOD: Models event storage and generation well with randomness.
 * BAD: Redundant recalculations of event intervals in the loop.
 * ERROR: Lack of input validation for simulationRuns.
 * SOLUTION: Remove redundant recalculations of intervals.
 * SOLUTION: Add input validation for simulationRuns.
 */
public class UnforeseenEventsStore {
    private Map<Integer, UnforeseenEvent> unforeseenEvents;
    Statistics statistics = new Statistics();


    /**
     * Constructs an UnforeseenEventsStore with a specified number of simulation runs.
     * <p>
     * The constructor initializes a map to hold unforeseen events and populates it
     * based on randomly determined intervals for small, medium, and large events.
     * <p>
     * PRECONDITIONS: simulationRuns must be a positive integer.
     * POSTCONDITIONS: Events are stored in the `unforeseenEvents` map, indexed by simulation run.
     *
     * @param simulationRuns the total number of simulation runs to determine unforeseen events.
     */
    public UnforeseenEventsStore(int simulationRuns) {
        unforeseenEvents = new HashMap<>();

        int smallEventInterval = statistics.calculateRandomNumberWithDeviation(5, 1);
        int mediumEventInterval = statistics.calculateRandomNumberWithDeviation(10, 3);
        int largeEventInterval = statistics.calculateRandomNumberWithDeviation(40, 7);

        for (int i = 0; i < simulationRuns; i++) {
            if (smallEventInterval == 0) {
                unforeseenEvents.put(i, new UnforeseenEvent(0));
                smallEventInterval = statistics.calculateRandomNumberWithDeviation(5, 1);
            }
            if (mediumEventInterval == 1) {
                unforeseenEvents.put(i, new UnforeseenEvent(1));
                mediumEventInterval = statistics.calculateRandomNumberWithDeviation(10, 3);
            }
            if (largeEventInterval == 0) {
                unforeseenEvents.put(i, new UnforeseenEvent(2));
                largeEventInterval = statistics.calculateRandomNumberWithDeviation(40, 7);
            }

            smallEventInterval--;
            mediumEventInterval--;
            largeEventInterval--;
        }
    }


    /**
     * Returns a map of unforeseen events, where the key is an integer representing
     * the simulation run index, and the value is the corresponding UnforeseenEvent.
     * <p>
     * PRECONDITIONS: The unforeseenEvents map must have been initialized by calling the constructor.
     * POSTCONDITIONS: Returns the map of unforeseen events generated during simulation.
     *
     * @return a Map containing the unforeseen events indexed by their run number. Map can be empty.
     */
    public Map<Integer, UnforeseenEvent> getUnforeseenEvents() {
        return unforeseenEvents;
    }


}
