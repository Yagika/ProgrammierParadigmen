package main;

/**
 * Repräsentiert einen Außenbereich (z. B. einen öffentlichen oder nicht öffentlichen Raum).
 * <p>
 * Invarianten: Ein Außenbereich muss eine Beschreibung und eine Zugänglichkeit (öffentlich/nicht öffentlich) haben.
 *
 * @param <P> Der Typ, der mit räumlichen Eigenschaften oder Genehmigungen in Verbindung steht.
 */
public class Exterior<P> extends Space<P> {

    private final boolean isPublic;

    /**
     * Konstruktor: Setzt die Beschreibung und die Zugänglichkeit des Außenbereichs
     *
     * @param description Die Beschreibung des Außenbereichs.
     * @param isPublic    Gibt an, ob der Außenbereich öffentlich zugänglich ist.
     */
    public Exterior(String description, boolean isPublic) {
        super(description); // Aufruf des Konstruktors der Oberklasse
        this.isPublic = isPublic; // Setzen der Zugänglichkeit
    }

    /**
     * Gibt an, ob der Außenbereich öffentlich zugänglich ist.
     * <p>
     * Vorbedingungen: Der Außenbereich muss korrekt initialisiert sein.
     * Nachbedingungen: Der Zugänglichkeitsstatus des Außenbereichs wird zurückgegeben.
     *
     * @return true, wenn der Außenbereich öffentlich zugänglich ist, sonst false.
     */
    public boolean isPublic() {
        return isPublic; // Gibt den Zugänglichkeitsstatus zurück
    }

    /**
     * Gibt eine textuelle Darstellung des Außenbereichs mit Zugänglichkeitsstatus zurück.
     * <p>
     * Vorbedingungen: Der Außenbereich muss korrekt initialisiert sein.
     * Nachbedingungen: Eine stringbasierte Beschreibung des Außenbereichs wird zurückgegeben.
     *
     * @return Eine stringbasierte Darstellung des Außenbereichs mit Zugänglichkeitsstatus.
     */
    @Override
    public String toString() {
        return super.toString() + (isPublic ? " (Öffentlich zugänglich)" : " (Nicht öffentlich zugänglich)");
    }
}
