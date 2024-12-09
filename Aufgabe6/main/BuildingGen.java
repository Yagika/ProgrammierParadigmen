package main;

import java.util.ArrayList;
import java.util.List;

/**
 * Invariant:
 * - Der name des Gebäudes ist eindeutig (TODO: innerhalt des Unternehmens?)
 * - Ein Bürogebäude enthält eine oder mehrere Büroeinheiten.
 * - Büroeinheiten vom Typ T (der von OfficeGen erbt) dürfen nicht null sein.
 *
 * @param <T> Der Typ der Büroeinheit, der von der Klasse OfficeGen erbt.
 */
public class BuildingGen<T extends OfficeGen<?>> {
    private final String name;  // Eindeutiger Name des Gebäudes
    private List<T> offices;  // Liste der Büroeinheiten in diesem Gebäude

    /**
     * Erzeugen eines Gebäudes mit Name und Büroeinheit
     * <p>
     * Invariant:
     * - Ein Bürogebäude enthält eine oder mehrere Büroeinheiten
     * - T officeGen darf nicht null sein.
     *
     * @param name Der Name des Gebäudes.
     * @throws IllegalArgumentException wenn der Name null oder leer ist.
     */
    public BuildingGen(String name) {
        offices = new ArrayList<>();
        this.name = name;
    }

    /**
     * Gibt den Namen des Gebäudes zurück.
     * <p>
     * Postcondition:
     * - Der Name des Gebäudes wird zurückgegeben.
     *
     * @return Der Name des Gebäudes.
     */
    public String getName() {
        return name;
    }

    /**
     * Fügt eine Büroeinheit zum Gebäude hinzu.
     * <p>
     * Precondition:
     * - Die Büroeinheit darf nicht null sein.
     * <p>
     * Postcondition:
     * - Das Büro wird der Liste der Büroeinheiten im Gebäude hinzugefügt.
     *
     * @param office Eine Büroeinheit, die dem Gebäude hinzugefügt werden soll.
     */
    public void addOffice(T office) {
        offices.add(office);
    }

    /**
     * Entfernt eine Büroeinheit aus dem Gebäude.
     * <p>
     * Precondition:
     * - Die Büroeinheit muss bereits im Gebäude vorhanden sein.
     * <p>
     * Postcondition:
     * - Das Büro wird aus der Liste der Büroeinheiten im Gebäude entfernt.
     *
     * @param office Die Büroeinheit, die aus dem Gebäude entfernt werden soll.
     */
    public void removeOffice(T office) {
        offices.remove(office);
    }

    //TODO: Container entfernen

    /**
     * Gibt eine Übersicht über alle Büroeinheiten im Gebäude aus, einschließlich der Gesamtfläche und der durchschnittlichen Raumfläche.
     * <p>
     * Precondition:
     * - Das Gebäude muss mindestens eine Büroeinheit enthalten.
     * <p>
     * Postcondition:
     * - Eine Liste aller Büroeinheiten im Gebäude wird auf der Konsole ausgegeben.
     */
    public void displayAllOffices() {
        System.out.println("All offices of the building: " + name);
        for (T office : offices) {
            System.out.println("\nOffice Number: " + office.getOfficeNumber());
            System.out.println("Total Area: " + office.getTotalArea());
            System.out.println("Average Room Area: " + office.averageBureauArea());
        }
    }

}