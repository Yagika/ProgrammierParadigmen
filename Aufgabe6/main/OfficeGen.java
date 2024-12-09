package main;
//TODO: Container entfernen.

import java.util.ArrayList;
import java.util.List;

/**
 * Verwaltet Informationen über Büroeinheiten mit Räumen und ermöglicht statistische Auswertungen über diese Büroeinheiten.
 * Invariant:
 * - Jede Büroeinheit hat eine eindeutige Nummer im Bürogebäude TODO: wo/wie Eindeutigkeit sicherstellen?
 * - Es muss mindestens ein Raum enthalten sein
 *
 * @param <T> Raumtyp, der von Room abgeleitet ist
 */
public class OfficeGen<T extends Room> {
    private final int officeNumber;
    private double auxiliaryArea;
    private List<T> rooms;

    /**
     * Erzeugen einer Büroeinheit mit Nummer und Raum
     * <p>
     * Invariant:
     * - Ein Büro enthält mindestens einen nutzbaren Raum
     * <p>
     * Precondition:
     * - T room muss ein nutzbarer Raum sein
     * - T darf nicht null sein.
     *
     * @param officeNumber
     */
    public OfficeGen(int officeNumber, double auxiliaryArea) {
        this.officeNumber = officeNumber;
        this.auxiliaryArea = auxiliaryArea;
        this.rooms = new ArrayList<>();

    }


    public int getOfficeNumber() {
        return officeNumber;
    }

    public double getAuxiliaryArea() {
        //TODO: auxiliaryArea updaten/neu berechnen?
        return auxiliaryArea;
    }

    /**
     * Berechnet die Gesamtfläche der Büroeinheit (ohne Nebenräume).
     *
     * @return Die Gesamtfläche der Räume in Quadratmetern.
     */
    public double getTotalArea() {
        double totalArea = 0;
        for (T room : rooms) {
            totalArea += room.getArea();
        }
        return totalArea;
    }

    /**
     * Methode zum Hinzufügen eines Raumes.
     * Wenn ein Büroraum entfernt wird, muss das Office danach trotzdem mindestens einen Büroraum enthalten.
     */
    public void addRoom(T room) {
        rooms.add(room);
    }

    /**
     * Methode zum Entfernen eines Raumes.
     * Wenn ein Büroraum entfernt wird, muss das Office danach trotzdem mindestens einen Büroraum enthalten.
     */
    public void removeRoom(T room) {
        rooms.remove(room);
    }

    /**
     * Aktualisiert die Nutzungsart eines Raumes in dieser Büroeinheit.
     *
     * @param room  Der zu aktualisierende Raum.
     * @param usage Die neue Nutzungsart.
     */
    public void updateRoomUsage(T room, RoomUsage usage) {
        room.setUsage(usage);
    }

    /**
     * Aktualisiert einen Raum, indem ein vorhandener Raum durch einen neuen ersetzt wird.
     *
     * @param oldRoom Der alte Raum, der ersetzt werden soll.
     * @param newRoom Der neue Raum.
     */
    public void updateRoom(T oldRoom, T newRoom) {
        for (int i = 0; i < rooms.size(); i++) {
            if (rooms.get(i).equals(oldRoom)) {
                rooms.set(i, newRoom);
                return;
            }
        }
        System.out.println("Room with name " + oldRoom.getName() + " not found.");
    }

    /**
     * Berechnet die durchschnittliche Fläche aller Büroräume.
     * Precondition: Es gibt mindestens einen Büroraum.
     *
     * @return Die durchschnittliche Fläche der Büroräume.
     */
    public float averageBureauArea() {
        float bureauArea = 0;
        int bureauCounter = 0;
        for (T room : rooms) {
            if (room.getUsage().equals("Office") && room.getWorkPlaces() > 0) {
                bureauArea += room.getArea();
                bureauCounter++;
            }
        }
        return bureauArea / bureauCounter;
    }

    /**
     * Berechnet die durchschnittliche Fläche von Räumen mit Fenstern.
     * Precondition: Es gibt mindestens einen Raum mit Fenstern.
     *
     * @return Die durchschnittliche Fläche der Räume mit Fenstern.
     */
    public float averageWindowedRoomArea() {
        float windowedRoomArea = 0;
        int windowedRoomCounter = 0;
        for (T room : rooms) {
            if (room.hasWindow() && room.getUsage().equals("Office")) {
                windowedRoomArea += room.getArea();
                windowedRoomCounter++;
            }
        }
        return windowedRoomArea / windowedRoomCounter;
    }

    /**
     * Berechnet die durchschnittliche Fläche von fensterlosen Räumen.
     *
     * @return Die durchschnittliche Fläche der fensterlosen Räume.
     */
    public float averageAreaWindowlessRoom() {
        float windowlessRoomArea = 0;
        int windowlessRoomCounter = 0;
        for (T room : rooms) {
            if (!room.hasWindow() && room.getUsage().equals("Office")) {
                windowlessRoomArea += room.getArea();
                windowlessRoomCounter++;
            }
        }
        return windowlessRoomArea / windowlessRoomCounter;
    }

