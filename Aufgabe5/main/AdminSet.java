package main;

import CustomDatastructures.CustomSet;

import java.util.*;

public class AdminSet<X extends Approvable<P, T>, P, T extends Admin<? super X, T>> implements ApprovableSet<X, P, T> {

    private final CustomSet<X> entries = new CustomSet<>();
    private final CustomSet<P> criteria = new CustomSet<>();

    public void extend() {
        // Iteriere über alle Kriterien
        for (P p : iterableFromIterator(criterions())) {
            for (X x : iterableFromIterator(iterator(p))) {
                T current = x.approved(p);
                if (current != null) {
                    x.approve(p, current.add(x));
                }
            }
        }
    }
    private <E> Iterable<E> iterableFromIterator(Iterator<E> iterator) {
        return () -> iterator;
    }

    public void shorten() {
        // Iteriere über alle Kriterien
        for (P p : iterableFromIterator(criterions())) {
            for (X x : iterableFromIterator(iterator(p))) {
                T current = x.approved(p);
                if (current != null) {
                    x.approve(p, current.remove(x));
                }
            }
        }
    }


    @Override
    public void add(X x) {
        if(!entries.contains(x)){
            entries.add(x);
        }
    }

    @Override
    public void addCriterion(P p) {
        if(!criteria.contains(p)){
            criteria.add(p);
        }
    }

    @Override
    public Iterator<X> iteratorAll() {
        return entries.iterator();

    }

    @Override
    public Iterator<X> iterator(P p) {
//        return entries.stream()
//                .filter(x -> x.approved(p) != null)
//                .iterator();
        return null;
    }

    @Override
    public Iterator<X> iteratorNot(P p) {
//        return entries.stream()
//                .filter(x -> x.approved(p) == null)
//                .iterator();

        return null;
    }

    @Override
    public Iterator<X> iterator() {
//        return entries.stream()
//                .filter(x -> criteria.stream().allMatch(p -> x.approved(p) != null))
//                .iterator();
        return null;
    }

    @Override
    public Iterator<P> criterions() {
        return criteria.iterator();
    }
}
