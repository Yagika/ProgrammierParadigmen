package main;

import CustomDatastructures.CustomMap;

import java.util.*;

public class Space<P> implements Approvable<P, Path<Space<P>>> {

    private final String description; // Textuelle Beschreibung des Bereichs
    private final CustomMap<P, Path<Space<P>>> approvals = new CustomMap<>(); // Genehmigungen

    // Konstruktor: Setzt die Beschreibung
    public Space(String description) {
        this.description = description;
    }

    // Implementierung der approved-Methode
    @Override
    public Path<Space<P>> approved(P p) {
        return approvals.get(p); // Gibt den gesetzten Wert oder null zurück

    }

    // Implementierung der approve-Methode
    @Override
    public void approve(P p, Path<Space<P>> path) {
        if (p == null) {
            throw new IllegalArgumentException("Parameter p darf nicht null sein.");
        }
        approvals.put(p, path); // Setzt den Wert für p

    }

    // Überschreiben der toString-Methode
    @Override
    public String toString() {
        return description; // Gibt die textuelle Beschreibung zurück

    }
}

