package main;

import java.util.*;

/**
 * Das ApprovableSet-Interface repräsentiert eine Sammlung von genehmigten Objekten, die nach Kriterien gefiltert werden können.
 *
 * @param <X> Der Typ der Objekte, die das Approvable-Interface implementieren.
 * @param <P> Der Typ des Kriteriums, das für die Genehmigung verwendet wird.
 * @param <T> Der Typ des genehmigten Objekts.
 */
public interface ApprovableSet<X extends Approvable<P, T>, P, T> extends Iterable<X> {
    /**
     * Fügt ein Objekt zur Sammlung hinzu, falls es noch nicht vorhanden ist.
     *
     * @param x Das hinzuzufügende Objekt.
     */
    void add(X x);

    /**
     * Fügt ein Kriterium zur Sammlung hinzu, falls es noch nicht vorhanden ist.
     *
     * @param p Das hinzuzufügende Kriterium.
     */
    void addCriterion(P p);

    /**
     * Gibt einen Iterator zurück, der über alle Objekte im Set iteriert.
     *
     * @return Ein Iterator für alle Objekte im Set.
     */
    Iterator<X> iteratorAll();

    /**
     * Gibt einen Iterator zurück, der nur die Objekte enthält, die für das angegebene Kriterium genehmigt sind.
     *
     * @param p Das Kriterium, für das die Genehmigung geprüft wird.
     * @return Ein Iterator für genehmigte Objekte.
     */
    Iterator<X> iterator(P p);

    /**
     * Gibt einen Iterator zurück, der nur die Objekte enthält, die für das angegebene Kriterium nicht genehmigt sind.
     *
     * @param p Das Kriterium, für das die Genehmigung geprüft wird.
     * @return Ein Iterator für nicht genehmigte Objekte.
     */
    Iterator<X> iteratorNot(P p);

    /**
     * Gibt einen Iterator zurück, der nur die Objekte enthält, die für alle hinzugefügten Kriterien genehmigt sind.
     *
     * @return Ein Iterator für alle genehmigten Objekte.
     */
    Iterator<X> iterator();

    /**
     * Gibt einen Iterator zurück, der nur die Objekte enthält, die für alle hinzugefügten Kriterien genehmigt sind.
     *
     * @return Ein Iterator für alle genehmigten Objekte.
     */
    Iterator<P> criterions();
}