package TestFiles;

import main.*;

import java.util.Iterator;

public class AdminSetTest {
    public static void runTests() {
        System.out.println("-------------------------------------------");
        System.out.println("TEST: AdminSet");
        System.out.println("-------------------------------------------");
        AdminSet<Space<String>, String, Path<Space<String>>> a = new AdminSet<>();
        AdminSet<Interior<String>, String, Path<Space<String>>> b = new AdminSet<>();
        AdminSet<Exterior<String>, String, Path<Space<String>>> c = new AdminSet<>();


        b.add(new Interior<>("Büro", 5));
        b.add(new Interior<>("Schlafzimmer", 20));
        b.add(new Interior<>("Wohnzimmer", 25));
        b.add(new Interior<>("Badezimmer", 15));
        b.add(new Interior<>("Küche", 10));

        c.add(new Exterior<>("Straße", true));
        c.add(new Exterior<>("Parkplatz", false));
        c.add(new Exterior<>("Garten", false));
        c.add(new Exterior<>("Spielplatz", true));
        c.add(new Exterior<>("Park", true));


        Iterator<Interior<String>> bIterator = b.iteratorAll();
        while (bIterator.hasNext()) {
            Interior<String> interior = bIterator.next();
            System.out.println("Interior: " + interior);
            a.add(interior);
        }

        Iterator<Exterior<String>> cIterator = c.iteratorAll();
        while (cIterator.hasNext()) {
            Exterior<String> exterior = cIterator.next();
            System.out.println("Exterior: " + exterior);
            a.add(exterior);
        }

        int aSize = 0;
        Iterator<Space<String>> aIterator = a.iteratorAll();
        while (aIterator.hasNext()) {
            aIterator.next();
            aSize++;
        }

        a.extend();
        a.shorten();



        System.out.println("IteratorAll: ");
        Iterator iteratorAll = a.iteratorAll();
        while (iteratorAll.hasNext()) {
            System.out.println("- " + iteratorAll.next());
        }

        System.out.println("Size of a should be: " + 10 + ", but is: " + aSize);


        System.out.println("\nTest 1: AdminSet<RCounter, RCounter, Path<RCounter>>");
        AdminSet<RCounter, RCounter, Path<RCounter>> test1 = new AdminSet<>();
        RCounter rCounter1 = new RCounter();
        RCounter rCounter2 = new RCounter();

        Path<RCounter> path = new Path<>();
        path.add(rCounter1);

        rCounter2.approve(rCounter1, path);
        rCounter1.approved(rCounter1);
        rCounter2.approved(rCounter1);

        test1.add(rCounter1);
        test1.add(rCounter2);

        System.out.println("Entries im AdminSet 1:");
        for (Iterator<RCounter> it = test1.iteratorAll(); it.hasNext(); ) {
            System.out.println(it.next());
        }

        System.out.println("\nTest 2: AdminSet<Space<String>, String, Path<Space<String>>>");
        AdminSet<Space<String>, String, Path<Space<String>>> test2 = new AdminSet<>();

        Space<String> space1 = new Space<>("Test Space 1");
        Space<String> space2 = new Space<>("Test Space 2");

        test2.add(space1);
        test2.add(space2);

        System.out.println("Entries im AdminSet 2:");
        for (Iterator<Space<String>> it = test2.iteratorAll(); it.hasNext(); ) {
            System.out.println(it.next());
        }

        System.out.println("\nTest 3: AdminSet<Interior<String>, String, Path<Space<String>>>");
        AdminSet<Interior<String>, String, Path<Space<String>>> test3 = new AdminSet<>();

        Interior<String> interior1 = new Interior<>("Interior", 20);

        test3.add(interior1);

        System.out.println("Entries im AdminSet 3:");
        for (Iterator<Interior<String>> it = test3.iteratorAll(); it.hasNext(); ) {
            System.out.println(it.next());
        }

        System.out.println("\nTest 4: AdminSet<Exterior<String>, String, Path<Space<String>>>");
        AdminSet<Exterior<String>, String, Path<Space<String>>> test4 = new AdminSet<>();

        Exterior<String> exterior1 = new Exterior<>("Exterior Space 1", true);

        test4.add(exterior1);

        System.out.println("Entries im AdminSet 4:");
        for (Iterator<Exterior<String>> it = test4.iteratorAll(); it.hasNext(); ) {
            System.out.println(it.next());
        }
        System.out.println("Finished Test.");
        System.out.println("-------------------------------------------");
    }
}


