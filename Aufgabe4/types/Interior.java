package types;

import java.util.HashSet;
import java.util.Set;

/**
 * Represents an interior space inside a building.
 *
 * Invariants:
 * - An exterior must not be fully surrounded by a 'huelle'.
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