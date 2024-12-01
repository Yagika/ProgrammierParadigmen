package main;

import CustomDatastructures.CustomList;
import CustomDatastructures.CustomSet;

import java.util.*;

/**
 * AdminSet ist ein Container zur Verwaltung von Sets von Objekten des Typs X,
 * die das Interface Approvable implementieren. Es erweitert die Funktionalität
 * von ApprovableSet mit zusätzlichen Operationen wie extend und shorten,
 * um Genehmigungen für die Elemente basierend auf bestimmten Kriterien zu verwalten.
 * <p>
 * Invarianten: criterions und entries darf niemals null sein.
 *
 * @param <X> der Typ der Elemente, die das Interface Approvable implementieren
 * @param <P> der Typ der Kriterien für die Genehmigung
 * @param <T> der Typ der Admin, der die Verwaltung der Elemente übernimmt
 */
public class AdminSet<X extends Approvable<P, T>, P, T extends Admin<? super X, T>> implements ApprovableSet<X, P, T> {

    private final CustomSet<X> entries = new CustomSet<>();
    private final CustomSet<P> criterions = new CustomSet<>();

    /**
     * Die Methode extend erweitert die Genehmigung aller Objekte auf Grundlage von Kriterien.
     * <p>
     * Vorbedingungen: Es gibt Einträge in der Sammlung und Kriterien, die überprüft werden müssen.
     * Nachbedingungen: Alle Einträge, die für ein Kriterium genehmigt sind, werden mit sich selbst erweitert.
     */

    public void extend() {
        for (P p : iterableFromIterator(criterions())) {
            for (X x : iterableFromIterator(iterator(p))) {
                T current = x.approved(p);
                if (current != null) {
                    x.approve(p, current.add(x));
                }
            }
        }
    }

    /**
     * Hilfsmethode, die einen Iterator in ein Iterable umwandelt.
     *
     * @param iterator Der Iterator, der in ein Iterable umgewandelt werden soll.
     * @param <E>      Der Typ der Elemente im Iterator.
     * @return Ein Iterable, das denselben Inhalt wie der Iterator hat.
     */
    private <E> Iterable<E> iterableFromIterator(Iterator<E> iterator) {
        return () -> iterator;
    }

    /**
     * Die Methode shorten reduziert die Genehmigungen aller Objekte basierend auf den Kriterien.
     * <p>
     * Vorbedingungen: Es gibt Einträge in der Sammlung und Kriterien, die überprüft werden müssen.
     * Nachbedingungen: Alle Einträge, die für ein Kriterium genehmigt sind, werden von sich selbst entfernt.
     */
    public void shorten() {
        for (P p : iterableFromIterator(criterions())) {
            for (X x : iterableFromIterator(iterator(p))) {
                T current = x.approved(p);
                if (current != null) {
                    x.approve(p, current.remove(x));
                }
            }
        }
    }

    /**
     * Fügt ein neues Element vom Typ X hinzu, falls es noch nicht im Container enthalten ist.
     * <p>
     * Vorbedingungen: Das Element x ist vom Typ X.
     * Nachbedingungen: Das Element x wird in die Sammlung aufgenommen, wenn es noch nicht vorhanden ist.
     */
    @Override
    public void add(X x) {
        if (!entries.contains(x)) {
            entries.add(x);
        }
    }

    /**
     * Fügt ein neues Kriterium vom Typ P hinzu, falls es noch nicht in der Sammlung enthalten ist.
     * <p>
     * Vorbedingungen: Das Kriterium p ist vom Typ P.
     * Nachbedingungen: Das Kriterium p wird in die Sammlung aufgenommen, wenn es noch nicht vorhanden ist.
     */
    @Override
    public void addCriterion(P p) {
        if (!criterions.contains(p)) {
            criterions.add(p);
        }
    }

    /**
     * Gibt einen Iterator zurück, der über alle Einträge im Container iteriert.
     * <p>
     * Vorbedingungen: Es gibt Einträge im Container.
     * Nachbedingungen: Der Iterator iteriert über alle gespeicherten Einträge.
     *
     * @return Einen Iterator für alle Einträge.
     */
    @Override
    public Iterator<X> iteratorAll() {
        return entries.iterator();

    }

    /**
     * Gibt einen Iterator zurück, der über alle Einträge des Typs X iteriert,
     * für die x.approved(p) ein Ergebnis ungleich null liefert.
     * <p>
     * Vorbedingungen: Es gibt Einträge im Container und das Kriterium p ist definiert.
     * Nachbedingungen: Der Iterator liefert nur die Einträge, die für das gegebene Kriterium genehmigt sind.
     *
     * @param p Das Kriterium, das für die Genehmigung überprüft wird.
     * @return Einen Iterator für die genehmigten Einträge.
     */
    @Override
    public Iterator<X> iterator(P p) {
        CustomList<X> filteredEntries = new CustomList<>();
        for (X entry : entries) {
            if (entry.approved(p) != null) {
                filteredEntries.add(entry);
            }
        }
        return filteredEntries.iterator();
    }

    /**
     * Gibt einen Iterator zurück, der über alle Einträge des Typs X iteriert,
     * für die x.approved(p) null ergibt.
     * <p>
     * Vorbedingungen: Es gibt Einträge im Container und das Kriterium p ist definiert.
     * Nachbedingungen: Der Iterator liefert nur die Einträge, die für das gegebene Kriterium nicht genehmigt sind.
     *
     * @param p Das Kriterium, das für die Genehmigung überprüft wird.
     * @return Einen Iterator für die nicht genehmigten Einträge.
     */
    @Override
    public Iterator<X> iteratorNot(P p) {
        CustomList<X> filteredEntries = new CustomList<>();
        for (X entry : entries) {
            if (entry.approved(p) == null) {
                filteredEntries.add(entry);
            }
        }
        return filteredEntries.iterator();
    }

    /**
     * Gibt einen Iterator zurück, der über alle Einträge im Container iteriert,
     * die für alle eingefügten Kriterien genehmigt sind.
     * <p>
     * Vorbedingungen: Es gibt Einträge im Container und Kriterien, die überprüft werden müssen.
     * Nachbedingungen: Der Iterator liefert nur die Einträge, die für alle eingefügten Kriterien genehmigt sind.
     *
     * @return Einen Iterator für alle genehmigten Einträge.
     */

    @Override
    public Iterator<X> iterator() {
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

    /**
     * Gibt einen Iterator zurück, der über alle eingefügten Kriterien im Container iteriert.
     * <p>
     * Vorbedingungen: Es gibt Kriterien im Container.
     * Nachbedingungen: Der Iterator liefert alle eingefügten Kriterien.
     *
     * @return Einen Iterator für alle Kriterien.
     */
    @Override
    public Iterator<P> criterions() {
        return criterions.iterator();
    }
}
