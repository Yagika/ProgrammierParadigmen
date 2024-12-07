package main;

import java.util.ArrayList;
import java.util.List;

/**
 * Invariant: name des Gebäudes ist eindeutig (TODO: innerhalt des Unternehmens?)
 * @param <T>
 */
public class BuildingGen<T extends OfficeGen<?>> {
    private final String name;  // Eindeutiger Name des Gebäudes
    private List<T> offices;  // Liste der Büroeinheiten in diesem Gebäude

    /**
     * Erzeugen eines Gebäudes mit Name und Büroeinheit
     *
     * Invariant:
     * - Ein Bürogebäude enthält eine oder mehrere Büroeinheiten
     * - T officeGen darf nicht null sein.
     * @param name
     * @param officeGen
     */
    public BuildingGen(String name, T officeGen) {
        this.name = name;
    }

    // Methode zum Hinzufügen einer Büroeinheit
    public void addOffice(T office) {
        offices.add(office);
    }

    // Methode zum Entfernen einer Büroeinheit
    public void removeOffice(T office) {
        offices.remove(office);
    }

    //TODO: Container entfernen
    //Methode zur Anzeige aller Büroeinheiten und ihrer Informationen
    public void displayAllOffices() {
        for (T office : offices) {
            System.out.println("Gesamtfläche: " + office.getTotalArea());
            //TODO: ALLE Informationen der Büroeinheiten anzeigen.
            // Weitere Informationen je Büroeinheit
        }
    }
}