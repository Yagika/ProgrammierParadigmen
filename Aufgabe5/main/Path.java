package main;
import CustomDatastructures.CustomList;

import java.util.*;

public class Path<X> implements Admin<X, Path<X>>, Iterable<X> {

    private final CustomList<X> elements = new CustomList<>(); // Liste der Pfadelemente

    /**
     * Dügt an der ersten stelle ein element ein, wenner noch nicht vorkommt in this.
     * @param x
     * @return
     */
    @Override
    public Path<X> add(X x) {
        if (!elements.contains(x)) { // Prüfen, ob das Element bereits enthalten ist
            elements.add(x); // Element an den Anfang der Liste einfügen
        }
        return this; // Rückgabe von this gemäß Spezifikation
    }

    @Override
    public Path<X> remove(X x) {
        elements.remove(x); // Entfernen, falls enthalten
        return this; // Rückgabe von this gemäß Spezifikation
    }

    /**
     * Iteriert von hinten nach vorne über die liste
     * @return
     */
    @Override
    public Iterator<X> iterator() {
       return elements.iterator(); // Iterator über die Liste

    }
    @Override
    public String toString() {
        return this.elements.toString();
    }
}