    /**
     * Berechnet das durchschnittliche Lagervolumen in dieser Büroeinheit.
     *
     * @return Das durchschnittliche Lagervolumen.
     */
    public float averageVolumeStorageRooms() {
        float storageRoomVolume = 0;
        int storageRoomCounter = 0;
        for (T room : rooms) {
            if (room.getUsage().equals("Storage")) {
                storageRoomVolume += room.getStorageSpace();
                storageRoomCounter++;
            }
        }
        return storageRoomVolume / storageRoomCounter;
    }

    /**
     * Berechnet die durchschnittliche Anzahl von Arbeitsplätzen pro Büroraum.
     *
     * @return Die durchschnittliche Anzahl der Arbeitsplätze pro Büroraum.
     */
    public float averageSeatsPerBureauRoom() {
        float seatsPerBureauRoom = 0;
        int bureauRoomCounter = 0;
        for (T room : rooms) {
            if (room.getUsage().equals("Office")) {
                seatsPerBureauRoom += room.getWorkPlaces();
                bureauRoomCounter++;
            }
        }
        return seatsPerBureauRoom / bureauRoomCounter;
    }

    /**
     * Berechnet das Verhältnis von Fensterfläche zu Raumfläche für alle Räume mit Fenstern.
     *
     * @return Das Fenster-Raum-Verhältnis.
     */
    public float WindowToRoomRatio() {
        float windowToRoomRatio = 0;
        int windowedRoomCounter = 0;
        for (T room : rooms) {
            if (room.hasWindow()) {
                windowToRoomRatio += (float) (room.getWindowArea() / room.getArea());
                windowedRoomCounter++;
            }
        }
        return windowToRoomRatio / windowedRoomCounter;
    }

//    public float WindowToRoomRatioBureaus() {
//        float windowToRoomRatio = 0;
//        int windowedRoomCounter = 0;
//        for (T room : rooms) {
//            if(room.hasWindow() && room.getUsage().equals("Office")) {
//                windowToRoomRatio += (float) (room.getWindowArea() / room.getArea());
//                windowedRoomCounter++;
//            }
//        }
//        return windowToRoomRatio / windowedRoomCounter;
//    }
//
//    public float WindowToRoomRatioStorage() {
//        float windowToRoomRatio = 0;
//        int windowedRoomCounter = 0;
//        for (T room : rooms) {
//            if(room.hasWindow() && room.getUsage().equals("Storage")) {
//                windowToRoomRatio += (float) (room.getWindowArea() / room.getArea());
//                windowedRoomCounter++;
//            }
//        }
//        return windowToRoomRatio / windowedRoomCounter;
//    }

    /**
     * Berechnet das Verhältnis von Lichtstrom zu Raumfläche für fensterlose Räume.
     *
     * @return Das Lichtstrom-Raum-Verhältnis für fensterlose Räume.
     */
    public float LightToRoomRatio() {
        float lightToRoomRatio = 0;
        int lightRoomCounter = 0;
        for (T room : rooms) {
            if (!room.hasWindow()) {
                lightToRoomRatio += (float) (room.getLightPower() / room.getArea());
                lightRoomCounter++;
            }
        }
        return lightToRoomRatio / lightRoomCounter;
    }

    /**
     * Berechnet das Verhältnis von Lichtleistung zu Raumfläche für alle fensterlosen Büroräume (Büros) in dieser Büroeinheit.
     * <p>
     * Precondition:
     * - Der Raum ist ein Büroraum.
     * - Der Raum hat kein Fenster.
     *
     * @return das durchschnittliche Verhältnis von Lichtleistung zu Raumfläche für fensterlose Büroräume.
     */
    public float LightToRoomRatioBureaus() {
        float lightToRoomRatio = 0;
        int lightRoomCounter = 0;
        for (T room : rooms) {
            if (!room.hasWindow() && room.getUsage().equals("Office")) {
                lightToRoomRatio += (float) (room.getLightPower() / room.getArea());
                lightRoomCounter++;
            }
        }
        return lightToRoomRatio / lightRoomCounter;
    }

    /**
     * Berechnet das Verhältnis von Lichtleistung zu Raumfläche für alle fensterlosen Lagerräume in dieser Büroeinheit.
     * <p>
     * Precondition:
     * - Der Raum ist ein Lagerraum.
     * - Der Raum hat kein Fenster.
     *
     * @return das durchschnittliche Verhältnis von Lichtleistung zu Raumfläche für fensterlose Lagerräume.
     */
    public float LightToRoomRatioStorage() {
        float lightToRoomRatio = 0;
        int lightRoomCounter = 0;
        for (T room : rooms) {
            if (!room.hasWindow() && room.getUsage().equals("Storage")) {
                lightToRoomRatio += (float) (room.getLightPower() / room.getArea());
                lightRoomCounter++;
            }
        }
        return lightToRoomRatio / lightRoomCounter;
    }

    /**
     * Gibt eine Liste der Raumnamen zurück.
     *
     * @return Eine formatierte Liste der Raumnamen.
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
}
