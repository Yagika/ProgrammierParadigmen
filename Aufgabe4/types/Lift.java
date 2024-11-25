package types;

import java.util.HashSet;
import java.util.Set;

/**
 * Represents a lift (elevator), which is a type of interior space and part of building circulation.
 * <p>
 * Invariants:
 * - Connected rooms are vertically.
 * - A lift must be part of a circulation system.
 * - A lift must connect at least two floors (spaces).
 * - openings are not windows
 */
public class Lift implements Interior {//TODO Circulation

    private Set<Space> connectedSpaces;
    private Entity entity;
    private Escape escape;

    public Lift(Set<Space> connectedSpaces, Entity entity, Escape escape) {
        this.connectedSpaces = connectedSpaces;
        this.entity = entity;
        this.escape = escape;
    }

    /**
     * PostCondition:
     * - returns number of connected Spaces through the lift
     */
    @Override
    public int openings() {
        return connectedSpaces.size();
    }

    /**
     * Invariant:
     * - spaces which are connected through the lift
     */
    @Override
    public Set<Space> connectedSpaces() {
        return connectedSpaces;
    }

    @Override
    public Entity entity() {
        return entity;
    }

    /**
     * PostCondition:
     */
    @Override
    public Escape escape() {
        return escape;
    }

    @Override
    public Set<Space> remove(Space space) {
        connectedSpaces.remove(space);
        return connectedSpaces();
    }
}
