package main;
import java.util.*;

public class Path<X> implements Admin<X, Path<X>>, Iterable<X> {

    private final List<X> elements = new ArrayList<>(); // Liste der Pfadelemente

    @Override
    public Path<X> add(X x) {
        if (!elements.contains(x)) { // Prüfen, ob das Element bereits enthalten ist
            elements.add(0, x); // Element an den Anfang der Liste einfügen
        }
        return this; // Rückgabe von this gemäß Spezifikation
    }

    @Override
    public Path<X> remove(X x) {
        elements.remove(x); // Entfernen, falls enthalten
        return this; // Rückgabe von this gemäß Spezifikation
    }

    @Override
    public Iterator<X> iterator() {
        return elements.iterator(); // Iterator über die Liste
    }
}