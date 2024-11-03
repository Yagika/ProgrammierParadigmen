package test.java.unforeseenEvents;

import org.junit.Test;
import org.junit.jupiter.api.BeforeEach;
import src.main.java.unforeseenEvents.UnforeseenEvent;
import src.main.java.unforeseenEvents.UnforeseenEventsStore;

import java.util.Map;

import static org.junit.Assert.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Test class for the {@link UnforeseenEventsStore} class.
 *
 * This class contains unit tests to verify the functionality of the
 * {@link UnforeseenEventsStore} class, particularly the generation
 * of unforeseen events during simulations.
 */

public class UnforeseenEventsStoreTest {

    private UnforeseenEventsStore unforeseenEventsStore;

    /**
     * Tests that the {@link UnforeseenEventsStore} generates the expected
     * number of unforeseen events for 1500 simulations. This method checks
     * if the total number of events falls within an acceptable deviation
     * from the expected counts of small, medium, and large events.
     */
    @Test
    public void testUnforeseenEventsStoreEventsGeneratedCorrectly() {
        unforeseenEventsStore = new UnforeseenEventsStore(1500);
        int numberOfEvents = unforeseenEventsStore.getUnforeseenEvents().size();

        int smallExpectedEvents = 300;
        int mediumExpectedEvents = 150;
        int largeExpectedEvents = (int)37.5;
        int expectedEvents = smallExpectedEvents + mediumExpectedEvents + largeExpectedEvents;

        int deviation = 40;


        // Assert that some events were generated for each type
        assertTrue(numberOfEvents >= expectedEvents - deviation &&
                numberOfEvents <= expectedEvents + deviation,
                "There should be between "+ (expectedEvents-deviation)+ " and " + (expectedEvents + deviation)+ " events, but there are "+ numberOfEvents+".");

    }

}
