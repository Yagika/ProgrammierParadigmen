package main;

/**
 * Invariant:
 * - Jeder Raum hat einen eindeutigen Namen (im Gebäude).
 * - TODO Ein Raum ist entweder ein Raum mit Fenster oder ein Raum ohne Fenster.
 */
public class Room {
    private String name;
    private float length;  //in m
    private float width;   //in m
    private boolean hasWindow;
    private float windowArea;  //in m2 //TODO: subtype of Room- room with window and room without window??
    private int lightPower;  //in lm
    private RoomUsage usage;

    //Erzeugen eines fensterlosen Raums mit Name, Länge, Breite und Lichtstärke
    public Room(String name, float length, float width, int lightPower, RoomUsage usage) {
        this.name = name;
        this.length = length;
        this.width = width;
        this.hasWindow = false;
        this.lightPower = lightPower;
        this.usage = usage;
    }
    //Erzeugen eines Raums mit Fenstern mit Name, Länge, Breite und Fensterfläche
    public Room(String name, float length, float width, float windowArea, RoomUsage usage) {
        this.name = name;
        this.length = length;
        this.width = width;
        this.hasWindow = true;
        this.windowArea = windowArea;
        this.usage = usage;
    }

    //TODO: Ändern der Nutzungsart eines Raumes, wobei Informationen über frühere Nutzungen verloren gehen.
    public void setUsage(RoomUsage usage) {
        this.usage = usage;
    }

    public String getName() {
        return name;
    }

    public float getLength() {
        return length;
    }
    public float getWidth() {
        return width;
    }

    public boolean hasWindow() {
        return hasWindow;
    }

    public String getUsage() {
        return usage.getUsageType();
    }

    /**
     * Auslesen der Fensterfläche eines Raumes.
     *
     * Precondition:
     * - Der Raum muss ein Raum mit Fenstern sein.
     * @return
     */
    public float getWindowArea() {
        if(hasWindow) {
            return windowArea;
        } else {
            throw new RuntimeException();
        }
    }

    /**
     * Auslesen des Lichtstroms.
     *
     * Precondition:
     * - Der Raum ist ein fensterloser Raum.
     * @return
     */
    public int getLightPower() {
        if(!hasWindow) {
            return lightPower;
        } else {
            throw new RuntimeException();
        }
    }

    /**
     * Auslesen der Anzahl der Arbeitsplätze bei Nutzung als Büroraum.
     *
     * Precondition:/ TODO: Client-controlled History-Constraint?
     * - Der Raum ist ein Büroraum.
     *
     * Postcondition:
     * - Returned die Anzahl der Arbeitsplätze.
     * - Wirft RuntimeException wenn Raum kein Büroraum ist (da Server sich bei nicht einhalten der preconition beliebig verhalten darf)
     * @return
     */
    public int getWorkPlaces() {
        if(usage.getUsageType().equals("Office")) {
            return ((OfficeRoomUsage) usage).getSize();
        } else {
            throw new RuntimeException();
        }
    }

    /**
     * Auslesen Lagervolumens bei Nutzung als Lagerraum.
     *
     * Precondition:/ TODO: Client-controlled History-Constraint?
     * - Der Raum ist ein Lagerraum.
     *
     *
     * Postcondition:
     * - Returned das Volumen des Lagerraums.
     * - Wirft RuntimeException wenn Raum kein Lagerraum ist (da Server sich bei nicht einhalten der preconition beliebig verhalten darf)
     * @return
     */
    public float getStorageSpace() {
        if(usage.getUsageType().equals("Storage")) {
            return ((StorageRoomUsage) usage).getSize();
        } else {
            throw new RuntimeException();
        }
    }

    //TODO: nicht explizit gefordert, aber erleichtert die Flächenberechnung später.
    public float getArea() {
        return length * width;
    }

}