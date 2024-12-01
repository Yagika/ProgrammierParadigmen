package main;

/**
 * Repräsentiert einen Innenraum in einem Gebäude mit einer spezifischen Beschreibung
 * und einer bestimmten Fläche.
 * <p>
 * Invarianten: size muss größer als 0 sein.
 */
public class Interior<P> extends Space<P> {

    private final double size;

    /**
     * Konstruktor für einen Innenraum.
     *
     * @param description Beschreibung des Innenraums.
     * @param size        Größe des Innenraums in Quadratmetern.
     */
    public Interior(String description, double size) {
        super(description);
        this.size = size;
    }

    /**
     * Gibt die Größe des Innenraums in Quadratmetern zurück.
     * <p>
     * Vorbedingungen: Der Innenraum wurde korrekt initialisiert.
     * Nachbedingungen: Gibt die Fläche des Innenraums zurück.
     *
     * @return Die Größe des Innenraums in Quadratmetern.
     */
    public double area() {
        return size;

    }

    /**
     * Gibt eine textuelle Beschreibung des Innenraums zurück, einschließlich seiner Größe.
     * <p>
     * Vorbedingungen: Der Innenraum wurde korrekt initialisiert.
     * Nachbedingungen: Gibt die vollständige Beschreibung des Innenraums zurück.
     *
     * @return Eine String-Repräsentation des Innenraums, die die Beschreibung und Größe enthält.
     */
    @Override
    public String toString() {
        return super.toString() + " (Größe: " + size + " m²)";
    }
}

