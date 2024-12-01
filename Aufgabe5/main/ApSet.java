package main;

import CustomDatastructures.CustomList;
import CustomDatastructures.CustomSet;

import java.util.*;

/**
 * Das ApSet implementiert das ApprovableSet-Interface und verwaltet eine Sammlung von Objekten,
 * die für bestimmte Kriterien genehmigt werden können.
 * <p>
 * Invarianten: criterions und entries darf niemals null sein.
 *
 * AdminSet und ApSet können keine Untertypenbeziehung haben, weil:
 * -AdminSet zusätzliche Methoden hinzufügt (wie z.B. extend() und shorten()), die in ApSet nicht vorhanden sind.
 * -Jede Klasse führt unterschiedliche und unabhängige Operationen aus, was eine Spezialisierung von ApSet durch
 * AdminSet oder umgekehrt unlogisch macht.
 * -In AdminSet ist der Typparameter T auf Admin<? super X, T> eingeschränkt, während ApSet diese Einschränkung nicht hat.
 *
 * @param <X> Der Typ der Objekte, die das Approvable-Interface implementieren.
 * @param <P> Der Typ des Kriteriums, das für die Genehmigung verwendet wird.
 * @param <T> Der Typ des genehmigten Objekts.
 */
public class ApSet<X extends Approvable<P, T>, P, T> implements ApprovableSet<X, P, T> {
    private final CustomSet<X> entries = new CustomSet<>();
    private final CustomSet<P> criterions = new CustomSet<>();

    /**
     * Fügt ein Objekt zur Sammlung hinzu, wenn es noch nicht vorhanden ist.
     * <p>
     * Vorbedingungen: Das Objekt x ist vom Typ X.
     * Nachbedingungen: Das Objekt x wird zur Sammlung hinzugefügt, falls es nicht bereits vorhanden ist.
     *
     * @param x Das hinzuzufügende Objekt.
     */
    @Override
    public void add(X x) {
        entries.add(x);
    }

    @Override
    public void addCriterion(P p) {
        criterions.add(p);
    }

    /**
     * Gibt einen Iterator zurück, der über alle Objekte im Set iteriert.
     * <p>
     * Vorbedingungen: Es gibt Objekte im Set.
     * Nachbedingungen: Der Iterator gibt alle Objekte im Set zurück.
     *
     * @return Ein Iterator für alle Objekte im Set.
     */
    @Override
    public Iterator<X> iteratorAll() {
        return entries.iterator();
    }

    /**
     * Gibt einen Iterator zurück, der nur die Objekte enthält, die für das angegebene Kriterium genehmigt sind.
     * <p>
     * Vorbedingungen: Das Kriterium p ist definiert und Objekte existieren im Set.
     * Nachbedingungen: Der Iterator gibt nur die Objekte zurück, die für das Kriterium genehmigt sind.
     *
     * @param p Das Kriterium, für das die Genehmigung geprüft wird.
     * @return Ein Iterator für genehmigte Objekte.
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
     * Gibt einen Iterator zurück, der nur die Objekte enthält, die für das angegebene Kriterium nicht genehmigt sind.
     * <p>
     * Vorbedingungen: Das Kriterium p ist definiert und Objekte existieren im Set.
     * Nachbedingungen: Der Iterator gibt nur die Objekte zurück, die für das Kriterium nicht genehmigt sind.
     *
     * @param p Das Kriterium, für das die Genehmigung geprüft wird.
     * @return Ein Iterator für nicht genehmigte Objekte.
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
     * Gibt einen Iterator zurück, der nur die Objekte enthält, die für alle eingefügten Kriterien genehmigt sind.
     * <p>
     * Vorbedingungen: Es gibt Kriterien im Set und Objekte im Set.
     * Nachbedingungen: Der Iterator gibt nur die Objekte zurück, die für alle Kriterien genehmigt sind.
     *
     * @return Ein Iterator für alle genehmigten Objekte.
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
     * Gibt einen Iterator zurück, der über alle eingefügten Kriterien im Set iteriert.
     * <p>
     * Vorbedingungen: Es gibt Kriterien im Set.
     * Nachbedingungen: Der Iterator gibt alle eingefügten Kriterien zurück.
     *
     * @return Ein Iterator für alle Kriterien.
     */
    @Override
    public Iterator<P> criterions() {
        return criterions.iterator();
    }
}