package types;
import java.util.Set;

/**
 *
 * Invariant:
 * - An exterior must not be fully "umgeben von einer gebauedehuelle".
 */
public class Exterior implements Room {
    private Escape escape;
    private Entity connectedBuilding;
    private Set<Space> connectedSpaces;
    private int openings;

    public Exterior(Entity connectedBuilding, Set<Space> connectedSpaces, Escape escape, int openings) {
        this.connectedBuilding = connectedBuilding;
        this.connectedSpaces = connectedSpaces;
        this.escape = escape;
        this.openings = openings;
    }

    /**
     * Postcondition:
     * - gives back connected Building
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

    @Override
    public int openings() {
        return this.openings;
    }

    @Override
    public Set<Space> connectedSpaces() {
        return connectedSpaces;
    }
}

