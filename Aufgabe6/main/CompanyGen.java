package main;

import java.util.ArrayList;
import java.util.List;

public class CompanyGen<T extends BuildingGen<?>> {
    private final String name;  // Name des Betreibers
    private List<T> buildings;  // Liste der Gebäude des Betreibers

    public CompanyGen(String name) {
        this.name = name;
        this.buildings = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    // Methode zur Hinzufügung eines Gebäudes
    public void addBuilding(T building) {
        buildings.add(building);
    }

    // Methode zur Entfernung eines Gebäudes
    public void removeBuilding(T building) {
        buildings.remove(building);
    }

    // Methode zur Anzeige aller Gebäude und ihrer Büroeinheiten
    public void displayAllBuildings() {
        for (T building : buildings) {
            System.out.println("Building Name: " + building.getName());
            building.displayAllOffices();
        }
    }

}
