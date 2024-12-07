package test.java.unforeseenEvents;

import org.junit.Test;
import src.main.java.unforeseenEvents.Earthquake;
import src.main.java.unforeseenEvents.Flood;
import src.main.java.unforeseenEvents.Hurricane;
import src.main.java.unforeseenEvents.UnforeseenEvent;

import static org.junit.Assert.assertTrue;

/**
 * Test class for the UnforeseenEvent class, designed to test the generation of
 * unforeseen events with varying strengths. These tests check whether the increases
 * in waste, costs, emissions, and satisfaction loss are within the expected deviations.
 */
public class UnforeseenEventTest {
    /**
     * Tests the generation of unforeseen events with low strength (0).
     * This test verifies whether the average values for waste, costs, emissions,
     * and satisfaction loss are within the expected deviations.
     */
    @Test
    public void generateNewUnforeseenEventsWithLowStrength(){
        int numberOfEvents = 1500;

        int wasteSum = 0;
        int emissionSum = 0;
        int satisfactionSum = 0;
        int costSum = 0;

        for (int i = 0; i < numberOfEvents; i++) {
            UnforeseenEvent event = new Hurricane(0);
            wasteSum = wasteSum + event.getWasteIncrease();
            emissionSum = emissionSum + event.getEmissionIncrease();
            satisfactionSum = satisfactionSum + event.getSatisfactionDecrease();
            costSum = costSum + event.getCostIncrease();
        }

        int averageWaste = wasteSum / numberOfEvents;
        int averageEmission = emissionSum / numberOfEvents;
        int averageSatisfaction = satisfactionSum / numberOfEvents;
        int averageCost = costSum / numberOfEvents;

        int baseWaste = 100;
        int baseCost = 2000;
        int baseSatisfactionDecrease = 15;
        int baseEmission = 100;

        double wasteDeviation = baseWaste * 0.25 * 1;
        double costDeviation = baseCost * 0.2 * 1;
        double satisfactionDeviation = baseSatisfactionDecrease * 0.3 * 1;
        double emissionDeviation = baseEmission * 0.3 * 1;

        assertTrue("The average Waste should be within the expected deviation, but was " + averageWaste ,
                averageWaste >= baseWaste - wasteDeviation
                        && averageWaste <= baseWaste + wasteDeviation);
        assertTrue("The average Emission should be within the expected deviation, but was " + averageEmission ,
                averageEmission >= baseEmission - emissionDeviation
                        && averageEmission <= baseEmission + emissionDeviation);
        assertTrue("The average Satisfaction decrease should be within the expected deviation, but was " + averageSatisfaction ,
                averageSatisfaction >= baseSatisfactionDecrease - satisfactionDeviation
                        && averageSatisfaction <= baseSatisfactionDecrease + satisfactionDeviation);
        assertTrue("The average Cost should be within the expected deviation, but was " + averageCost ,
                averageCost >= baseCost - costDeviation
                        && averageCost <= baseCost + costDeviation);
    }

    /**
     * Tests the generation of unforeseen events with medium strength (1).
     * This test verifies whether the average values for waste, costs, emissions,
     * and satisfaction loss are within the expected deviations.
     */
    @Test
    public void generateNewUnforeseenEventsWithMediumStrength(){
        int numberOfEvents = 1500;

        int wasteSum = 0;
        int emissionSum = 0;
        int satisfactionSum = 0;
        int costSum = 0;

        for (int i = 0; i < numberOfEvents; i++) {
            UnforeseenEvent event = new Flood(0);
            wasteSum = wasteSum + event.getWasteIncrease();
            emissionSum = emissionSum + event.getEmissionIncrease();
            satisfactionSum = satisfactionSum + event.getSatisfactionDecrease();
            costSum = costSum + event.getCostIncrease();
        }

        int averageWaste = wasteSum / numberOfEvents;
        int averageEmission = emissionSum / numberOfEvents;
        int averageSatisfaction = satisfactionSum / numberOfEvents;
        int averageCost = costSum / numberOfEvents;

        int baseWaste = 300;
        int baseCost = 5000;
        int baseSatisfactionDecrease = 20;
        int baseEmission = 400;

        double wasteDeviation = baseWaste * 0.5 * 1;
        double costDeviation = baseCost * 0.4 * 1;
        double satisfactionDeviation = baseSatisfactionDecrease * 0.2 * 1;
        double emissionDeviation = baseEmission * 0.3 * 1;

        assertTrue("The average Waste should be within the expected deviation, but was " + averageWaste ,
                averageWaste >= baseWaste - wasteDeviation
                        && averageWaste <= baseWaste + wasteDeviation);
        assertTrue("The average Emission should be within the expected deviation, but was " + averageEmission ,
                averageEmission >= baseEmission - emissionDeviation
                        && averageEmission <= baseEmission + emissionDeviation);
        assertTrue("The average Satisfaction decrease should be within the expected deviation, but was " + averageSatisfaction ,
                averageSatisfaction >= baseSatisfactionDecrease - satisfactionDeviation
                        && averageSatisfaction <= baseSatisfactionDecrease + satisfactionDeviation);
        assertTrue("The average Cost should be within the expected deviation, but was " + averageCost ,
                averageCost >= baseCost - costDeviation
                        && averageCost <= baseCost + costDeviation);
    }

    /**
     * Tests the generation of unforeseen events with high strength (2).
     * This test verifies whether the average values for waste, costs, emissions,
     * and satisfaction loss are within the expected deviations.
     */
    @Test
    public void generateNewUnforeseenEventsWithLargeStrength(){
        int numberOfEvents = 1500;

        int wasteSum = 0;
        int emissionSum = 0;
        int satisfactionSum = 0;
        int costSum = 0;

        for (int i = 0; i < numberOfEvents; i++) {
            UnforeseenEvent event = new Earthquake(0);
            wasteSum = wasteSum + event.getWasteIncrease();
            emissionSum = emissionSum + event.getEmissionIncrease();
            satisfactionSum = satisfactionSum + event.getSatisfactionDecrease();
            costSum = costSum + event.getCostIncrease();
        }

        int averageWaste = wasteSum / numberOfEvents;
        int averageEmission = emissionSum / numberOfEvents;
        int averageSatisfaction = satisfactionSum / numberOfEvents;
        int averageCost = costSum / numberOfEvents;

        int baseWaste = 500;
        int baseCost = 10000;
        int baseSatisfactionDecrease = 30;
        int baseEmission = 600;

        double wasteDeviation = baseWaste * 0.4 * 1;
        double costDeviation = baseCost * 0.3 * 1;
        double satisfactionDeviation = baseSatisfactionDecrease * 0.3 * 1;
        double emissionDeviation = baseEmission * 0.2 * 1;

        assertTrue("The average Waste should be within the expected deviation, but was " + averageWaste ,
                averageWaste >= baseWaste - wasteDeviation
                        && averageWaste <= baseWaste + wasteDeviation);
        assertTrue("The average Emission should be within the expected deviation, but was " + averageEmission ,
                averageEmission >= baseEmission - emissionDeviation
                        && averageEmission <= baseEmission + emissionDeviation);
        assertTrue("The average Satisfaction decrease should be within the expected deviation, but was " + averageSatisfaction ,
                averageSatisfaction >= baseSatisfactionDecrease - satisfactionDeviation
                        && averageSatisfaction <= baseSatisfactionDecrease + satisfactionDeviation);
        assertTrue("The average Cost should be within the expected deviation, but was " + averageCost ,
                averageCost >= baseCost - costDeviation
                        && averageCost <= baseCost + costDeviation);
    }
}
