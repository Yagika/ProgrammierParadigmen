package main;

import java.util.ArrayList;
import java.util.List;

/**
 * Invariant:
 * - Der Name des Unternehmens ist eindeutig.
 * - Das Unternehmen kann mehrere Gebäude enthalten.
 * - T ist ein generischer Typ, der eine Unterklasse von BuildingGen ist.
 *
 * @param <T> Der Typ des Gebäudes, der von der Klasse BuildingGen erbt.
 */
public class CompanyGen<T extends BuildingGen<?>> {
    private final String name;
    private List<T> buildings;

    /**
     * Erzeugt ein Unternehmen mit einem eindeutigen Namen.
     * <p>
     * Invariant:
     * - Das Unternehmen muss mindestens ein Gebäude enthalten, das nach der Instanziierung hinzugefügt werden kann.
     * - Der Typ T der Gebäude darf nicht null sein.
     *
     * @param name Der Name des Unternehmens.
     */
    public CompanyGen(String name) {
        this.name = name;
        this.buildings = new ArrayList<>();
    }

    /**
     * Gibt den Namen des Unternehmens zurück.
     * <p>
     * Postcondition:
     * - Der Name des Unternehmens wird zurückgegeben.
     *
     * @return Der Name des Unternehmens.
     */
    public String getName() {
        return name;
    }

    /**
     * Fügt ein Gebäude zum Unternehmen hinzu.
     * <p>
     * Precondition:
     * - Das Gebäude darf nicht null sein.
     * <p>
     * Postcondition:
     * - Das Gebäude wird zur Liste der Gebäude im Unternehmen hinzugefügt.
     *
     * @param building Das Gebäude, das dem Unternehmen hinzugefügt werden soll.
     */
    public void addBuilding(T building) {
        buildings.add(building);
    }

    /**
     * Entfernt ein Gebäude aus dem Unternehmen.
     * <p>
     * Precondition:
     * - Das Gebäude muss bereits im Unternehmen vorhanden sein.
     * <p>
     * Postcondition:
     * - Das Gebäude wird aus der Liste der Gebäude im Unternehmen entfernt.
     *
     * @param building Das Gebäude, das aus dem Unternehmen entfernt werden soll.
     */
    public void removeBuilding(T building) {
        buildings.remove(building);
    }

    /**
     * Gibt eine Übersicht über alle Gebäude und deren Büroeinheiten im Unternehmen aus.
     * <p>
     * Precondition:
     * - Das Unternehmen muss mindestens ein Gebäude enthalten.
     * <p>
     * Postcondition:
     * - Eine Liste aller Gebäude und deren Büroeinheiten wird auf der Konsole ausgegeben.
     */
    public void displayAllBuildings() {
        for (T building : buildings) {
            System.out.println("Building Name: " + building.getName());
            building.displayAllOffices();
        }
    }

}
