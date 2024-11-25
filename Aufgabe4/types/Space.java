package types;

import java.util.Set;

/**
 *
 * Invariant:
 * - A space that is does not have an Entity cannot be used. TODO was heißt das?
 * - A space must be suffeciently connected to be usable: The length of the escape path must not be longer than at most 10 elements.
 */
public interface Space {

    /**
     * Postcondition:
     * - The entity in which this space is embedded, or null if not embedded. TODO should be a building or a complex?
     *
     * Invariant:
     * - The escape-object contains at most 10 spaces (to ensure " quick escape.")
     */
    Entity entity();

    /**
     * Postcondition:
     * - Returns an Escape-Object that represents the shortest way out of this space.
     * - Returns null
     *
     * Invariant:
     * - The escape-object contains at most 10 spaces.
     * @return
     */
    Escape escape();

    /**
     * TODO: "Auch diese Methoden können Wege ändern." Hier berücksichtigen.
     * Postcondition:
     * - The space is removed from the entity.
     *
     * Server-controlled history-constraint:
     * - If the space was part of an escape, all spaces that are not sufficiently connected will be removed from the escape.
     * - The method can modify other ways out of a building.
     *
     */
    Set<Space> remove(Space space);
}
