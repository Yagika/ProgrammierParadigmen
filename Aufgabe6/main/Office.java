package main;

import java.util.ArrayList;
import java.util.List;

/**
 * Stellt ein Büro innerhalb eines Gebäudes dar, das eine Liste von Räumen enthält.
 * <p>
 * Invarianten:
 * - Ein Büro hat eine Büro-Nummer und eine Fläche für Nebenräume.
 * - Ein Büro kann eine beliebige Anzahl von Räumen enthalten.
 */
public class Office {
    private int officeNumber;
    private double sideRoomArea;
    private final List<Room> rooms;

    /**
     * Konstruiert ein Büro mit einer Büro-Nummer und einer Fläche für Nebenräume.
     * <p>
     * Preconditions:
     * - Die Büro-Nummer und die Nebenraumfläche müssen positive Werte sein.
     * - Das Büro wird ohne Räume initialisiert.
     * <p>
     * Postconditions:
     * - Ein Büro-Objekt wird erstellt, mit der angegebenen Büro-Nummer und Fläche für Nebenräume.
     *
     * @param officeNumber: Die Nummer des Büros.
     * @param sideRoomArea: Die Fläche der Nebenräume des Büros.
     */
    public Office(int officeNumber, double sideRoomArea) {
        this.officeNumber = officeNumber;
        this.sideRoomArea = sideRoomArea;
        this.rooms = new ArrayList<>();
    }

    /**
     * Gibt die Büro-Nummer des Büros zurück.
     * <p>
     * Postconditions:
     * - Gibt die Büro-Nummer als ganze Zahl zurück.
     *
     * @return Die Nummer des Büros.
     */
    public int getOfficeNumber() {
        return officeNumber;
    }

    /**
     * Berechnet die gesamte Fläche des Büros, einschließlich der Nebenräume und Räume.
     * <p>
     * Postconditions:
     * - Gibt die Gesamtfläche des Büros als Zahl zurück.
     *
     * @return Die gesamte Fläche des Büros.
     */
    public double getTotalArea() {
        double totalArea = sideRoomArea;
        for (Room room : rooms) {
            totalArea += room.getArea();
        }
        return totalArea;
    }

    /**
     * Gibt eine durch Kommas getrennte Liste der Namen der Räume im Büro zurück.
     * <p>
     * Postconditions:
     * - Gibt eine durch Kommas getrennte Liste der Raumnamen zurück.
     *
     * @return Eine Liste von Raumnamen im Büro.
     */
    public String getRooms() {
        String rooms = "Rooms: ";
        int i = 0;
        for (Room room : this.rooms) {
            if (i == this.rooms.size() - 1) {
                rooms += room.getName();
            } else {
                rooms += (room.getName() + ", ");
            }
        }
        return rooms;
    }

    /**
     * Gibt die Fläche der Nebenräume des Büros zurück.
     * <p>
     * Postconditions:
     * - Gibt die Fläche der Nebenräume als Zahl zurück.
     *
     * @return Die Fläche der Nebenräume.
     */
    public double getSideRoomArea() {
        return sideRoomArea;
    }

    /**
     * Fügt dem Büro einen Raum hinzu.
     * <p>
     * Preconditions:
     * - Der Raum darf nicht null sein.
     * <p>
     * Postconditions:
     * - Der Raum wird zur Liste der Räume im Büro hinzugefügt.
     *
     * @param room: Der Raum, der dem Büro hinzugefügt werden soll.
     */
    public void addRoom(Room room) {
        rooms.add(room);
    }

    /**
     * Entfernt einen Raum aus dem Büro.
     * <p>
     * Preconditions:
     * - Der Raum muss bereits im Büro existieren.
     * <p>
     * Postconditions:
     * - Der angegebene Raum wird aus der Liste der Räume im Büro entfernt.
     *
     * @param roomName: Der Name des Raums, der entfernt werden soll.
     */
    public void removeRoom(String roomName) {
        Room roomToRemove = null;
        for (Room room : rooms) {
            if (room.getName().equals(roomName)) {
                roomToRemove = room;
                break;
            }
        }

        if (roomToRemove != null) {
            rooms.remove(roomToRemove);
            System.out.println("Room removed: " + roomName);
        } else {
            System.out.println("Room with name " + roomName + " not found.");
        }
    }

