package main;

/**
 * Repräsentiert den Verwendungszweck eines Bürozimmers mit einer bestimmten Anzahl von Arbeitsplätzen.
 * Dieser Verwendungszweck ist vom Typ "Office".
 * <p>
 * Invariants:
 * - Die Sitzanzahl muss eine nicht-negative Zahl sein.
 * <p>
 * Preconditions:
 * - Die Anzahl der Sitzplätze muss bei der Erstellung des Objekts angegeben werden.
 */
public class OfficeRoomUsage implements RoomUsage<Integer> {
    private final int seats;

    /**
     * Konstruktor für die Klasse OfficeRoomUsage, der die Anzahl der Sitzplätze im Büro festlegt.
     * <p>
     * Preconditions:
     * - Es wird eine nicht-negative Sitzanzahl als Parameter übergeben.
     * <p>
     * Postconditions:
     * - Die Sitzanzahl wird auf das Instanzfeld `seats` gesetzt.
     * - Falls die Sitzanzahl negativ ist, wird eine IllegalArgumentException ausgelöst.
     *
     * @param seats Die Anzahl der Sitzplätze im Büro.
     */
    public OfficeRoomUsage(int seats) {
        if (seats < 0) throw new IllegalArgumentException("Sitzanzahl muss positiv sein.");
        this.seats = seats;
    }

    /**
     * Gibt den Verwendungszweck des Raums zurück, der immer "Office" ist.
     * <p>
     * Postconditions:
     * - Gibt den String "Office" zurück.
     *
     * @return Der Verwendungszweck des Raums.
     */
    @Override
    public String getUsageType() {
        return "Office";
    }

    /**
     * Gibt die Anzahl der Sitzplätze im Büro zurück.
     * <p>
     * Postconditions:
     * - Gibt die Anzahl der Sitzplätze (Größe des Raums) zurück.
     *
     * @return Die Anzahl der Sitzplätze im Büro.
     */
    @Override
    public Integer getSize() {
        return seats;
    }

}
