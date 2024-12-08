package main;
//TODO: Container entfernen.
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/**
 * Verwaltet Informationen über Büroeinheiten mit Räumen und ermöglicht statistische Auswertungen über diese Büroeinheiten.
 * Invariant:
 * - Jede Büroeinheit hat eine eindeutige Nummer im Bürogebäude TODO: wo/wie Eindeutigkeit sicherstellen?
 * - Es muss mindestens ein Raum enthalten sein
 * @param <T>
 */
public class OfficeGen<T extends Room> {
    private final int officeNumber;  // Eindeutige Nummer der Büroeinheit
    private double auxiliaryArea;  // Fläche der Nebenräume
    private List<T> rooms;  // Liste der Räume in dieser Büroeinheit

    /**
     * Erzeugen einer Büroeinheit mit Nummer und Raum
     *
     * Invariant:
     * - Ein Büro enthält mindestens einen nutzbaren Raum
     *
     * Precondition:
     * - T room muss ein nutzbarer Raum sein
     * - T darf nicht null sein.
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

    // Berechnung der Gesamtfläche der Büroeinheit (Neben- und Büroräume)
    public double getTotalArea() {
        double totalArea = 0;
        for (T room : rooms) {
            totalArea += room.getArea();
        }
        return totalArea;
    }

    // Methode zur Hinzufügung eines Raumes
    public void addRoom(T room) {
        rooms.add(room);
    }

    /**
     * Methode zum Entfernen eines Raumes
     * Wenn ein Büroraum entfernt wird, muss das Office danach trotzdem mindestens einen Büroraum enthalten.
     */
    public void removeRoom(T room) {
        rooms.remove(room);
    }

    public void updateRoomUsage(T room, RoomUsage usage) {
        room.setUsage(usage);
    }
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
     * Gibt die durchschnittliche Fläche aller Räume (ohne Nebenräume) einer Büroeinheit zurück.
     * @return
     */
    public float averageBureauArea() {
        float bureauArea = 0;
        int bureauCounter = 0;
        for (T room : rooms) {
            if(room.getUsage().equals("Office") && room.getWorkPlaces()> 0) {
                bureauArea += room.getArea();
                bureauCounter++;
            }
        }
        return bureauArea / bureauCounter;
    }

    public float averageWindowedRoomArea() {
        float windowedRoomArea = 0;
        int windowedRoomCounter = 0;
        for (T room : rooms) {
            if(room.hasWindow() && room.getUsage().equals("Office")) {
                windowedRoomArea += room.getArea();
                windowedRoomCounter++;
            }
        }
        return windowedRoomArea / windowedRoomCounter;
    }

    public float averageAreaWindowlessRoom() {
        float windowlessRoomArea = 0;
        int windowlessRoomCounter = 0;
        for (T room : rooms) {
            if(!room.hasWindow() && room.getUsage().equals("Office")) {
                windowlessRoomArea += room.getArea();
                windowlessRoomCounter++;
            }
        }
        return windowlessRoomArea / windowlessRoomCounter;
    }

    public float averageVolumeStorageRooms() {
        float storageRoomVolume = 0;
        int storageRoomCounter = 0;
        for (T room : rooms) {
            if(room.getUsage().equals("Storage")) {
                storageRoomVolume += room.getStorageSpace();
                storageRoomCounter++;
            }
        }
        return storageRoomVolume / storageRoomCounter;
    }

    public float averageSeatsPerBureauRoom() {
        float seatsPerBureauRoom = 0;
        int bureauRoomCounter = 0;
        for (T room : rooms) {
            if(room.getUsage().equals("Office")) {
                seatsPerBureauRoom += room.getWorkPlaces();
                bureauRoomCounter++;
            }
        }
        return seatsPerBureauRoom / bureauRoomCounter;
    }

    public float WindowToRoomRatio() {
        float windowToRoomRatio = 0;
        int windowedRoomCounter = 0;
        for (T room : rooms) {
            if(room.hasWindow()) {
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

    public float LightToRoomRatio() {
        float lightToRoomRatio = 0;
        int lightRoomCounter = 0;
        for (T room : rooms) {
            if(!room.hasWindow()) {
                lightToRoomRatio += (float) (room.getLightPower() / room.getArea());
                lightRoomCounter++;
            }
        }
        return lightToRoomRatio / lightRoomCounter;
    }

    public float LightToRoomRatioBureaus() {
        float lightToRoomRatio = 0;
        int lightRoomCounter = 0;
        for (T room : rooms) {
            if(!room.hasWindow() && room.getUsage().equals("Office")) {
                lightToRoomRatio += (float) (room.getLightPower() / room.getArea());
                lightRoomCounter++;
            }
        }
        return lightToRoomRatio / lightRoomCounter;
    }

    public float LightToRoomRatioStorage() {
        float lightToRoomRatio = 0;
        int lightRoomCounter = 0;
        for (T room : rooms) {
            if(!room.hasWindow() && room.getUsage().equals("Storage")) {
                lightToRoomRatio += (float) (room.getLightPower() / room.getArea());
                lightRoomCounter++;
            }
        }
        return lightToRoomRatio / lightRoomCounter;
    }
    public String getRooms(){
        String rooms = "Rooms: ";
        int i = 0;
        for (Room room : this.rooms) {
            if(i == this.rooms.size()-1){
                rooms += room.getName();
            }else{
                rooms += (room.getName()+ ", ");
            }
        }
        return rooms;
    }
}
