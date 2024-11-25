package types;

import java.util.Set;

/**
 * Invariants:
 *  - Has to have at least one opening.
 *  - A ServantSpace must comply with standards from building regulations.
 */
public class ServantSpace implements Interior{
    private Escape escape;
    private Entity connectedBuilding;
    private Set<Space> connectedSpaces;
    private int openings;

    public ServantSpace(Escape escape, Entity connectedBuilding, Set<Space> connectedSpaces, int openings) {
        this.escape = escape;
        this.connectedBuilding = connectedBuilding;
        this.connectedSpaces = connectedSpaces;
        this.openings = openings;
    }


    /**
     * Postcondition:
     * - Returns the number of openings in the room.
     */
    @Override
    public int openings() {
        return openings;
    }

    /**
     * Postcondition:
     * - Returns the connected spaces of the room.
     */
    @Override
    public Set<Space> connectedSpaces() {
        return connectedSpaces;
    }

    /**
     * Postcondition:
     * - Returns the entity that the space is embedded into.
     */
    @Override
    public Entity entity() {
        return connectedBuilding;
    }

    @Override
    public Escape escape() {
        return escape;
    }

    @Override
    public Set<Space> remove(Space space) {
        connectedSpaces.remove(space);
        return connectedSpaces;
    }
}
