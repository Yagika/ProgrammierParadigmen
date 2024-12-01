import main.*;

import java.util.Iterator;
import java.util.List;

public class Test {
    public static void main(String[] args) {

        Counter counter = new Counter();
        ApSet<Counter<String>, Counter<String>, String> test1= new ApSet<>();
        ApSet<Counter<Integer>, Counter<Integer>, Integer> test2= new ApSet<>();
        ApSet<Counter<Path<String>>, Counter<Path<String>>, Path<String>> test3= new ApSet<>();
        ApSet<RCounter, RCounter, Path<RCounter>> test4= new ApSet<>();
        ApSet<Space<String>, String, Path<Space<String>>> test5= new ApSet<>();
        ApSet<Interior<String>, String, Path<Space<String>>> test6= new ApSet<>();
        ApSet<Exterior<String>, String, Path<Space<String>>> test7= new ApSet<>();
        AdminSet<RCounter, RCounter, Path<RCounter>> test8 = new AdminSet<>();
        AdminSet<Space<String>, String, Path<Space<String>>> test9 = new AdminSet<>();
        AdminSet<Interior<String>, String, Path<Space<String>>> test10 =new AdminSet<>();
        AdminSet<Exterior<String>, String, Path<Space<String>>> test11 = new AdminSet<>();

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

        System.out.println("Size of a should be: " + 10  + ", but is: " + aSize);

        System.out.println("___________________________________________");
        RCounter r1 = new RCounter();
        RCounter r2 = new RCounter();
        Path<RCounter> path = new Path<>();

        r1.approve(r2, path);

        System.out.println("RCounter 1: " + r1);
        System.out.println("RCounter 2: " + r2);

        Path<RCounter> result = r1.approved(r2);

        System.out.println("Genehmigter Pfad: " + result.toString());
        System.out.println("RCounter 1: " + r1);
        System.out.println("RCounter 2: " + r2);


        Iterator<Interior<String>> iterator = b.iteratorAll();
        Path<Space<String>> path1 = new Path<>();
        while (iterator.hasNext()){
            path1.add(iterator.next());
        }

        System.out.println("Path: "+path1);
    }
}
