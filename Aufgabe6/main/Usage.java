package main;

/**
 * Eine generische Schnittstelle, die die grundlegenden Eigenschaften eines Raums definiert,
 * der für bestimmte Zwecke verwendet wird, wie z.B. Büros oder Lager.
 * <p>
 * Invarianten:
 * - Jeder Raum, der diese Schnittstelle implementiert, muss eine Anzahl von Arbeitsplätzen
 * und einen Namen haben.
 * <p>
 * Methoden:
 * - `getWorkPlaces()`: Gibt die Anzahl der Arbeitsplätze im Raum zurück.
 * - `getName()`: Gibt den Namen des Raums zurück.
 *
 * @param <T> Der Typ des Rückgabewerts für die Methode `getWorkPlaces()`, die die Anzahl der Arbeitsplätze repräsentiert.
 */
public interface Usage<T> {

    T getWorkPlaces();

    String getName();
}
