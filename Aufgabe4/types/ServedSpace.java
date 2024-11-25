package types;

import java.util.Set;

/**
 * Invariante:
 *  -  Must comply with the minimum standards specified in building regulations
 */
public class ServedSpace implements Interior{


    private Escape escape;
    private Entity connectedBuilding;
    private Set<Space> connectedSpaces;
    private int openings;

    public ServedSpace(Escape escape, Entity connectedBuilding, Set<Space> connectedSpaces, int openings) {
        this.escape = escape;
        this.connectedBuilding = connectedBuilding;
        this.connectedSpaces = connectedSpaces;
        this.openings = openings;
    }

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
