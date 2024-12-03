package main;

import java.util.ArrayList;
import java.util.List;

public class CompanyGen<T extends BuildingGen<?>> {
    private String name;  // Name des Unternehmens
    private List<T> buildings;  // Liste der Gebäude des Unternehmens

    public CompanyGen(String name) {
        this.name = name;
        this.buildings = new ArrayList<>();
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
            building.displayAllOffices();
        }
    }
}
