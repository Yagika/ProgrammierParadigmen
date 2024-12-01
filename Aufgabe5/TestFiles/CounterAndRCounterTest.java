package TestFiles;

import main.*;

import java.util.Iterator;

public class CounterAndRCounterTest {
    public static void runTests(){
        System.out.println("-------------------------------------------");
        System.out.println("TEST: Counter und RCounter");
        System.out.println("-------------------------------------------");
        RCounter r1 = new RCounter();
        RCounter r2 = new RCounter();
        Path<RCounter> path = new Path<>();

        AdminSet<Space<String>, String, Path<Space<String>>> fluchtweg = new AdminSet<>();
        fluchtweg.add(new Interior<>("Büro", 5));
        fluchtweg.add(new Interior<>("Flur", 20));
        fluchtweg.add(new Interior<>("Küche", 25));
        fluchtweg.add(new Interior<>("Esszimmer", 15));
        fluchtweg.add(new Interior<>("Vorzimmer", 10));
        fluchtweg.add(new Exterior<>("Garten", true));
        fluchtweg.add(new Exterior<>("Straße", false));

        r1.approve(r2, path);

        System.out.println("RCounter 1: " + r1);
        System.out.println("RCounter 2: " + r2);

        Path<RCounter> result = r1.approved(r2);

        System.out.println("Genehmigter Pfad: " + result.toString());
        System.out.println("RCounter 1: " + r1);
        System.out.println("RCounter 2: " + r2);


        Iterator<Space<String>> iterator = fluchtweg.iteratorAll();
        Path<Space<String>> path1 = new Path<>();
        while (iterator.hasNext()){
            path1.add(iterator.next());
        }

        System.out.println("Path: "+path1);
        System.out.println("Finished Test.");
        System.out.println("-------------------------------------------");
    }
}
