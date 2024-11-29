package main;

public class Exterior<P> extends Space<P> {

    private final boolean isPublic; // Gibt an, ob der Außenbereich öffentlich zugänglich ist

    // Konstruktor: Setzt die Beschreibung und die Zugänglichkeit des Außenbereichs
    public Exterior(String description, boolean isPublic) {
        super(description); // Aufruf des Konstruktors der Oberklasse
        this.isPublic = isPublic; // Setzen der Zugänglichkeit
    }

    // Methode zur Überprüfung, ob der Außenbereich öffentlich zugänglich ist
    public boolean isPublic() {
//        return isPublic; // Gibt den Zugänglichkeitsstatus zurück
        return false;
    }

    // Optional: Überschreiben der toString-Methode, um den Zugänglichkeitsstatus hinzuzufügen
    @Override
    public String toString() {
//        return super.toString() + (isPublic ? " (Öffentlich zugänglich)" : " (Nicht öffentlich zugänglich)");
        return null;
    }
}
