package types;

/**
 * Invariant:
 * - A room must be some kind of space that is "rundum abgeschlossen". TODO
 * - A room must have at least one opening.
 * - The "Huelle" of the room is not part of the room. TODO
 * TODO: Room probably a subtype of space?!
 */
public class Room {
    private String[] openings;
    private Room[] connectedRooms;
    //private boolean schutzfunktion; Must be true

    /**
     * Precondition:
     * - The room must have at least one opening.
     * @param openings
     */
    public Room(String[] openings) {
        this.openings = openings;
    }
}
