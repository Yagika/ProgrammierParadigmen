package types;

import java.util.Set;

/**
 * Invariant:
 * - A room must be some kind of space that is surrounded by a 'huelle'.
 * - A room must have at least one opening.
 * - The 'huelle' of the room is not part of the room.
 */
public interface Room extends Space{
    public int openings();
    public Set<Space> connectedSpaces();


}
