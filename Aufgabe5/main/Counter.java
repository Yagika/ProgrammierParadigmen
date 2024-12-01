package main;

import CustomDatastructures.CustomMap;

import java.util.*;

/**
 * Invarianten (Invariants):
 * - Zählvariable ist immer >= 0 (Counter variable always non-negative)
 * - Approved-Wert bleibt nach Konstruktion/approve unverändert (TODO: ??)
 *
 * Server-Controlled History Constraints:
 * - this.approved(y) erhöht eigene Zählvariable um 1000
 * - this.approved(y) erhöht y's Zählvariable um 1
 *
 * Preconditions:
 * - nimmt Parametertyp T entgegen
 */
public class Counter<T> implements  Approvable<Counter<T>, T> {

    private int count; // Zählvariable
    private final CustomMap<Counter<T>, T> approvals; // Map zur Verwaltung von Genehmigungen

    // Konstruktor
    public Counter() {
        this.count = 0; // Initialisierung der Zählvariable
        this.approvals = new CustomMap<>(); // Initialisierung der Map
    }


    /**
     * Pre-Conditions:
     * - approved(y): y != null
     * - Akzeptiert ein Objekt p vom Type Counter<T>
     *
     * Post-Conditions:
     * - Nach Aufruf von approve(p, t) liefert approved(p) immer t zurück(TODO: Invariant?)
     * - Ohne vorangegangenen approve(p, t)-Aufruf gibt approved(p) null zurück
     * - Zählvariablen werden gemäß der History-Constraints inkrementiert
     * - Gibt ein Objekt vom Typ T zurück.
     */
    @Override
    public T approved(Counter<T> p) {
        this.count += 1000;

        if (p != null) {
            p.count += 1;   //TODO: warum geht das? Warum brauchen wir keinen setter bei private Attribut?
        }

        return approvals.get(p);
    }

    /**
     * Pre-Conditions:
     * - approve(p, t): p != null, t kann null sein.
     *
     * Post-Conditions:
     * - Nach Aufruf von approve(p, t) liefert approved(p) immer t zurück
     *
     */
    @Override
    public void approve(Counter<T> p, T t) {
        approvals.put(p, t); // Genehmigung für p setzen
    }

    /**
     * Postcondition:
     * - gibt den Inhalt der Zählvariable als Text zurück
     */
    @Override
    public String toString() {
        return Integer.toString(count);
    }
}
