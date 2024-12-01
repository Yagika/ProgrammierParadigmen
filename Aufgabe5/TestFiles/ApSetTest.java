package TestFiles;

import main.*;

import java.util.Iterator;

public class ApSetTest {
    public static void runTests() {
        Counter<Integer> counterInt1 = new Counter<>();
        Counter<Integer> counterInt2 = new Counter<>();
        Counter<String> counterString1 = new Counter<>();
        Counter<String> counterString2 = new Counter<>();
        Counter<Path<String>> counterPath1 = new Counter<>();
        Counter<Path<String>> counterPath2 = new Counter<>();
        Path<String> path1 = new Path<>();
        Path<String> path2 = new Path<>();
        RCounter rCounter1 = new RCounter();
        RCounter rCounter2 = new RCounter();
        Space<String> space1 = new Space<>("Straße");
        Space<String> space2 = new Space<>("Brunnen");
        Interior<String> interior1 = new Interior<>("Raum 1", 20);
        Interior<String> interior2 = new Interior<>("Raum 2", 15);
        Exterior<String> exterior1 = new Exterior<>("Park", true);
        Exterior<String> exterior2 = new Exterior<>("Garten", false);


        System.out.println("-------------------------------------------");
        System.out.println("TEST: AdminSet");
        System.out.println("-------------------------------------------");
        /**
         * ApSet<Counter<String>, Counter<String>, String>
         */
        System.out.println("\nTest 1: ApSet<Counter<String>, Counter<String>, String>");
        ApSet<Counter<String>, Counter<String>, String> test1 = new ApSet<>();

        counterString2.approve(counterString1, "Park");

        counterString1.approved(counterString1);
        counterString1.approved(counterString2);
        test1.add(counterString1);
        test1.add(counterString2);

        test1.addCriterion(counterString1);

        System.out.println("Entries im ApSet: ");
        for (Iterator<Counter<String>> it = test1.iteratorAll(); it.hasNext(); ) {
            System.out.println(it.next().toString());
        }

        System.out.println("Criterions im ApSet: ");
        for (Iterator<Counter<String>> it = test1.criterions(); it.hasNext(); ) {
            System.out.println(it.next().toString());
        }

        /**
         * ApSet<Counter<Integer>, Counter<Integer>, Integer>
         */
        System.out.println("\nTest 2: ApSet<Counter<Integer>, Counter<Integer>, Integer>");
        ApSet<Counter<Integer>, Counter<Integer>, Integer> test2 = new ApSet<>();

        counterInt1.approve(counterInt2, 2);
        counterInt1.approve(counterInt2, 5);

        counterInt1.approved(counterInt2);

        test2.add(counterInt1);
        test2.add(counterInt2);

        test2.addCriterion(counterInt1);

        System.out.println("Entries im ApSet 2:");
        for (Iterator<Counter<Integer>> it = test2.iteratorAll(); it.hasNext(); ) {
            System.out.println(it.next());
        }

        System.out.println("Criterions im ApSet 2:");
        for (Iterator<Counter<Integer>> it = test2.criterions(); it.hasNext(); ) {
            System.out.println(it.next());
        }


        /**
         * ApSet<Counter<Path<String>>, Counter<Path<String>>, Path<String>
         */
        System.out.println("\nTest 3: ApSet<Counter<Path<String>>, Counter<Path<String>>, Path<String>");
        ApSet<Counter<Path<String>>, Counter<Path<String>>, Path<String>> test3 = new ApSet<>();

        Path<String> path = new Path<>();
        path.add("test");

        counterPath1.approved(counterPath2);
        counterPath1.approve(counterPath1, path);

        test3.add(counterPath1);
        test3.add(counterPath2);

        test3.addCriterion(counterPath1);

        System.out.println("Entries im ApSet 3:");
        for (Iterator<Counter<Path<String>>> it = test3.iteratorAll(); it.hasNext(); ) {
            System.out.println(it.next());
        }

        System.out.println("Criterions im ApSet 3:");
        for (Iterator<Counter<Path<String>>> it = test3.criterions(); it.hasNext(); ) {
            System.out.println(it.next());
        }

        /**
         * ApSet<RCounter, RCounter, Path<RCounter>>>
         */

        System.out.println("\nTest 4: ApSet<RCounter, RCounter, Path<RCounter>>");
        ApSet<RCounter, RCounter, Path<RCounter>> test4 = new ApSet<>();

        rCounter1.approved(rCounter2);
        rCounter1.approved(rCounter1);
        test4.add(rCounter1);
        test4.add(rCounter2);


        System.out.println("Entries im ApSet 4:");
        for (Iterator<RCounter> it = test4.iteratorAll(); it.hasNext(); ) {
            System.out.println(it.next());
        }

        /**
         * ApSet<Space<String>, String, Path<Space<String>>>
         */
        System.out.println("\nTest 5: ApSet<Space<String>, String, Path<Space<String>>>");
        ApSet<Space<String>, String, Path<Space<String>>> test5 = new ApSet<>();

        test5.add(space1);
        test5.add(space2);

        System.out.println("Entries im ApSet 5:");
        for (Iterator<Space<String>> it = test5.iteratorAll(); it.hasNext(); ) {
            System.out.println(it.next());
        }

        /**
         * ApSet<Interior<String>, String, Path<Space<String>>>
         */
        System.out.println("\nTest 6: ApSet<Interior<String>, String, Path<Space<String>>>");
        ApSet<Interior<String>, String, Path<Space<String>>> test6 = new ApSet<>();

        test6.add(interior1);
        test6.add(interior2);

        System.out.println("Entries im ApSet 6:");
        for (Iterator<Interior<String>> it = test6.iteratorAll(); it.hasNext(); ) {
            System.out.println(it.next());
        }

        /**
         * ApSet<Exterior<String>, String, Path<Space<String>>>
         */
        System.out.println("\nTest 7: ApSet<Exterior<String>, String, Path<Space<String>>>");
        ApSet<Exterior<String>, String, Path<Space<String>>> test7 = new ApSet<>();

        test7.add(exterior1);
        test7.add(exterior2);

        System.out.println("Entries im ApSet 7:");
        for (Iterator<Exterior<String>> it = test7.iteratorAll(); it.hasNext(); ) {
            System.out.println(it.next());
        }
        System.out.println("Finished Test.");
        System.out.println("-------------------------------------------");
    }
}
