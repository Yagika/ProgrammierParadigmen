package main;

import java.util.ArrayList;

import java.util.List;

/**
 * Stellt ein Unternehmen dar, das eine Reihe von Gebäuden besitzt.
 * <p>
 * Invariants:
 * - Ein Unternehmen enthält eine Liste von Gebäuden, die es besitzt.
 */
public class Company {
    private String companyName;
    private List<Building> buildings;

    /**
     * Konstruiert ein Unternehmen mit einem gegebenen Namen.
     * Postconditions:
     * - Das Unternehmen wird mit dem angegebenen Namen und einer leeren Gebäude-Liste initialisiert.
     *
     * @param name: Der Name des Unternehmens.
     */
    public Company(String name) {
        this.companyName = name;
        this.buildings = new ArrayList<>();
    }

    /**
     * Gibt den Namen des Unternehmens zurück.
     *
     * @return Der Name des Unternehmens.
     */
    public String getCompanyName() {
        return companyName;
    }

    /**
     * Fügt ein Gebäude zur Liste der Gebäude des Unternehmens hinzu.
     * Postconditions:
     * - Das Gebäude wird der Liste der Gebäude des Unternehmens hinzugefügt.
     *
     * @param building: Das Gebäude, das hinzugefügt werden soll.
     */
    public void addBuilding(Building building) {
        buildings.add(building);
    }

    /**
     * Löscht ein Gebäude aus der Liste der Gebäude des Unternehmens.
     * Preconditions:
     * - Das Gebäude muss in der Liste der Gebäude des Unternehmens vorhanden sein.
     * Postconditions:
     * - Wenn das Gebäude vorhanden ist, wird es aus der Liste entfernt. Andernfalls wird eine Fehlermeldung ausgegeben.
     *
     * @param building: Das Gebäude, das gelöscht werden soll.
     */
    public void deleteBuilding(Building building) {
        if (buildings.contains(building)) {
            buildings.remove(building);
        } else {
            System.out.println("Building not found.");
        }
    }

    /**
     * Zeigt alle Gebäude und deren Büros an.
     * Postconditions:
     * - Zeigt den Namen der Gebäude und deren Büros an.
     */
    public void displayBuildings() {
        for (Building building : buildings) {
            System.out.println("Building Name: " + building.getBuildingName());
            building.displayOffices();
        }
    }

}