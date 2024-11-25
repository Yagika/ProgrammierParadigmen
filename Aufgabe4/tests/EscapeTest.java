/*
package tests;
import types.*;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class EscapeTest {
        public static void main(String[] args) {
            testSpace();
            testIteratorWithoutLiftAndExit();
            testIteratorWithLift();
            testIteratorWithoutPublicRoadWhenEntering();
            testFindAlternativeRouteWithoutLift();
            testRouteTooLong();
        }

        public static void testSpace() {
            Space room = new Room("Room 101", 20,1,2);
            List<Circulation> route = new ArrayList<>();
            route.add(new PureCirculation("Main Hallway", 50));
            Escape escapePlan = new Escape(room, route);

            Space result = escapePlan.space();

            if (result.equals(room)) {
                System.out.println("testSpace passed");
            } else {
                System.out.println("testSpace failed");
            }
        }

        public static void testIteratorWithoutLiftAndExit() {
            Space room = new Room("Room 101", 20,3,2);
            List<Circulation> route = new ArrayList<>();
            route.add(new PureCirculation("Main Hallway", 50));
            route.add(new PureCirculation("Staircase", 30));
            route.add(new PublicRoad("Main Street", 200, "asphalt"));

            Escape escapePlan = new Escape(room, route);

            Iterator<Circulation> iterator = escapePlan.iterator(false, false);
            List<Circulation> actualRoute = new ArrayList<>();
            while (iterator.hasNext()) {
                actualRoute.add(iterator.next());
            }

            if (actualRoute.equals(route)) {
                System.out.println("testIteratorWithoutLiftAndExit passed");
            } else {
                System.out.println("testIteratorWithoutLiftAndExit failed");
            }
        }

        public static void testIteratorWithLift() {
            Space room = new Room("Room 101", 20,1,2);
            List<Circulation> route = new ArrayList<>();
            route.add(new PureCirculation("Main Hallway", 50));
            route.add(new PureCirculation("Staircase", 30));
            route.add(new PublicRoad("Main Street", 200, "asphalt"));

            Escape escapePlan = new Escape(room, route);

            // Adding a lift and enabling lift inclusion
            Lift lift = new Lift("Emergency Lift", 5, 100);
            escapePlan.addCirculation(lift);
            escapePlan.setIncludeLift(true);

            Iterator<Circulation> iterator = escapePlan.iterator(true, false);
            List<Circulation> actualRoute = new ArrayList<>();
            while (iterator.hasNext()) {
                actualRoute.add(iterator.next());
            }

            // Check if lift is included in the route
            if (actualRoute.contains(lift)) {
                System.out.println("testIteratorWithLift passed");
            } else {
                System.out.println("testIteratorWithLift failed");
            }
        }

        public static void testIteratorWithoutPublicRoadWhenEntering() {
            Space room = new Room("Room 101", 20,1,2);
            List<Circulation> route = new ArrayList<>();
            route.add(new PureCirculation("Private Area", 20)); // No public road

            Escape escapePlan = new Escape(room, route);

            try {
                // Attempting to enter without a public road at the start
                escapePlan.iterator(false, true);
                System.out.println("testIteratorWithoutPublicRoadWhenEntering failed");
            } catch (IllegalStateException e) {
                System.out.println("testIteratorWithoutPublicRoadWhenEntering passed");
            }
        }

        public static void testFindAlternativeRouteWithoutLift() {
            Space room = new Room("Room 101", 20,1,2);
            List<Circulation> route = new ArrayList<>();
            route.add(new PureCirculation("Main Hallway", 50));
            route.add(new PureCirculation("Staircase", 30));
            route.add(new PublicRoad("Main Street", 200, "asphalt"));

            Escape escapePlan = new Escape(room, route);

            Lift lift = new Lift("Emergency Lift", 5, 100);
            escapePlan.addCirculation(lift);

            List<Circulation> alternativeRoute = escapePlan.findAlternativeRoute();

            if (!alternativeRoute.contains(lift)) {
                System.out.println("testFindAlternativeRouteWithoutLift passed");
            } else {
                System.out.println("testFindAlternativeRouteWithoutLift failed");
            }
        }

        public static void testRouteTooLong() {
            Space room = new Room("Room 101", 20,1,2);
            List<Circulation> route = new ArrayList<>();
            route.add(new PureCirculation("Main Hallway", 50));
            route.add(new PureCirculation("Staircase", 30));
            route.add(new PublicRoad("Main Street", 200, "asphalt"));

            Escape escapePlan = new Escape(room, route);

            // Adding more paths to exceed 10 entries
            for (int i = 0; i < 8; i++) {
                escapePlan.addCirculation(new PureCirculation("Extra Path " + i, 10));
            }

            try {
                escapePlan.iterator(false, false);
                System.out.println("testRouteTooLong failed");
            } catch (IllegalStateException e) {
                System.out.println("testRouteTooLong passed");
            }
        }
}*/
