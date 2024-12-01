package main;

import CustomDatastructures.CustomList;

import java.util.*;

/**
 * Repräsentiert einen Pfad, der eine Sammlung von Elementen enthält.
 * Elemente werden in einer Liste gespeichert und können hinzugefügt oder entfernt werden.
 * <p>
 * Invarianten: Die Liste der Elemente enthält nur einzigartige Elemente.
 */
public class Path<X> implements Admin<X, Path<X>>, Iterable<X> {

    private final CustomList<X> elements = new CustomList<>();

    /**
     * Fügt ein Element am Anfang des Pfades hinzu, wenn es noch nicht vorhanden ist.
     * <p>
     * Vorbedingungen: Das Element x darf nicht bereits im Pfad vorhanden sein.
     * Nachbedingungen: Das Element wird zum Pfad hinzugefügt.
     *
     * @param x Das hinzuzufügende Element.
     * @return Der aktuelle Pfad (dieses Objekt), um Verkettungen zu ermöglichen.
     */
    @Override
    public Path<X> add(X x) {
        if (!elements.contains(x)) {
            elements.add(x);
        }
        return this;
    }

    /**
     * Entfernt ein Element aus dem Pfad.
     * <p>
     * Vorbedingungen: Das Element x muss im Pfad vorhanden sein.
     * Nachbedingungen: Das Element wird aus dem Pfad entfernt.
     *
     * @param x Das zu entfernende Element.
     * @return Der aktuelle Pfad (dieses Objekt), um Verkettungen zu ermöglichen.
     */
    @Override
    public Path<X> remove(X x) {
        elements.remove(x);
        return this;
    }

    /**
     * Iteriert von hinten nach vorne über die liste
     * <p>
     * Vorbedingungen: Der Pfad muss mindestens ein Element enthalten.
     * Nachbedingungen: Der Iterator wird über die Elemente des Pfades iterieren.
     *
     * @return Ein Iterator für die Pfadelemente.
     */
    @Override
    public Iterator<X> iterator() {
        return elements.iterator();

    }

    /**
     * Gibt eine String-Repräsentation des Pfades zurück.
     * <p>
     * Vorbedingungen: Der Pfad muss mindestens ein Element enthalten.
     * Nachbedingungen: Eine textuelle Darstellung des Pfades wird zurückgegeben.
     *
     * @return Eine String-Darstellung der Elemente im Pfad.
     */
    @Override
    public String toString() {
        return this.elements.toString();
    }
}