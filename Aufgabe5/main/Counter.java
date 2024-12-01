package main;

import java.util.*;

public class Counter<T> implements  Approvable<Counter<T>, T> {

    private int count; // Zählvariable
    private final Map<Counter<T>, T> approvals; // Map zur Verwaltung von Genehmigungen

    // Konstruktor
    public Counter() {
        this.count = 0; // Initialisierung der Zählvariable
        this.approvals = new HashMap<>(); // Initialisierung der Map
    }

    // Implementierung der approved-Methode
    @Override
    public T approved(Counter<T> p) {
        // Erhöht die Zählvariable des aktuellen Objekts um 1000
        this.count += 1000;

        // Erhöht die Zählvariable des genehmigten Objekts um 1
        if (p != null) {
            p.count += 1;
        }

        // Gibt den gesetzten Wert zurück
        return approvals.get(p);
    }

    // Überschreiben der toString-Methode
    @Override
    public String toString() {
        return Integer.toString(count); // Gibt den Inhalt der Zählvariable zurück
    }

    @Override
    public void approve(Counter<T> p, T t) {
        approvals.put(p, t); // Genehmigung für p setzen
    }
}
