package types;

import java.util.Set;

/**
 * Invariants:
 *  - has to have at least one opening;
 */
public class ServantSpace implements Interior{
    private Escape escape;
    private Entity connectedBuilding;
    private Set<Space> connectedSpaces;
    private int openings;

    /**
     * @param openings
     * @param connectedSpaces
     *
     */
    public ServantSpace(Escape escape, Entity connectedBuilding, Set<Space> connectedSpaces, int openings) {
        this.escape = escape;
        this.connectedBuilding = connectedBuilding;
        this.connectedSpaces = connectedSpaces;
        this.openings = openings;
    }



    /**
     *
     * @return openings
     */
    @Override
    public int openings() {
        return openings;
    }

    @Override
    public Set<Space> connectedSpaces() {
        return connectedSpaces;
    }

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
