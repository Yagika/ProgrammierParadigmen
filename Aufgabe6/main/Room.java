package main;

/**
 * Invariant:
 * - Jeder Raum hat einen eindeutigen Namen (im Gebäude).
 * - TODO Ein Raum ist entweder ein Raum mit Fenster oder ein Raum ohne Fenster.
 */
class Room {
    private String name;
    private float length;  //in m
    private float width;   //in m
    private float windowArea;  //in m2 //TODO: subtype of Room- room with window and room without window??
    private int lightPower;  //in lm
    private boolean bureauOrStorageSpace;  //TODO: Die Raumnutzung kann jederzeit getauscht werden; Objekt Raumnutzung??
    private Usage usage;
    private float storageSpace;

    //TODO: Wechselnde Verwendung??
    // Bei der Nutzung als Büroraum wird die Anzahl der Arbeitsplätze als ganze Zahl gespeichert. Bei der Nutzung
    // als Lagerraum wird das Lagervolumen in m3 als Gleitkommazahl gespeichert.
    //Erzeugen eines fensterlosen Raums mit Name, Länge, Breite und Lichtstärke
    public Room(String name, float length, float width, int lightPower) {
        this.name = name;
        this.length = length;
        this.width = width;
        this.lightPower = lightPower;
        //TODO: usable, workplaces, storageSpace?
    }
    //Erzeugen eines Raums mit Fenstern mit Name, Länge, Breite und Fensterfläche
    public Room(String name, float length, float width, float windowArea) {
        this.name = name;
        this.length = length;
        this.width = width;
        this.windowArea = windowArea;
        //TODO: usable, workplaces, storageSpace?
    }

    //TODO: Ändern der Nutzungsart eines Raumes, wobei Informationen über frühere Nutzungen verloren gehen.
    public void setUsage(Usage usage) {
        this.usage = usage;
    }

    public String getName() {
        return name;
    }

    public double getLength() {
        return 0;
    }
    public double getWidth() {
        return 0;
    }

    /**
     * Auslesen der Fensterfläche eines Raumes.
     *
     * Precondition:
     * - Der Raum muss ein Raum mit Fenstern sein.
     * @return
     */
    public double getWindowArea() {
        return 0;
    }

    /**
     * Auslesen des Lichtstroms.
     *
     * Precondition:
     * - Der Raum ist ein fensterloser Raum.
     * @return
     */
    public double getLightPower() {
        return 0;
    }

    /**
     * Auslesen der Anzahl der Arbeitsplätze bei Nutzung als Büroraum.
     *
     * Precondition:/ TODO: Client-controlled History-Constraint?
     * - Der Raum ist ein Büroraum.
     * @return
     */
    public int getWorkPlaces() {
        return usage.getWorkPlaces();
    }

    /**
     * Auslesen Lagervolumens bei Nutzung als Lagerraum.
     *
     * Precondition:/ TODO: Client-controlled History-Constraint?
     * - Der Raum ist ein Lagerraum.
     * @return
     */
    public float getStorageSpace() {
        return storageSpace;
    }

    //TODO: nicht explizit gefordert, aber erleichtert die Flächenberechnung später.
    public float getArea() {
        return length * width;
    }

}