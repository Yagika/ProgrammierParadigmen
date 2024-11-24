package types;

import java.util.Set;


/**
 * Represents a built entity, such as a building, complex, or ensemble.
 *
 * Invariants:
 * - An entity cannot be a space.
 * - Removing an entity removes all spaces associated with it.
 *
 */
public interface Entity {
//    addEntity();
//    removeEntity();
//    getSpaces();  //TODO: brauchen wir getSpaces()?

    //returns all spaces of the entity? TODO brauchen wir nicht oder?
    //oder wird spaces zu oft überschrieben?
    //public Set<Space> spaces();

    //binary method!! Influences the entity and the space.
    public void addEntity(Entity entity);

    //TODO: Zusicherung(en)
    //postcondition: removes this entity and all spaces/entities associated/included
    //postcondition: all spaces associated with the entity are removed
    //entfernt nur die SPACES, aber nicht die enthaltenen Entities? Macht wenig Sinn oder? Vgl. Angabe
    public void removeEntity();
}
