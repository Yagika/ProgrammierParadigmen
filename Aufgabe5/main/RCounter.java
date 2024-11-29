package main;

import java.util.*;

public class RCounter implements Approvable<RCounter, Path<RCounter>> {

    private int count; // Zählvariable
    private final Map<RCounter, Integer> approvals; // Map zur Verwaltung von Genehmigungen

    // Konstruktor
    public RCounter() {
        this.count = 0; // Initialisierung der Zählvariable
        this.approvals = new HashMap<>(); // Initialisierung der Map
    }

    // Implementierung der approved-Methode
    @Override
    public Path<RCounter> approved(RCounter p) {
//        // Erhöht die Zählvariable von this um 1000
//        this.count += 1000;
//
//        // Erhöht die Zählvariable des genehmigten Objekts p um 1
//        p.count += 1;
//
//        // Gibt den zuletzt gesetzten Wert (in diesem Fall das Genehmigungsobjekt) zurück
//        return new Path<RCounter>(); // Beispiel: Gibt einen neuen Pfad zurück (hier könnte man mehr Logik hinzufügen)
        return null;
    }

    // Implementierung der approve-Methode
    @Override
    public void approve(RCounter p, Path<RCounter> t) {
//        // Hier wird die Logik von Approvable verwendet, die Genehmigung wird gesetzt
//        approvals.put(p, t != null ? t.hashCode() : 0); // Beispiel: Verwendung von hashCode von t
    }

    // Überschreiben der toString-Methode
    @Override
    public String toString() {

//        return Integer.toString(count); // Gibt den Inhalt der Zählvariable zurück
        return null;
    }
}
