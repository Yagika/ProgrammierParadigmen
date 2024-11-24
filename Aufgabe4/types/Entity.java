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

    /**
     * @param entity: the building, complex or ensemble to be added to this entity.
     * @return A set of all spaces associated with this entity.
     * Precondition:
     * - entity added to the entity must not be in the entity already
     * Postcondition:
     * - after calling addEntity, the entity will be added to this entity
     */
    void addEntity(Entity entity);

    /**
     * @param entity
     * Precondition:
     * - removed entity cannot be a city
     * Postcondition:
     * - removes this entity and all spaces/entities associated/included
     * - all spaces associated with the entity are removed
     */
    //TODO entfernt nur die SPACES, aber nicht die enthaltenen Entities? Macht wenig Sinn oder? Vgl. Angabe
    void removeEntity(Entity entity);
}
