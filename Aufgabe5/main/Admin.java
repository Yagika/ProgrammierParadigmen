package main;
/**
 * Das Admin-Interface ermöglicht das Hinzufügen und Entfernen von Objekten
 * des Typs X und gibt das modifizierte Objekt des Typs T zurück.
 *
 * @param <X> Der Typ des hinzuzufügenden oder zu entfernenden Objekts.
 * @param <T> Der Typ des modifizierten Objekts.
 */
public interface Admin<X, T> {
    /**
     * Fügt ein Objekt vom Typ X hinzu und gibt das modifizierte Objekt zurück.
     *
     * @param x Das hinzuzufügende Objekt.
     * @return Das erweiterte Objekt.
     */
    T add(X x);
    /**
     * Entfernt ein Objekt vom Typ X und gibt das modifizierte Objekt zurück.
     *
     * @param x Das zu entfernende Objekt.
     * @return Das reduzierte Objekt.
     */
    T remove(X x);
}
