package types;

import java.util.Set;

/**
 * Invariant:
 * - A room must be some kind of space that is "rundum abgeschlossen". TODO
 * - A room must have at least one opening.
 * - The "Huelle" of the room is not part of the room. TODO
 * TODO: Room probably a subtype of space?!
 */
public interface Room extends Space{
    public int openings();
    public Set<Space> connectedSpaces();


}
