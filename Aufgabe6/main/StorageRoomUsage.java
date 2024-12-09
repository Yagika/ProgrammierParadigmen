package main;

/**
 * Repräsentiert die Nutzung eines Raums als Lagerraum und gibt das Volumen des Raums an.
 * <p>
 * Invariants:
 * - Das Volumen des Raums muss eine positive Zahl sein.
 * - Der Nutzungstyp des Raums ist immer "Storage".
 */
public class StorageRoomUsage implements RoomUsage<Float> {
    private final float volume;

    /**
     * Konstruktor, der das Volumen des Lagerraums festlegt.
     * <p>
     * Precondition:
     * - Das Volumen muss eine positive Zahl sein.
     *
     * @param volume Das Volumen des Lagerraums in Kubikmetern.
     * @throws IllegalArgumentException wenn das Volumen negativ ist.
     */
    public StorageRoomUsage(float volume) {
        if (volume < 0) throw new IllegalArgumentException("Volumen muss positiv sein.");
        this.volume = volume;
    }

    /**
     * Gibt den Nutzungstyp des Raums zurück, der immer "Storage" ist.
     *
     * @return Der Nutzungstyp des Raums ("Storage").
     */
    @Override
    public String getUsageType() {
        return "Storage";
    }

    /**
     * Gibt das Volumen des Lagerraums zurück.
     *
     * @return Das Volumen des Raums.
     */
    @Override
    public Float getSize() {
        return volume;
    }

}