    /**
     * Aktualisiert einen Raum im Büro, ersetzt den alten Raum durch den neuen.
     * <p>
     * Preconditions:
     * - Der alte Raum muss im Büro existieren.
     * - Der neue Raum darf nicht null sein.
     * <p>
     * Postconditions:
     * - Der alte Raum wird durch den neuen Raum in der Liste der Räume ersetzt.
     * - Wenn der alte Raum nicht gefunden wird, wird eine Fehlermeldung ausgegeben.
     *
     * @param oldRoomName: Der Name des alten Raum, der ersetzt werden soll.
     * @param newRoom: Der neue Raum, der hinzugefügt wird.
     */
    public void updateRoom(String oldRoomName, Room newRoom) {
        for (int i = 0; i < rooms.size(); i++) {
            if (rooms.get(i).getName().equals(oldRoomName)) {
                rooms.set(i, newRoom);
                System.out.println("Room updated: " + oldRoomName);
                return;
            }
        }

        System.out.println("Room with name " + oldRoomName + " not found.");
    }



    /**
     * Berechnet die durchschnittliche Fläche der Räume im Büro.
     * <p>
     * Preconditions:
     * - Es müssen mindestens 1 Raum im Büro vorhanden sein.
     * <p>
     * Postconditions:
     * - Gibt die durchschnittliche Fläche der Räume zurück.
     *
     * @return Die durchschnittliche Fläche der Räume im Büro.
     */
    public double getAverageRoomArea() {
        if (rooms.isEmpty()) return 0.0;

        double totalArea = 0.0;
        for (Room room : rooms) {
            totalArea += room.getArea();
        }
        return totalArea / rooms.size();
    }

    /**
     * Berechnet die durchschnittliche Fläche der Räume mit Fenstern.
     * <p>
     * Postconditions:
     * - Gibt die durchschnittliche Fläche der Räume mit Fenstern zurück.
     *
     * @return Die durchschnittliche Fläche der Räume mit Fenstern.
     */
    public double averageRoomAreaWithWindows() {
        double totalArea = 0.0;
        int count = 0;

        for (Room room : rooms) {
            if (room.hasWindow()) {
                totalArea += room.getArea();
                count++;
            }
        }

        return count == 0 ? 0.0 : totalArea / count;
    }

    /**
     * Berechnet die durchschnittliche Fläche der Räume ohne Fenster.
     * <p>
     * Preconditions:
     * - Es müssen Räume ohne Fenster im Büro vorhanden sein.
     * <p>
     * Postconditions:
     * - Gibt die durchschnittliche Fläche der Räume ohne Fenster zurück.
     * - Wenn keine Räume ohne Fenster vorhanden sind, wird 0.0 zurückgegeben.
     *
     * @return Die durchschnittliche Fläche der Räume ohne Fenster.
     */
    public double averageRoomAreaWithoutWindows() {
        double totalArea = 0.0;
        int count = 0;

        for (Room room : rooms) {
            if (!room.hasWindow()) {
                totalArea += room.getArea();
                count++;
            }
        }

        return count == 0 ? 0.0 : totalArea / count;
    }

    /**
     * Berechnet das durchschnittliche Volumen der Lagerräume im Büro.
     * <p>
     * Preconditions:
     * - Es müssen Räume mit dem Verwendungszweck "Storage" im Büro vorhanden sein.
     * <p>
     * Postconditions:
     * - Gibt das durchschnittliche Volumen der Lagerräume zurück.
     * - Wenn keine Lagerräume vorhanden sind, wird 0.0 zurückgegeben.
     *
     * @return Das durchschnittliche Volumen der Lagerräume.
     */
    public double averageStorageVolume() {
        double totalVolume = 0.0;
        int count = 0;

        for (Room room : rooms) {
            if (room.getUsage().equals("Storage")) {
                totalVolume += room.getStorageSpace();
                count++;
            }
        }

        return count == 0 ? 0.0 : totalVolume / count;
    }

    /**
     * Berechnet die durchschnittliche Anzahl der Arbeitsplätze in den Büro-Räumen.
     * <p>
     * Preconditions:
     * - Es müssen Büro-Räume im Büro vorhanden sein.
     * <p>
     * Postconditions:
     * - Gibt die durchschnittliche Anzahl der Arbeitsplätze in den Büro-Räumen zurück.
     * - Wenn keine Büro-Räume vorhanden sind, wird 0.0 zurückgegeben.
     *
     * @return Die durchschnittliche Anzahl der Arbeitsplätze.
     */
    public double averageWorkplaces() {
        int totalWorkplaces = 0;
        int count = 0;

        for (Room room : rooms) {
            if (room.getUsage().equals("Office")) {
                totalWorkplaces += room.getWorkPlaces();
                count++;
            }
        }

        return count == 0 ? 0.0 : (double) totalWorkplaces / count;
    }

