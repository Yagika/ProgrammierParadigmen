package main;

import java.util.ArrayList;
import java.util.List;

/**
 * Stellt ein Gebäude dar, das als Struktur für die menschliche Belegung konzipiert wurde.
 * <p>
 * Invariants:
 * - Ein Gebäude muss mindestens ein Büro enthalten.
 * <p>
 * Client-controlled history-constraint:
 * - Ein Büro kann nur entfernt werden, wenn mindestens zwei Büros zuvor hinzugefügt wurden.
 */
public class Building {
    private String buildingName;
    private List<Office> offices;

    /**
     * Konstruktor für das Gebäude.
     * Postconditions:
     * - Nach der Erstellung enthält das Gebäude keine Büros.
     *
     * @param name: Der Name des Gebäudes.
     */
    public Building(String name) {
        this.buildingName = name;
        this.offices = new ArrayList<>();
    }

    /**
     * Gibt den Namen des Gebäudes zurück.
     *
     * @return Der Name des Gebäudes.
     */
    public String getBuildingName() {
        return buildingName;
    }

    /**
     * Fügt ein Büro zum Gebäude hinzu.
     * Postconditions:
     * - Das Büro wird in der Liste der Büros des Gebäudes hinzugefügt.
     *
     * @param office: Das Büro, das zum Gebäude hinzugefügt werden soll.
     */
    public void addOffice(Office office) {
        offices.add(office);
    }

    /**
     * Zeigt alle Büros im Gebäude an.
     * Postconditions:
     * - Alle Informationen über die Büros des Gebäudes werden auf der Konsole ausgegeben.
     */
    public void displayOffices() {
        System.out.println("All offices of the building: " + buildingName);
        for (Office office : offices) {
            System.out.println("\nOffice Number: " + office.getOfficeNumber());
            System.out.println("Total Area: " + office.getTotalArea());
            System.out.println("Average Room Area: " + office.getAverageRoomArea());
        }
    }

    /**
     * Löscht ein Büro aus dem Gebäude.
     * Preconditions:
     * - Das Büro muss im Gebäude vorhanden sein.
     * Postconditions:
     * - Das Büro wird aus der Liste der Büros des Gebäudes entfernt.
     * - Falls das Büro nicht gefunden wird, wird eine Fehlermeldung ausgegeben.
     *
     * @param officeNumber: Die Nummer des Büros, das aus dem Gebäude entfernt werden soll.
     */
    public void deleteOffice(int officeNumber) {
        Office officeToDelete = null;
        for (Office office : offices) {
            if (office.getOfficeNumber() == officeNumber) {
                officeToDelete = office;
                break;
            }
        }

        if (officeToDelete != null) {
            offices.remove(officeToDelete);
            System.out.println("Office deleted with number: " + officeNumber);
        } else {
            System.out.println("Office not found with number: " + officeNumber);
        }
    }
}