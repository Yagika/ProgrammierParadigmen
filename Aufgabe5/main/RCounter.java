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
 * -
 */
public class RCounter implements Approvable<RCounter, Path<RCounter>> {

    /*
    RCounter ist eine Klasse, die Counter ähnelt. Jedoch hat RCounter keinen Typparameter. RCounter ist Untertyp von
    Approvable, wobei P durch RCounter und T durch Path<RCounter> ersetzt ist. Wie Counter wird bei jedem Aufruf von
    x.approved(y) die Zählvariable von x um 1000 und die von y um 1 erhöht; Werte von Zählvariablen werden über
    toString als Texte sichtbar.
     */
    private int count; // Zählvariable
    private final CustomMap<RCounter, Path<RCounter>> approvals; // Map zur Verwaltung von Genehmigungen

    public RCounter() {
        this.count = 0;
        this.approvals = new CustomMap<>();
    }

    /**
     * Pre-Conditions:
     * - approved(y): y != null
     * - akzeptiert ein Objekt p vom Typ RCounter
     *
     * Post-Conditions:
     * - Nach Aufruf von approve(p, t) liefert approved(p) immer t zurück(TODO: Invariant?)
     * - Ohne vorangegangenen approve(p, t)-Aufruf gibt approved(p) null zurück
     * - Zählvariablen werden gemäß der History-Constraints inkrementiert
     * - Gibt ein Objekt vom Typ Path<RCounter> zurück
     */
    @Override
    public Path<RCounter> approved(RCounter p) {
        this.count += 1000;

        p.count += 1;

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
    public void approve(RCounter p, Path<RCounter> t) {
        approvals.put(p, t);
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
