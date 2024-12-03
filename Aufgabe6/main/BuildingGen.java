package main;

import java.util.ArrayList;
import java.util.List;

public class BuildingGen<T extends OfficeGen<?>> {
    private String name;  // Eindeutiger Name des Gebäudes
    private List<T> offices;  // Liste der Büroeinheiten in diesem Gebäude

    public BuildingGen(String name) {
        this.name = name;
        this.offices = new ArrayList<>();
    }

    // Methode zur Hinzufügung einer Büroeinheit
    public void addOffice(T office) {
        offices.add(office);
    }

    // Methode zur Entfernung einer Büroeinheit
    public void removeOffice(T office) {
        offices.remove(office);
    }

    // Methode zur Anzeige aller Büroeinheiten und ihrer Informationen
    public void displayAllOffices() {
        for (T office : offices) {
            System.out.println("Gesamtfläche: " + office.calculateTotalArea());
            // Weitere Informationen je Büroeinheit
        }
    }
}