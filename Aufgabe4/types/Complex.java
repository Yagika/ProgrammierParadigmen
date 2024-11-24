package types;

import java.util.List;
import java.util.Set;

/**
 * Represents a complex, which is a set of interconnected buildings sharing circulation.
 *
 * Invariants:
 * - A complex contains a set of buildings.
 * - A complex can contain exterior spaces.
 * - The set of buildings must be interconnected through circulation.
 * => All spaces of all buildings share common circulation; they must share a common entrance?
 * - Exterior spaces in the complex must not belong to individual buildings.
 *
 * Methods:
 * - buildings(): Returns all buildings in the complex.
 * - spaces(): Returns all exterior spaces not embedded in buildings.
 */
public class Complex implements Entity{
    Set<Building> buildings;
    Set<Exterior> exteriors;
    //TODO: exteriors vom Typ Exterior statt Space?


    //condition (kind of condition: to be defined): all buildings have "common" circulation!

    /**
     * @return A set of all buildings included in this complex.
     * postcondition: returns all buildings belonging to the complex, ergo all buildings that share common circulation
     */
    public Set<Building> buildings(){
        return null;
    }

    /**
     * @return A set of all exterior spaces in this complex.
     * Postcondition:
     * - returns all exterior spaces of the complex (that are not in a complex)
     * - spaces can be null if there are no exterior spaces encapsulated by the complex
     */
    public Set<Exterior> spaces(){
        return exteriors;
    }

    @Override
    public void addEntity(Entity entity) {

    }

    @Override
    public void removeEntity() {

    }
}
