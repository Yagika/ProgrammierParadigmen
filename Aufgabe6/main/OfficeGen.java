package main;

import java.util.ArrayList;
import java.util.List;

public class OfficeGen<T extends Room> {
    private int officeNumber;  // Eindeutige Nummer der Büroeinheit
    private double auxiliaryArea;  // Fläche der Nebenräume
    private List<T> rooms;  // Liste der Räume in dieser Büroeinheit

    public OfficeGen(int officeNumber, double auxiliaryArea) {
        this.officeNumber = officeNumber;
        this.auxiliaryArea = auxiliaryArea;
        this.rooms = new ArrayList<>();
    }

    // Methode zur Hinzufügung eines Raumes
    public void addRoom(T room) {
        rooms.add(room);
    }

    // Methode zur Entfernung eines Raumes
    public void removeRoom(T room) {
        rooms.remove(room);
    }

    // Berechnung der Gesamtfläche der Büroeinheit (inkl. Nebenräume)
    public double calculateTotalArea() {
        double totalArea = auxiliaryArea;
        for (T room : rooms) {
            totalArea += room.getArea();
        }
        return totalArea;
    }

    // Durchschnittliche Fläche aller Räume
    public double averageRoomArea() {
        if (rooms.isEmpty()) return 0;
        double totalArea = 0;
        for (T room : rooms) {
            totalArea += room.getArea();
        }
        return totalArea / rooms.size();
    }

    // Weitere Methoden zur Berechnung der statistischen Werte (analog zur Aufgabenstellung)
}
