package src.main.java.unforeseenEvents;

import src.main.java.statistics.Statistics;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class UnforeseenEventsStore {
    private Map<Integer, UnforeseenEvent> unforeseenEvents;
   Statistics statistics = new Statistics();


    public UnforeseenEventsStore(int simulationRuns) {
        unforeseenEvents = new HashMap<>();

        int smallEventInterval = statistics.calculateRandomNumberWithDeviation(5, 1);
        int mediumEventInterval = statistics.calculateRandomNumberWithDeviation(10, 3);
        int largeEventInterval = statistics.calculateRandomNumberWithDeviation(40, 7);

        for (int i = 0; i < simulationRuns; i++) {
            if(smallEventInterval == 0){
                unforeseenEvents.put(i, new UnforeseenEvent(0));
                smallEventInterval = statistics.calculateRandomNumberWithDeviation(5, 1);
            }
            if(mediumEventInterval == 1){
                unforeseenEvents.put(i, new UnforeseenEvent(1));
                mediumEventInterval = statistics.calculateRandomNumberWithDeviation(10, 3);
            }
            if(largeEventInterval == 0){
                unforeseenEvents.put(i, new UnforeseenEvent(2));
                largeEventInterval = statistics.calculateRandomNumberWithDeviation(40, 7);
            }

            smallEventInterval --;
            mediumEventInterval --;
            largeEventInterval --;
        }
    }


    public Map<Integer, UnforeseenEvent> getUnforeseenEvents() {
        return unforeseenEvents;
    }
}
