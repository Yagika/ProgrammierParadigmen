package main;

import java.util.*;

public class AdminSet<X extends Approvable<P, T>, P, T extends Admin<? super X, T>> implements ApprovableSet<X, P, T> {


    public void extend() {
//        // Iteriere über alle Kriterien
//        for (P p : criterionsIterable()) {
//            // Iteriere über alle Einträge, die für das Kriterium p approved sind
//            for (X x : iteratorIterable(p)) {
//                // Hole das aktuelle Ergebnis von x.approved(p) und erweitere es um x
//                T current = x.approved(p);
//                if (current != null) {
//                    x.approve(p, current.add(x));
//                }
//            }
//        }
    }

    public void shorten() {
//        // Iteriere über alle Kriterien
//        for (P p : criterionsIterable()) {
//            // Iteriere über alle Einträge, die für das Kriterium p approved sind
//            for (X x : iteratorIterable(p)) {
//                // Hole das aktuelle Ergebnis von x.approved(p) und entferne x
//                T current = x.approved(p);
//                if (current != null) {
//                    x.approve(p, current.remove(x));
//                }
//            }
//        }
    }

//    // Hilfsmethode: Wandelt Iterator<P> in Iterable<P> um
//    private Iterable<P> criterionsIterable() {
//        return () -> criterions();
//    }

//    // Hilfsmethode: Wandelt Iterator<X> für ein bestimmtes Kriterium in Iterable<X> um
//    private Iterable<X> iteratorIterable(P p) {
//        return () -> iterator(p);
//    }

    @Override
    public void add(X x) {

    }

    @Override
    public void addCriterion(P p) {

    }

    @Override
    public Iterator<X> iteratorAll() {
        return null;
    }

    @Override
    public Iterator<X> iterator(P p) {
        return null;
    }

    @Override
    public Iterator<X> iteratorNot(P p) {
        return null;
    }

    @Override
    public Iterator<X> iterator() {
        return null;
    }

    @Override
    public Iterator<P> criterions() {
        return null;
    }
}