    /**
     * Berechnet das durchschnittliche Verhältnis von Fensterfläche zu Gesamtfläche in den Räumen mit Fenstern.
     * <p>
     * Preconditions:
     * - Es müssen Räume mit Fenstern im Büro vorhanden sein.
     * <p>
     * Postconditions:
     * - Gibt das durchschnittliche Verhältnis von Fensterfläche zu Gesamtfläche der Räume mit Fenstern zurück.
     * - Wenn keine Räume mit Fenstern vorhanden sind, wird 0.0 zurückgegeben.
     *
     * @return Das durchschnittliche Verhältnis von Fensterfläche zu Gesamtfläche.
     */
    public double averageWindowToAreaRatio() {
        double totalRatio = 0.0;
        int count = 0;

        for (Room room : rooms) {
            if (room.hasWindow()) {
                totalRatio += room.getWindowArea() / room.getArea();
                count++;
            }
        }

        return count == 0 ? 0.0 : totalRatio / count;
    }

    /**
     * Berechnet das durchschnittliche Verhältnis von Fensterfläche zu Gesamtfläche in den Räumen mit Fenstern
     * für einen bestimmten Verwendungszweck.
     * <p>
     * Preconditions:
     * - Es müssen Räume mit Fenstern und dem angegebenen Verwendungszweck im Büro vorhanden sein.
     * <p>
     * Postconditions:
     * - Gibt das durchschnittliche Verhältnis von Fensterfläche zu Gesamtfläche der Räume mit Fenstern und
     * dem angegebenen Verwendungszweck zurück.
     * - Wenn keine entsprechenden Räume vorhanden sind, wird 0.0 zurückgegeben.
     *
     * @param usageType: Der Verwendungszweck der Räume.
     * @return Das durchschnittliche Verhältnis von Fensterfläche zu Gesamtfläche für den angegebenen Verwendungszweck.
     */
    public double averageWindowToAreaRatioByUsage(String usageType) {
        double totalRatio = 0.0;
        int count = 0;

        for (Room room : rooms) {
            if (room.hasWindow() && room.getUsage().equals(usageType)) {
                totalRatio += room.getWindowArea() / room.getArea();
                count++;
            }
        }

        return count == 0 ? 0.0 : totalRatio / count;
    }

    /**
     * Berechnet die durchschnittliche Beleuchtung für Räume ohne Fenster, bezogen auf die Fläche.
     * <p>
     * Preconditions:
     * - Es müssen Räume ohne Fenster im Büro vorhanden sein.
     * <p>
     * Postconditions:
     * - Gibt die durchschnittliche Beleuchtung der Räume ohne Fenster bezogen auf die Fläche zurück.
     * - Wenn keine Räume ohne Fenster vorhanden sind, wird 0.0 zurückgegeben.
     *
     * @return Die durchschnittliche Beleuchtung der Räume ohne Fenster bezogen auf die Fläche.
     */
    public double averageIlluminationWithoutWindows() {
        double totalIllumination = 0.0;
        int count = 0;

        for (Room room : rooms) {
            if (!room.hasWindow()) {
                totalIllumination += (double) room.getLightPower() / room.getArea();
                count++;
            }
        }

        return count == 0 ? 0.0 : totalIllumination / count;
    }

    /**
     * Berechnet die durchschnittliche Beleuchtung für Räume ohne Fenster, bezogen auf die Fläche,
     * für einen bestimmten Verwendungszweck.
     * <p>
     * Preconditions:
     * - Es müssen Räume ohne Fenster und mit dem angegebenen Verwendungszweck im Büro vorhanden sein.
     * <p>
     * Postconditions:
     * - Gibt die durchschnittliche Beleuchtung der Räume ohne Fenster und mit dem angegebenen Verwendungszweck
     * bezogen auf die Fläche zurück.
     * - Wenn keine entsprechenden Räume vorhanden sind, wird 0.0 zurückgegeben.
     *
     * @param usageType: Der Verwendungszweck der Räume.
     * @return Die durchschnittliche Beleuchtung der Räume ohne Fenster und dem angegebenen Verwendungszweck bezogen auf die Fläche.
     */
    public double averageIlluminationWithoutWindowsByUsage(String usageType) {
        double totalIllumination = 0.0;
        int count = 0;

        for (Room room : rooms) {
            if (!room.hasWindow() && room.getUsage().equals(usageType)) {
                totalIllumination += (double) room.getLightPower() / room.getArea();
                count++;
            }
        }

        return count == 0 ? 0.0 : totalIllumination / count;
    }
}