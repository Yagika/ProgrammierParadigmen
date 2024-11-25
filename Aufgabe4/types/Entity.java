package types;

import java.util.Set;


/**
 * Represents a built entity, such as a building, complex, or ensemble.
 *
 * Invariants:
 * - An entity cannot be a space.
 * - Removing an entity removes all spaces associated with it.
 *
 * Client-controlled history-constraint:
 * - An entity can only be removed if the entity has been added before.
 *
 * Not a subtype of Space as given in the instructions.
 */
public interface Entity {


}
