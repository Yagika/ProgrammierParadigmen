package main;

/**
 * Definiert das Verhalten für die Nutzung eines Raums, bei dem der Nutzungstyp und die Größe des Raums spezifiziert werden.
 * <p>
 * Invariants:
 * - Der Nutzungstyp muss als String angegeben werden.
 * - Die Größe des Raums wird durch einen generischen Typ T angegeben.
 * <p>
 * Methoden:
 * - `getUsageType()`: Gibt den Nutzungstyp des Raums zurück, z. B. "Office", "Storage", etc.
 * - `getSize()`: Gibt die Größe des Raums zurück, wobei der Typ der Größe durch den generischen Parameter T bestimmt wird.
 *
 * @param <T> Der Typ der Größe des Raums, z. B. Integer für die Anzahl der Sitzplätze oder Quadratmeter.
 */
public interface RoomUsage<T> {
    String getUsageType();

    T getSize();
}