package main;

import CustomDatastructures.CustomMap;

import java.util.*;

/**
 * Repräsentiert einen Bereich, der eine Beschreibung enthält und Genehmigungen für verschiedene Kriterien speichert.
 * <p>
 * Invarianten:
 * - Die Genehmigungen für jedes Kriterium sind in einer Map gespeichert.
 * - Die Beschreibung des Bereichs ist nicht null.
 */
public class Space<P> implements Approvable<P, Path<Space<P>>> {

    private final String description; // Textuelle Beschreibung des Bereichs
    private final CustomMap<P, Path<Space<P>>> approvals = new CustomMap<>(); // Genehmigungen

    /**
     * Konstruktor: Setzt die Beschreibung des Bereichs.
     *
     * @param description Die textuelle Beschreibung des Bereichs.
     */
    public Space(String description) {
        this.description = description;
    }

    /**
     * Gibt den genehmigten Pfad für das angegebene Kriterium p zurück.
     * <p>
     * Vorbedingungen: Das Kriterium p muss nicht null sein.
     * Nachbedingungen: Der Pfad für das Kriterium wird zurückgegeben oder null, wenn keine Genehmigung existiert.
     *
     * @param p Das Kriterium, für das der Pfad geprüft wird.
     * @return Der genehmigte Pfad oder null, wenn keine Genehmigung vorliegt.
     */
    @Override
    public Path<Space<P>> approved(P p) {
        return approvals.get(p);

    }

    /**
     * Setzt einen genehmigten Pfad für das angegebene Kriterium p.
     * <p>
     * Vorbedingungen: Der Parameter p darf nicht null sein.
     * Nachbedingungen: Der genehmigte Pfad wird für das Kriterium p gesetzt.
     *
     * @param p    Das Kriterium, für das der Pfad genehmigt wird.
     * @param path Der Pfad, der als genehmigt gesetzt wird.
     * @throws IllegalArgumentException Wenn p null ist.
     */
    @Override
    public void approve(P p, Path<Space<P>> path) {
        if (p == null) {
            throw new IllegalArgumentException("Parameter p darf nicht null sein.");
        }
        approvals.put(p, path);

    }

    /**
     * Gibt die textuelle Beschreibung des Bereichs zurück.
     *
     * @return Die Beschreibung des Bereichs.
     */
    @Override
    public String toString() {
        return description;

    }
}

