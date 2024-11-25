package types;

import java.util.Set;

/**
 * Invariant:
 * - Spaces which are only used for moving around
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

    @Override
    public Entity entity() {
        return entity;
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
