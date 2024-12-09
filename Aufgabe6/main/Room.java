package main;

/**
 * Invariant:
 * - Jeder Raum hat einen eindeutigen Namen (im Gebäude).
 * - Ein Raum ist entweder ein Raum mit Fenster oder ein Raum ohne Fenster.
 */
public class Room {
    private String name;
    private float length;
    private float width;
    private boolean hasWindow;
    private float windowArea; //TODO: subtype of Room- room with window and room without window??
    private int lightPower;
    private RoomUsage usage;

    /**
     * Konstruktor für die Erstellung eines fensterlosen Raums mit Name, Länge, Breite und Lichtstärke.
     * <p>
     * Precondition:
     * - Länge und Breite müssen positive Werte sein.
     * - Die Lichtstärke muss größer als 0 sein.
     *
     * @param name       Der Name des Raums.
     * @param length     Die Länge des Raums in Metern.
     * @param width      Die Breite des Raums in Metern.
     * @param lightPower Die Lichtstärke des Raums in Lumen.
     * @param usage      Die Nutzungsart des Raums.
     */
    public Room(String name, float length, float width, int lightPower, RoomUsage usage) {
        this.name = name;
        this.length = length;
        this.width = width;
        this.hasWindow = false;
        this.lightPower = lightPower;
        this.usage = usage;
    }

    /**
     * Konstruktor für die Erstellung eines Raums mit Fenstern, Name, Länge, Breite und Fensterfläche.
     * <p>
     * Precondition:
     * - Länge und Breite müssen positive Werte sein.
     * - Die Fensterfläche muss größer als 0 sein.
     *
     * @param name       Der Name des Raums.
     * @param length     Die Länge des Raums in Metern.
     * @param width      Die Breite des Raums in Metern.
     * @param windowArea Die Fläche der Fenster in Quadratmetern.
     * @param usage      Die Nutzungsart des Raums.
     */
    public Room(String name, float length, float width, float windowArea, RoomUsage usage) {
        this.name = name;
        this.length = length;
        this.width = width;
        this.hasWindow = true;
        this.windowArea = windowArea;
        this.usage = usage;
    }

    //TODO: Ändern der Nutzungsart eines Raumes, wobei Informationen über frühere Nutzungen verloren gehen.

    /**
     * Ändert die Nutzungsart des Raums. Informationen über frühere Nutzungen gehen verloren.
     * <p>
     * Precondition:
     * - Die neue Nutzungsart darf nicht null sein.
     *
     * @param usage Die neue Nutzungsart.
     */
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
     * <p>
     * Precondition:
     * - Der Raum muss ein Raum mit Fenstern sein.
     *
     * @return Die Fensterfläche in Quadratmetern.
     */
    public float getWindowArea() {
        if (hasWindow) {
            return windowArea;
        } else {
            throw new RuntimeException();
        }
    }

    /**
     * Auslesen des Lichtstroms.
     * <p>
     * Precondition:
     * - Der Raum ist ein fensterloser Raum.
     *
     * @return Die Lichtstärke in Lumen.
     */
    public int getLightPower() {
        if (!hasWindow) {
            return lightPower;
        } else {
            throw new RuntimeException();
        }
    }

    /**
     * Auslesen der Anzahl der Arbeitsplätze bei Nutzung als Büroraum.
     * <p>
     * Precondition:/ TODO: Client-controlled History-Constraint?
     * - Der Raum ist ein Büroraum.
     * <p>
     * Postcondition:
     * - Returned die Anzahl der Arbeitsplätze.
     * - Wirft RuntimeException wenn Raum kein Büroraum ist (da Server sich bei nicht einhalten der preconition beliebig verhalten darf)
     *
     * @return Die Anzahl der Arbeitsplätze.
     */
    public int getWorkPlaces() {
        if (usage.getUsageType().equals("Office")) {
            return ((OfficeRoomUsage) usage).getSize();
        } else {
            throw new RuntimeException();
        }
    }

    /**
     * Auslesen Lagervolumens bei Nutzung als Lagerraum.
     * <p>
     * Precondition:/ TODO: Client-controlled History-Constraint?
     * - Der Raum ist ein Lagerraum.
     * <p>
     * <p>
     * Postcondition:
     * - Returned das Volumen des Lagerraums.
     * - Wirft RuntimeException wenn Raum kein Lagerraum ist (da Server sich bei nicht einhalten der preconition beliebig verhalten darf)
     *
     * @return Das Lagervolumen in Kubikmetern.
     */
    public float getStorageSpace() {
        if (usage.getUsageType().equals("Storage")) {
            return ((StorageRoomUsage) usage).getSize();
        } else {
            throw new RuntimeException();
        }
    }

    //TODO: nicht explizit gefordert, aber erleichtert die Flächenberechnung später.

    /**
     * Gibt die Fläche des Raums zurück.
     * <p>
     * Postcondition:
     * - Gibt die berechnete Fläche des Raums in Quadratmetern zurück.
     *
     * @return Die Fläche des Raums in Quadratmetern.
     */
    public float getArea() {
        return length * width;
    }

}