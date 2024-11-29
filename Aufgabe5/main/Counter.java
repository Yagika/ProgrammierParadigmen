package main;

import java.util.*;

public class Counter<T> implements  Approvable<Counter<T>, T> {

    private int count; // Zählvariable
    private final Map<Counter, Integer> approvals; // Map zur Verwaltung von Genehmigungen

    // Konstruktor
    public Counter() {
        this.count = 0; // Initialisierung der Zählvariable
        this.approvals = new HashMap<>(); // Initialisierung der Map
    }

    // Implementierung der approved-Methode
    @Override
    public Counter approved(Counter p) {
//        // Erhöht die Zählvariable von this um 1000
//        this.count += 1000;
//
//        // Erhöht die Zählvariable des Genehmigungsobjekts p um 1
//        p.count += 1;
//
//        // Gibt den zuletzt gesetzten Wert (in diesem Fall das Genehmigungsobjekt) zurück
//        return p;
        return null;
    }

    // Überschreiben der toString-Methode
    @Override
    public String toString() {
//        return Integer.toString(count); // Gibt den Inhalt der Zählvariable zurück
        return null;
    }

    @Override
    public void approve(Counter<T> tCounter, T t) {

    }
}
