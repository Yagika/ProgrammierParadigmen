package types;

import java.util.Set;

/**
 * Invariant:
 * - Spaces which are only used for moving around
 * - Circulation must connect another space to the exterior to be called circulation.
 */
public class Circulation implements Space{

    private Set<Space> connectedSpaces;
    private Entity entity;
    private Escape escape;

    public Circulation(Set<Space> connectedSpaces, Entity entity, Escape escape) {
        this.connectedSpaces = connectedSpaces;
        this.entity = entity;
        this.escape = escape;
    }

    /**
     *
     * Postcondition:
     * - Returns the entity to which this circulation belongs.
     */
    @Override
    public Entity entity() {
        return entity;
    }

    /**
     * Postcondition:
     * - Returns an escape object that represents the escape path.
     * @return
     */
    @Override
    public Escape escape() {
        return escape;
    }

    /**
     * Postcondition:
     * - Removes a space from the circulation.
     *
     * Server-controlled history-constraint:
     * - If a circulation is removed, the escape paths of spaces that are connected via this circulation must be removed or modified.
     */
    @Override
    public Set<Space> remove(Space space) {
        connectedSpaces.remove(space);
        return connectedSpaces;
    }
}
