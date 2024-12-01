package main;

import CustomDatastructures.CustomList;
import CustomDatastructures.CustomSet;

import java.util.*;

public class ApSet<X extends Approvable<P, T>, P, T> implements ApprovableSet<X, P, T> {
    private final CustomSet<X> entries = new CustomSet<>();
    private final CustomSet<P> criterions = new CustomSet<>();

    @Override
    public void add(X x) {
//        // Fügt einen Eintrag hinzu, falls dieser nicht bereits existiert
        entries.add(x);
    }

    @Override
    public void addCriterion(P p) {
//        // Fügt ein Kriterium hinzu, falls dieses nicht bereits existiert
        criterions.add(p);
    }

    @Override
    public Iterator<X> iteratorAll() {
//        // Gibt einen Iterator über alle Einträge zurück
        return entries.iterator();
    }

    @Override
    public Iterator<X> iterator(P p) {
//        // Gibt einen Iterator über Einträge zurück, für die x.approved(p) != null
//        return entries.stream()
//                .filter(x -> x.approved(p) != null)
//                .iterator();
        CustomList<X> filteredEntries = new CustomList<>();
        for (X entry : entries) {
            if (entry.approved(p) != null) {
                filteredEntries.add(entry);
            }
        }
        return filteredEntries.iterator();
    }

    @Override
    public Iterator<X> iteratorNot(P p) {
//        // Gibt einen Iterator über Einträge zurück, für die x.approved(p) == null
//        return entries.stream()
//                .filter(x -> x.approved(p) == null)
//                .iterator();
        CustomList<X> filteredEntries = new CustomList<>();
        for (X entry : entries) {
            if (entry.approved(p) == null) {
                filteredEntries.add(entry);
            }
        }
        return filteredEntries.iterator();
    }

    @Override
    public Iterator<X> iterator() {
//        // Gibt einen Iterator über Einträge zurück, für die x.approved(p) != null
//        // für jedes hinzugefügte Kriterium p
//        return entries.stream()
//                .filter(x -> criterions.stream().allMatch(p -> x.approved(p) != null))
//                .iterator();
        CustomList<X> filteredEntries = new CustomList<>();
        for (X entry : entries) {
            boolean approvedForAllCriterions = true;
            for (P criterion : criterions) {
                if (entry.approved(criterion) == null) {
                    approvedForAllCriterions = false;
                    break;
                }
            }
            if (approvedForAllCriterions) {
                filteredEntries.add(entry);
            }
        }
        return filteredEntries.iterator();
    }

    @Override
    public Iterator<P> criterions() {
//        // Gibt einen Iterator über alle Kriterien zurück
        return criterions.iterator();
    }
}