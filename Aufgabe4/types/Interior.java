package types;

import java.util.HashSet;
import java.util.Set;

/**
 * Represents an interior space inside a building.
 *
 * Invariants:
 * - A room "rundum durch eine Huelle abgeschlossen".
 * - Hat connectedRooms??
 * - An interior must be part of a building.
 */
public interface Interior extends Room {
    @Override
    public Entity entity();

    @Override
    public Escape escape();

    @Override
    public Set<Space> remove(Space spaces);
}
