package main;

public class Interior<P> extends Space<P> {

    private final double size; // Größe des Raums in Quadratmetern

    // Konstruktor: Setzt die Beschreibung und die Größe des Innenraums
    public Interior(String description, double size) {
        super(description); // Aufruf des Konstruktors der Oberklasse
        this.size = size; // Setzen der Größe
    }

    // Methode zur Rückgabe der Fläche in m²
    public double area() {
//        return size; // Gibt die Größe des Innenraums zurück
        return 0;
    }

    // Optional: Überschreiben der toString-Methode, um die Größe hinzuzufügen
    @Override
    public String toString() {
//        return super.toString() + " (Größe: " + size + " m²)"; // Beschreibung + Größe
        return null; 
    }
}

